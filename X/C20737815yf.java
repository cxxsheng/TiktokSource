package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ui.upload.PoiUploadImagePreviewActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20737815yf {
    @JvmStatic
    public static void LIZ(Context context, PoiBundle poiBundle, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) PoiUploadImagePreviewActivity.class);
        intent.putExtra("poi_bundle", poiBundle);
        intent.putExtra("choose_image_enter_method", str);
        intent.putExtra("choose_image_enter_from", str2);
        intent.putExtra("shoot_reward", z ? 1 : 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
