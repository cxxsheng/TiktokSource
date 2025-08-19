package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheMonitorKt$monitorCacheReadResultAsync$$inlined$async$default$1;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheMonitorKt$monitorCacheWriteResultAsync$$inlined$async$default$1;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheMonitorKt$monitorSafetyDeleteAsync$$inlined$async$default$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineStart;

/* renamed from: X.08zm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2341908zm {
    public static final void LIZ(AbstractC2342608zt result) {
        Intrinsics.checkNotNullParameter(result, "result");
        CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
        C097Y.LIZ(C090C.b, coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, CoroutineStart.DEFAULT, new LandscapeCacheMonitorKt$monitorCacheReadResultAsync$$inlined$async$default$1(null, result));
    }

    public static final void LIZJ(AbstractC2342008zn deleteType) {
        Intrinsics.checkNotNullParameter(deleteType, "deleteType");
        CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
        C097Y.LIZ(C090C.b, coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, CoroutineStart.DEFAULT, new LandscapeCacheMonitorKt$monitorSafetyDeleteAsync$$inlined$async$default$1(null, deleteType));
    }

    public static final void LIZIZ(AbstractC2342608zt result, String from) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(from, "from");
        CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
        C097Y.LIZ(C090C.b, coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, CoroutineStart.DEFAULT, new LandscapeCacheMonitorKt$monitorCacheWriteResultAsync$$inlined$async$default$1(null, result, from));
    }
}
