package X;

import Y.ARunnableS172S0000000_52;
import Y.ARunnableS23S0110000_52;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.safemode.SafeModeActivity;
import com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager;
import com.bytedance.ies.safemode.SmartProtected.state.QuietState;
import com.bytedance.ies.safemode.SmartProtected.state.SmartProtectedStateMachine;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.legoImp.task.crash.SmartProtectorCallbackImpl;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* renamed from: X.1HkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370751HkU {
    public static volatile C2370751HkU LJII;
    public static long LJIIIIZZ;
    public ScheduledExecutorService LIZ;
    public boolean LIZIZ;
    public ExceptionManager.ExceptionRecord LIZJ;
    public int LIZLLL;
    public volatile boolean LJ;
    public Context LJFF;
    public SmartProtectedStateMachine LJI;

    public static boolean LJIIIIZZ() {
        return C2370781HkX.LJIJI.LJ.LIZ().booleanValue();
    }

    public static synchronized C2370751HkU LIZIZ() {
        if (LJII == null) {
            LJII = new C2370751HkU();
        }
        return LJII;
    }

    public final boolean LIZLLL() {
        SmartProtectedStateMachine smartProtectedStateMachine;
        if (!LJIIIIZZ() || (smartProtectedStateMachine = this.LJI) == null) {
            return false;
        }
        InterfaceC2371071Hl0 interfaceC2371071Hl0LIZ = smartProtectedStateMachine.LIZ();
        if (!(interfaceC2371071Hl0LIZ instanceof QuietState) && !(interfaceC2371071Hl0LIZ instanceof C2370791HkY) && !(interfaceC2371071Hl0LIZ instanceof C2370761HkV)) {
            return false;
        }
        return true;
    }

    public final void LJIIJJI() {
        synchronized (this.LIZ) {
            if (!this.LIZIZ) {
                this.LIZIZ = true;
                this.LIZ.shutdown();
            }
        }
    }

    public final JsonObject LIZJ() {
        C2370821Hkb c2370821HkbLJII = C2370801HkZ.LJIIIZ(this.LJFF).LJII();
        if (c2370821HkbLJII == null) {
            return null;
        }
        Gson gson = new Gson();
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("data", (JsonElement) GsonProtectorUtils.fromJson(gson, c2370821HkbLJII.LIZIZ, JsonObject.class));
        jsonObject.addProperty("settingsTime", Long.valueOf(c2370821HkbLJII.LIZ));
        return jsonObject;
    }

    public final synchronized void LJFF(long j) {
        C2370781HkX c2370781HkX = C2370781HkX.LJIJI;
        if (c2370781HkX.LJIIIZ == 0) {
            c2370781HkX.LJIIIZ = j;
            c2370781HkX.LIZLLL.LIZ().storeLong("appBootFinishTimeStamp", j);
        }
    }

    public static boolean LJII(long j) {
        C2370781HkX c2370781HkX = C2370781HkX.LJIJI;
        long j2 = c2370781HkX.LJIIIZ;
        if (j2 == 0) {
            return false;
        }
        long jLIZ = c2370781HkX.LIZ();
        long j3 = j - j2;
        C2370841Hkd.LIZIZ("safemode", String.format("isAppBootSuccess diff(timeStamp - appBootFinishTimeStamp): %d maxStartStageDuration: %d", Long.valueOf(j3), Long.valueOf(jLIZ)));
        if (j3 < jLIZ) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ(boolean z) {
        if (!z) {
            C2370781HkX.LJIJI.LIZJ();
        }
        if (!LJIIIIZZ()) {
            return;
        }
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
        this.LIZ = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor;
        ARunnableS23S0110000_52 aRunnableS23S0110000_52 = new ARunnableS23S0110000_52(this, z, 0);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor.scheduleWithFixedDelay(aRunnableS23S0110000_52, 0L, 10L, timeUnit);
        this.LIZ.schedule(new ARunnableS172S0000000_52(0), 30L, timeUnit);
    }

    public final synchronized void LJIIL(C01CH c01ch) {
        C2370781HkX c2370781HkX = C2370781HkX.LJIJI;
        c2370781HkX.LJ.LIZJ(Boolean.valueOf(c01ch.LIZ));
        c2370781HkX.LJI.LIZJ(Long.valueOf(c01ch.LIZJ));
        c2370781HkX.LJFF.LIZJ(Integer.valueOf(c01ch.LIZIZ));
        c2370781HkX.LJII.LIZJ(Long.valueOf(c01ch.LIZLLL));
        c2370781HkX.LJIIIIZZ.LIZJ(Long.valueOf(c01ch.LJ));
        c2370781HkX.LJIIJ.LIZJ(Long.valueOf(c01ch.LJFF));
        c2370781HkX.LJIIJJI.LIZJ(Long.valueOf(c01ch.LJI));
        c2370781HkX.LJIIL.LIZJ(Long.valueOf(c01ch.LJII));
        c2370781HkX.LJIILIIL.LIZJ(Long.valueOf(c01ch.LJIIIIZZ));
        c2370781HkX.LJIILJJIL.LIZJ(Long.valueOf(c01ch.LJIIIZ));
        c2370781HkX.LJIILL.LIZJ(c01ch.LJIIJ);
        c2370781HkX.LJIILLIIL.LIZJ(Double.valueOf(c01ch.LJIIJJI));
        c2370781HkX.LJIIZILJ.LIZJ(Boolean.valueOf(c01ch.LJIIL));
        c2370781HkX.LIZLLL();
    }

    public final void LJIIJ(ExceptionManager.ExceptionRecord exceptionRecord, int i) {
        Context context = C2370781HkX.LJIJI.LIZ;
        if (context != null) {
            String type = exceptionRecord.getCrashType();
            String stack = exceptionRecord.getCrashReason();
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(stack, "stack");
            Intent intentPutExtra = new Intent(context, (Class<?>) SafeModeActivity.class).addFlags(268435456).addFlags(32768).putExtra("crashType", type).putExtra("crashStack", stack).putExtra("reachType", i);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentPutExtra);
            C1A1Y c1a1yLIZ = C1A1Y.LIZ(this.LJFF);
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1a1yLIZ.getClass();
            try {
                FileUtils.writeStringToFile(c1a1yLIZ.LIZ, String.valueOf(jCurrentTimeMillis), Charset.forName("UTF-8"));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.sta3.boo8", "selasboo1pro24tista8", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final synchronized void LJ(Context context, boolean z, SmartProtectorCallbackImpl smartProtectorCallbackImpl) {
        if (this.LIZ == null) {
            if (context != null) {
                LJIIIIZZ = SystemClock.elapsedRealtime();
                this.LJFF = context;
                C2370781HkX c2370781HkX = C2370781HkX.LJIJI;
                c2370781HkX.LIZ = context;
                c2370781HkX.LIZIZ = smartProtectorCallbackImpl;
                if (z) {
                    LJIIIZ(false);
                }
            } else {
                throw new RuntimeException("ProtectTask context is null");
            }
        }
    }

    public final synchronized void LJI(Context context, boolean z, SmartProtectorCallbackImpl smartProtectorCallbackImpl) {
        if (this.LIZ == null) {
            if (context != null) {
                LJIIIIZZ = SystemClock.elapsedRealtime();
                C2370781HkX.LJIJ = "ab_repo_cold_boot";
                this.LJFF = context;
                C2370781HkX c2370781HkX = C2370781HkX.LJIJI;
                c2370781HkX.LIZ = context;
                c2370781HkX.LIZIZ = smartProtectorCallbackImpl;
                if (z) {
                    LJIIIZ(true);
                }
            } else {
                throw new RuntimeException("ProtectTask context is null");
            }
        }
    }

    public final synchronized void LIZ(long j, String str, String str2) {
        C2370781HkX c2370781HkX = C2370781HkX.LJIJI;
        c2370781HkX.LIZJ();
        if (!LJIIIIZZ()) {
            return;
        }
        LJIIJJI();
        if (SystemClock.elapsedRealtime() - LJIIIIZZ > 2000 && !c2370781HkX.LIZIZ.isAppForeground()) {
            LIZIZ();
            C2370771HkW.LJFF(C1302040jsV.LIZIZ(str, str2), 1);
        } else {
            if (LJII(j)) {
                return;
            }
            if (this.LJI != null) {
                LIZIZ();
                C2370771HkW.LJFF(C1302040jsV.LIZIZ(str, str2), 0);
                this.LJI.LIZJ(j, str, str2);
            } else {
                LIZIZ();
                C2370771HkW.LJFF(C1302040jsV.LIZIZ(str, str2), 4);
                C2370841Hkd.LIZLLL("BootProtector", "machine is null,so skip exception in addException");
            }
        }
    }
}
