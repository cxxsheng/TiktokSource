package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv4.containers.FullScreenGalleryDialogActivity;
import com.bytedance.android.shopping.anchorv4.containers.GalleryViewerParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cwg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334190Cwg {
    public static void LIZ(Context fromAct, GalleryViewerParams param, String str) {
        Activity activity;
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
        Intrinsics.checkNotNullParameter(param, "param");
        Intent intent = new Intent(fromAct, (Class<?>) FullScreenGalleryDialogActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("anchor_v4_gallery", param);
        bundle.putString("btm_source_token", str);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fromAct, intent);
        if ((fromAct instanceof Activity) && (activity = (Activity) fromAct) != null) {
            activity.overridePendingTransition(0, 0);
        }
    }
}
