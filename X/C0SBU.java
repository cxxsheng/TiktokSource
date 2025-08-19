package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishPreviewActivity;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SBU, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SBU {
    public static Intent LIZ(FragmentActivity fragmentActivity, VideoPublishEditModel videoPublishEditModel, String str, int i) {
        Intent intent = new Intent();
        intent.setClass(fragmentActivity, ImagesPublishPreviewActivity.class);
        Intrinsics.checkNotNull(videoPublishEditModel, "null cannot be cast to non-null type java.io.Serializable");
        intent.putExtra("args", (Serializable) videoPublishEditModel);
        intent.putExtra("extra_images_album_index", i);
        intent.putExtra("extra_images_publish_title", str);
        return intent;
    }

    public static void LIZIZ(FragmentActivity activity, VideoPublishEditModel model, String str, SimpleDraweeView imageView, int i, PublishPageAnimation publishPageAnimation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intent intent = LIZ(activity, model, str, i);
        if (publishPageAnimation == null) {
            ViewCompat.setTransitionName(imageView, "picture_preview_transition");
            Bundle bundle = ActivityOptionsCompat.makeSceneTransitionAnimation(activity, imageView, "picture_preview_transition").toBundle();
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction.LIZ.getClass();
                Intrinsics.checkNotNullParameter(intent, "intent");
                LargeTransaction.LIZJ(intent, false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent, bundle);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent, bundle);
            return;
        }
        publishPageAnimation.LIZ(intent);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(activity, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
        publishPageAnimation.LIZLLL(activity);
    }
}
