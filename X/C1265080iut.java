package X;

import Y.AComparatorS80S0000000_27;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* renamed from: X.0iut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265080iut {
    public static final C1265080iut LJIIIZ = new C1265080iut();
    public int LIZJ;
    public Class LIZLLL;
    public Object LJ;
    public Object LJFF;
    public Field LJI;
    public volatile boolean LJII;
    public final C1266660ixR[] LIZ = new C1266660ixR[10];
    public final C1266660ixR[] LIZIZ = new C1266660ixR[10];
    public final RunnableC1265160iv1 LJIIIIZZ = new Runnable() { // from class: X.0iv1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZ();
        }
    };

    public final synchronized void LIZ() {
        C1266660ixR c1266660ixR = this.LIZ[this.LIZJ];
        c1266660ixR.LIZ = 0L;
        c1266660ixR.LIZIZ = 0;
        c1266660ixR.LIZ = System.currentTimeMillis();
        this.LIZ[this.LIZJ].LIZIZ = LIZJ();
        this.LIZJ = (this.LIZJ + 1) % 10;
        HandlerThreadC1252510iac.postDelayed(this.LJIIIIZZ, PageSessionHandleDelay.DEFAULT);
    }

    public final int LIZJ() {
        try {
            if (this.LJ == null) {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
                this.LIZLLL = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                Method methodLIZJ = C624902Pc.LIZJ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "currentActivityThread");
                methodLIZJ.setAccessible(true);
                this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZJ, this.LIZLLL, new Object[0]);
            }
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.LJI == null) {
                    this.LJI = C624902Pc.LIZ(this.LIZLLL);
                }
                this.LJI.setAccessible(true);
                return ((Integer) this.LJI.get(this.LJ)).intValue();
            }
            if (this.LJFF == null) {
                Method methodLIZJ2 = C624902Pc.LIZJ(this.LIZLLL, "getApplicationThread");
                methodLIZJ2.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZJ2, this.LJ, new Object[0]);
                this.LJFF = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                this.LJI = C624902Pc.LIZ(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass());
            }
            Field field = this.LJI;
            if (field != null) {
                field.setAccessible(true);
                return ((Integer) this.LJI.get(this.LJFF)).intValue();
            }
            return -1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.ProcessState", "getState", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    public final void LIZIZ(File file) {
        if (!this.LJII) {
            return;
        }
        try {
            HandlerThreadC1252510iac.removeCallbacks(this.LJIIIIZZ);
            LIZ();
            synchronized (this) {
                synchronized (this.LIZ) {
                    int i = 0;
                    do {
                        this.LIZIZ[i] = this.LIZ[i];
                        i++;
                    } while (i < 10);
                }
            }
            StringBuilder sb = new StringBuilder();
            Arrays.sort(this.LIZIZ, new AComparatorS80S0000000_27(7));
            int i2 = 0;
            while (true) {
                C1266660ixR[] c1266660ixRArr = this.LIZIZ;
                if (i2 < c1266660ixRArr.length) {
                    sb.append(c1266660ixRArr[i2].LIZ);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(this.LIZIZ[i2].LIZIZ);
                    sb.append("\n");
                    i2++;
                } else {
                    FileUtils.LJI(new File(file, "process_state.txt"), sb.toString(), false);
                    return;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.ProcessState", "dum", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
