package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.aweme.trade.goods.biz.common.frame.FrameData;
import com.ss.android.ugc.aweme.trade.goods.biz.common.frame.FrameInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Nc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20806116Nc implements InterfaceC20806616Nh {
    public static final ConcurrentHashMap<String, FrameInfo> LIZIZ = new ConcurrentHashMap<>();
    public final Keva LIZ;

    public boolean LIZJ(String str) {
        throw null;
    }

    @Override // X.InterfaceC20806616Nh
    public void LJIJJ() {
        this.LIZ.storeString("DefaultFrameInfoProvider", GsonUtil.toJson(new FrameData(LIZIZ, Long.valueOf(System.currentTimeMillis()))));
    }

    @Override // X.InterfaceC20806616Nh
    public void init() {
        String string;
        Object objCreateFailure;
        Long lLIZIZ;
        ConcurrentHashMap<String, FrameInfo> concurrentHashMapLIZ;
        ConcurrentHashMap<String, FrameInfo> concurrentHashMap = LIZIZ;
        if (!(!concurrentHashMap.isEmpty()) && (string = this.LIZ.getString("DefaultFrameInfoProvider", "")) != null) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.biz.com.fra2.def28", "in", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (string.length() == 0) {
                return;
            }
            ALog.d("DefaultFrameInfoProvider", string);
            FrameData frameData = (FrameData) GsonUtil.fromJson(string, new TypeToken<FrameData>() { // from class: X.101r
            }.getType());
            objCreateFailure = null;
            if (frameData != null && (lLIZIZ = frameData.LIZIZ()) != null) {
                if (System.currentTimeMillis() - lLIZIZ.longValue() < 604800000 && (concurrentHashMapLIZ = frameData.LIZ()) != null && (!concurrentHashMapLIZ.isEmpty())) {
                    concurrentHashMap.putAll(frameData.LIZ());
                }
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public C20806116Nc(PoiBizCode bizCode) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultFrameInfoProvider_");
        sb.append(bizCode.bizCode);
        sb.append("_REPO");
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 0);
    }

    @Override // X.InterfaceC20806616Nh
    public FrameInfo LIZ(BaseDitoModel<?> baseDitoModel, InterfaceC20812616Pp provider) {
        String strLJIIJ;
        C1910320zhb c1910320zhb;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (baseDitoModel != null && (c1910320zhb = baseDitoModel.LIZIZ) != null) {
            strLJIIJ = C1910320zhb.LJIIJ(c1910320zhb);
        } else {
            strLJIIJ = null;
        }
        if (!Intrinsics.areEqual(strLJIIJ, "body")) {
            return null;
        }
        String str = baseDitoModel.LIZIZ.LIZIZ;
        if (!LIZJ(str)) {
            return null;
        }
        return LIZIZ.get(LIZLLL(str, provider.LIZ()));
    }

    public String LIZLLL(String nodeTag, HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        arrayList.add(nodeTag);
        String str = params.get("biz_code");
        if (str != null && str.length() != 0) {
            arrayList.add(str);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, "_", null, null, 0, null, null, 62, null);
    }

    @Override // X.InterfaceC20806616Nh
    public void LIZIZ(BaseDitoModel<?> baseDitoModel, InterfaceC20812616Pp provider, int i, int i2) {
        String strLJIIJ;
        C1910320zhb c1910320zhb;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (baseDitoModel != null && (c1910320zhb = baseDitoModel.LIZIZ) != null) {
            strLJIIJ = C1910320zhb.LJIIJ(c1910320zhb);
        } else {
            strLJIIJ = null;
        }
        if (!Intrinsics.areEqual(strLJIIJ, "body")) {
            return;
        }
        String str = baseDitoModel.LIZIZ.LIZIZ;
        if (!LIZJ(str)) {
            return;
        }
        HashMap<String, String> mapLIZ = provider.LIZ();
        ConcurrentHashMap<String, FrameInfo> concurrentHashMap = LIZIZ;
        synchronized (concurrentHashMap) {
            concurrentHashMap.put(LIZLLL(str, mapLIZ), new FrameInfo(Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }
}
