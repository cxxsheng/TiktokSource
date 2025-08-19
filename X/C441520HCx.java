package X;

import android.app.Application;
import android.content.Context;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0HCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441520HCx {
    public static final C441520HCx LIZ = new C441520HCx();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);

    public final synchronized void LIZIZ() {
        if (!LIZLLL.get()) {
            return;
        }
        if (LIZIZ.get() && LIZJ.get()) {
            final C441410HCm c441410HCmLIZLLL = C441410HCm.LIZLLL(ApplicationHolder.getApplication());
            c441410HCmLIZLLL.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendMonitorDataInternal after ");
            sb.append(0L);
            sb.append(" mill");
            C0HZA.LIZIZ("AliveMonitorManager", StringBuilderCache.release(sb));
            c441410HCmLIZLLL.LJ.postDelayed(new Runnable() { // from class: X.0HCo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        c441410HCmLIZLLL.LJ();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.ali19.mon.AliveMonitorManager$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }, 0L);
        }
    }

    @JvmStatic
    public static final void LIZ(boolean z, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZLLL.compareAndSet(false, true) || AppContextManager.INSTANCE.isDouyinOS()) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        C441410HCm.LIZLLL(context).getClass();
        String strLJIIIIZZ = ToolUtils.LJIIIIZZ(context);
        if (!C440040H7f.LIZJ(applicationContext) && !C440040H7f.LIZLLL(applicationContext)) {
            C441410HCm.LIZLLL(applicationContext).LIZJ();
        } else {
            C457700HqP.LIZ().LJ = new C0HD5() { // from class: X.0HCw
                @Override // X.C0HD5
                public final void LIZ(Message message) {
                    C441410HCm.LIZLLL(applicationContext).LIZ().LIZ(message);
                }
            };
        }
        Intrinsics.checkNotNull(strLJIIIIZZ);
        if (StringsKt__StringsJVMKt.endsWith$default(strLJIIIIZZ, ":push", false, 2, null)) {
            C441410HCm c441410HCmLIZLLL = C441410HCm.LIZLLL(applicationContext);
            synchronized (c441410HCmLIZLLL) {
                Application application = c441410HCmLIZLLL.LIZIZ;
                if (C441450HCq.c == null) {
                    C441450HCq.c = new C441450HCq(application);
                }
                C441450HCq.c.a.sendEmptyMessageDelayed(0, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            }
        }
        if (z) {
            Worker.postMain(new Runnable() { // from class: X.0HCy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C441520HCx.LIZIZ.set(true);
                    C441520HCx.LIZ.LIZIZ();
                }
            }, (int) TimeUnit.SECONDS.toMillis(15L));
        }
    }
}
