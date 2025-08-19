package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity;
import com.bytedance.android.shopping.buynow.data.model.BuyNowOrderSchema;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dhz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350560Dhz {
    public static void LIZ(Context context, String sessionId, Uri uri, BuyNowOrderSchema buyNowOrderSchema, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        BuyNowLog.LIZ("BuyNowFullscreenActivity", "launch fullscreen");
        Intent intent = new Intent(context, (Class<?>) BuyNowFullscreenActivity.class);
        intent.putExtra("PrefetchSessionId", sessionId);
        intent.putExtra("Schema", uri);
        intent.putExtra("OrderSchema", buyNowOrderSchema);
        intent.putExtra("source_btm_token", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
