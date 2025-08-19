package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.view.AnchorV3CommentActivity;

/* renamed from: X.0Cwv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334340Cwv {
    public static void LIZ(Context context, CommentParams commentParams) {
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) AnchorV3CommentActivity.class);
            intent.putExtra("comment_param_key", commentParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }
}
