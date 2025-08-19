package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.end.LandscapeFullPlayVideoActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.054X, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C054X {
    public static void LIZ(Context context, String url, String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new Intent(context, (Class<?>) LandscapeFullPlayVideoActivity.class);
        intent.putExtra("position", i);
        intent.putExtra("play_url", url);
        if (str != null) {
            intent.putExtra("click_event", str);
        }
        if (str2 != null) {
            intent.putExtra("click_event_params", str2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
