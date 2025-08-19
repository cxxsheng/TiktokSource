package X;

import Y.ACallableS15S1000000_36;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.pushrefresh.IMPushRefreshWsBridge;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866320yYd {
    public static void LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (IMPushRefreshWsBridge.a.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ignore for already registered from:");
            sb.append(from);
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZIZ(from);
        } else {
            ImTask.callInBackground("IMThreadExt_runOnWorkerThread", new ACallableS15S1000000_36(from, 0));
        }
    }

    public static void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register, from:");
        sb.append(str);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (!IMPushRefreshWsBridge.a.compareAndSet(false, true)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ignore for already registered from:");
            sb2.append(str);
            IMLog.i(StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("do register, from:");
        sb3.append(str);
        IMLog.i(StringBuilderCache.release(sb3));
        InterfaceC20440714rq frontier = PlatformAbility.LIZIZ.getFrontier();
        C1754270vdu.LIZ().LJII();
        WsDependImpl wsDependImpl = WsDependImpl.a;
        frontier.LJ(33554653, wsDependImpl);
        C20437814rN.LJII();
        wsDependImpl.LJFF(IMPushRefreshWsBridge.b.getValue());
    }
}
