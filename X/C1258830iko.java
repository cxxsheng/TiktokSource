package X;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.crash.CrashType;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.legoImp.task.crash.ProcessPhoenix;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258830iko {
    public static Keva LIZ;

    public static void LIZ(CrashType crashType, Context context, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = LIZ;
        Keva keva2 = null;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("crashRecordRepo");
            keva = null;
        }
        keva.storeLong("crashTime", jCurrentTimeMillis);
        if (crashType != CrashType.ANR && ABManager.getInstance().getBooleanValue(true, "crash_reopen", ClientExpManager.crash_reopen()) && jCurrentTimeMillis - j > 600000) {
            Keva keva3 = LIZ;
            if (keva3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("crashRecordRepo");
            } else {
                keva2 = keva3;
            }
            keva2.storeBoolean("crashReopen", true);
            Intent mainActivityIntent = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(context);
            mainActivityIntent.addFlags(268468224);
            Intent intent = new Intent(context, (Class<?>) ProcessPhoenix.class);
            intent.addFlags(268435456);
            intent.putParcelableArrayListExtra("phoenix_restart_intents", new ArrayList<>(Arrays.asList(mainActivityIntent)));
            intent.putExtra("phoenix_main_process_pid", Process.myPid());
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }
}
