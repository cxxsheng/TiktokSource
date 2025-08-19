package com.bytedance.android.live.liveinteract.hamlet.view;

import X.C13336053r;
import X.C1621630sBy;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class HamletAvatarGuideDialog extends LiveDialogFragment {
    public static final C13336053r Companion = new Object() { // from class: X.053r
    };
    public HSImageView guideIv;

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        HSImageView hSImageView = this.guideIv;
        if (hSImageView != null) {
            hSImageView.setController(null);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b77);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
            window.setAttributes(attributes);
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            window.setDimAmount(0.34f);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.guideIv = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.muz);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("ARG_HAMLET_AVATAR_GUIDE_FILE")) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(string);
            Uri uri = Uri.parse(StringBuilderCache.release(sb));
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0O3F
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    if (animatable instanceof AnimatedDrawable2) {
                        AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                        final AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
                        animatedDrawable2.setAnimationBackend(new AnimationBackendDelegate<AnimationBackend>(animationBackend) { // from class: X.0krf
                            @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
                            public final int getLoopCount() {
                                return UserPublishActiveness.INVALID_VALUE;
                            }
                        });
                    }
                }
            });
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(uri);
            HSImageView hSImageView = this.guideIv;
            if (hSImageView != null) {
                hSImageView.setController(pipelineDraweeControllerBuilder.build());
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d9v);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 369));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d37e6, viewGroup, false);
    }
}
