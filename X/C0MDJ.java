package X;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.android.HandlerDispatcher;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* renamed from: X.0MDJ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MDJ {
    public static final HandlerDispatcher LIZ;
    public static final C558870LpC LIZIZ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0LpC] */
    static {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        LIZ = HandlerDispatcherKt.from(C0MDK.LIZ(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper), "fast-main");
        LIZIZ = new CoroutineDispatcher() { // from class: X.0LpC
            public final Handler a;

            @Override // kotlinx.coroutines.CoroutineDispatcher
            public final boolean isDispatchNeeded(CoroutineContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return true;
            }

            @Override // kotlinx.coroutines.CoroutineDispatcher
            public final String toString() {
                return "EmoticonDispatchers-MainImmediate";
            }

            public final int hashCode() {
                return System.identityHashCode(this.a);
            }

            {
                Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper2, "getMainLooper(...)");
                this.a = C0MDK.LIZ(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper2);
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof C558870LpC) && ((C558870LpC) obj).a == this.a) {
                    return true;
                }
                return false;
            }

            @Override // kotlinx.coroutines.CoroutineDispatcher
            /* renamed from: dispatch */
            public final void mo3551dispatch(CoroutineContext context, Runnable block) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(block, "block");
                if (Intrinsics.areEqual(Looper.myLooper(), this.a.getLooper())) {
                    try {
                        block.run();
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.uti.mai35", "dis2", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog.e("MainImmediate-dispatch error", e);
                        return;
                    }
                }
                this.a.post(block);
            }
        };
    }
}
