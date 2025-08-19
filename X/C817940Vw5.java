package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.ocr.LifeServiceOCRScanActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vw5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817940Vw5 {
    public static void LIZ(Context context, int i, int i2, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) LifeServiceOCRScanActivity.class);
        intent.putExtra("key_direction", i);
        intent.putExtra("key_card_type", i2);
        intent.putExtra("key_ban_scan", z);
        intent.putExtra("key_ban_camera", z2);
        intent.putExtra("key_ban_album", z3);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.oc.lif54", "opocrscaac", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
