package X;

import O.O;
import com.bytedance.android.chunkstreamprediction.network.IThreadPriority;
import com.bytedance.android.ec.host.api.net.IECHostNetService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.util.ECHybridCookieManager;
import com.ss.android.ugc.aweme.discover.net.IChunkThreadPriorityService;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NIb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595740NIb implements InterfaceC591810N2y {
    public static final C595740NIb LIZ = new C595740NIb();
    public static final IECHostNetService LIZIZ;

    @Override // X.InterfaceC591810N2y
    public final Map<String, String> LIZ() {
        return new HashMap();
    }

    @Override // X.InterfaceC591810N2y
    public final Map<String, String> commonParams() {
        return new HashMap();
    }

    @Override // X.InterfaceC591810N2y
    public final IThreadPriority getChunkThreadPriority() {
        IChunkThreadPriorityService.LIZ.getClass();
        return C1121070fAc.LIZ();
    }

    static {
        Object service = ECSdk.INSTANCE.getService(IECHostService.class);
        Intrinsics.checkNotNull(service);
        LIZIZ = ((IECHostService) service).getIECHostNetService();
    }

    @Override // X.InterfaceC591810N2y
    public final String LIZJ(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return ECHybridCookieManager.INSTANCE.get(apiKey);
    }

    @Override // X.InterfaceC591810N2y
    public final void LIZIZ(String url) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            TTNetInit.preconnectUrl(url);
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C589380MxJ.LIZIZ, O.C("HybridHostNet#connect(), url = ", url));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hos1.ne.hyb35", "con9", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            Lazy lazy2 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZIZ(C589380MxJ.LIZIZ, O.C("HybridHostNet#connect(), failed, url = ", url));
        }
    }

    @Override // X.InterfaceC591810N2y
    public final <T> T create(String str, Class<T> cls, Converter.Factory factory) {
        return (T) LIZIZ.create(str, cls, factory);
    }
}
