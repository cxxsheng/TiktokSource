package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.pdp.biz.common.frame.FrameData;
import com.bytedance.locallife.pdp.biz.common.frame.FrameInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zuJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1918200zuJ implements InterfaceC1918250zuO {
    public static final ConcurrentHashMap<String, FrameInfo> LIZIZ = new ConcurrentHashMap<>();
    public final String LIZ;

    public boolean LIZJ(String str) {
        throw null;
    }

    @Override // X.InterfaceC1918250zuO
    public final void LJIJJ() {
        InterfaceC1913790znC interfaceC1913790znCLJJJJZ = HostServiceUtilsKt.LJJJJZ();
        String str = this.LIZ;
        String strLIZJ = C02A8.LIZJ(new FrameData(LIZIZ, Long.valueOf(System.currentTimeMillis())));
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(FrameData(frameIn…tem.currentTimeMillis()))");
        interfaceC1913790znCLJJJJZ.LIZJ(str, "DefaultFrameInfoProvider", strLIZJ);
    }

    @Override // X.InterfaceC1918250zuO
    public final void init() {
        String string;
        Object objCreateFailure;
        Long lLIZIZ;
        ConcurrentHashMap<String, FrameInfo> concurrentHashMapLIZ;
        ConcurrentHashMap<String, FrameInfo> concurrentHashMap = LIZIZ;
        if (!(!concurrentHashMap.isEmpty()) && (string = HostServiceUtilsKt.LJJJJZ().getString(this.LIZ, "DefaultFrameInfoProvider", "")) != null) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.pd.biz.com.fra2.def28", "in", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (string.length() == 0) {
                return;
            }
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
            if (interfaceC1912620zlJLJIIIIZZ != null) {
                interfaceC1912620zlJLJIIIIZZ.d("DefaultFrameInfoProvider", string);
            }
            FrameData frameData = (FrameData) GsonProtectorUtils.fromJson(C02A8.LIZIZ(), string, new TypeToken<FrameData>() { // from class: X.0zuK
            }.getType());
            if (frameData != null && (lLIZIZ = frameData.LIZIZ()) != null) {
                if (System.currentTimeMillis() - lLIZIZ.longValue() < 604800000 && (concurrentHashMapLIZ = frameData.LIZ()) != null && (!concurrentHashMapLIZ.isEmpty())) {
                    concurrentHashMap.putAll(frameData.LIZ());
                }
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public C1918200zuJ(PoiBizCode bizCode) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultFrameInfoProvider_");
        sb.append(bizCode.bizCode);
        sb.append("_REPO");
        this.LIZ = StringBuilderCache.release(sb);
    }

    public static String LIZLLL(String nodeTag, HashMap params) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        arrayList.add(nodeTag);
        String str = (String) params.get("biz_code");
        if (str != null && str.length() != 0) {
            arrayList.add(str);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, "_", null, null, 0, null, null, 62, null);
    }

    @Override // X.InterfaceC1918250zuO
    public final FrameInfo LIZ(BaseDitoModel<?> baseDitoModel, InterfaceC20812516Po provider) {
        String strLJIIIIZZ;
        C1910330zhc c1910330zhc;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (baseDitoModel != null && (c1910330zhc = baseDitoModel.LIZIZ) != null) {
            strLJIIIIZZ = C1910330zhc.LJIIIIZZ(c1910330zhc);
        } else {
            strLJIIIIZZ = null;
        }
        if (!Intrinsics.areEqual(strLJIIIIZZ, "body")) {
            return null;
        }
        String str = baseDitoModel.LIZIZ.LIZIZ;
        if (!LIZJ(str)) {
            return null;
        }
        return LIZIZ.get(LIZLLL(str, provider.LIZ()));
    }

    @Override // X.InterfaceC1918250zuO
    public final void LIZIZ(BaseDitoModel<?> baseDitoModel, InterfaceC20812516Po provider, int i, int i2) {
        String strLJIIIIZZ;
        C1910330zhc c1910330zhc;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (baseDitoModel != null && (c1910330zhc = baseDitoModel.LIZIZ) != null) {
            strLJIIIIZZ = C1910330zhc.LJIIIIZZ(c1910330zhc);
        } else {
            strLJIIIIZZ = null;
        }
        if (!Intrinsics.areEqual(strLJIIIIZZ, "body")) {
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
