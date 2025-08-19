package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460950Hve {
    public static final /* synthetic */ C460950Hve LIZ = new C460950Hve();

    public static void LIZ(int i, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        if (i != 0 && i != 1) {
            if (i == 2) {
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.HOME");
                intent.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivity, intent);
                return;
            }
            return;
        }
        fragmentActivity.moveTaskToBack(true);
    }
}
