package com.bytedance.android.livesdk.interactivity.publicscreen.preview;

import X.C305290BrA;
import X.InterfaceC2359391HHi;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.publicscreen.preview.PhotoViewerDialogFragment;
import com.bytedance.android.livesdk.interactivity.publicscreen.preview.transition.TransitionPhotoDraweeView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PhotoViewerDialogFragment extends DialogFragment implements SceneInterface {
    public static final C305290BrA Companion = new Object() { // from class: X.0BrA
    };
    public float backgroundAlphaFactor = 1.0f;
    public float backgroundAlphaFactorWhenDragEnd = 1.0f;
    public ImageView closeButton;
    public TransitionPhotoDraweeView picView;
    public ConstraintLayout rootView;
    public String url;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/interactivity/publicscreen/preview/PhotoViewerDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PhotoViewerDialogFragment";
    }

    public final String getUrl() {
        return this.url;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Dialog dialog = getDialog();
        if (dialog != null && dialog.isShowing()) {
            dismiss();
        }
        TransitionPhotoDraweeView transitionPhotoDraweeView = this.picView;
        if (transitionPhotoDraweeView != null) {
            transitionPhotoDraweeView.o.clear();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.gravity = 17;
                attributes.width = -1;
                attributes.height = -1;
                window.setAttributes(attributes);
            }
        }
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.dismissAllowingStateLoss();
    }

    @JvmStatic
    public static final PhotoViewerDialogFragment newInstance(String imageUrl) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        PhotoViewerDialogFragment photoViewerDialogFragment = new PhotoViewerDialogFragment();
        photoViewerDialogFragment.setUrl(imageUrl);
        return photoViewerDialogFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TransitionPhotoDraweeView transitionPhotoDraweeView = this.picView;
        if (transitionPhotoDraweeView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(this.url);
            transitionPhotoDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            transitionPhotoDraweeView.o.add(new InterfaceC2359391HHi() { // from class: X.0Br9
                @Override // X.InterfaceC2359391HHi
                public final void onTransitionBegin(int i) {
                }

                @Override // X.InterfaceC2359391HHi
                public final void onTransitionEnd(int i) {
                    if (i != 2) {
                        if (i == 3) {
                            PhotoViewerDialogFragment photoViewerDialogFragment = this.LIZ;
                            photoViewerDialogFragment.backgroundAlphaFactorWhenDragEnd = photoViewerDialogFragment.backgroundAlphaFactor;
                            return;
                        }
                        return;
                    }
                    this.LIZ.dismiss();
                }

                @Override // X.InterfaceC2359391HHi
                public final void onTransitionChanged(int i, float f) {
                    Drawable background;
                    PhotoViewerDialogFragment photoViewerDialogFragment = this.LIZ;
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    f = 1.0f;
                                } else {
                                    f = 1 - Math.max(f, 0.0f);
                                }
                            } else {
                                f = photoViewerDialogFragment.backgroundAlphaFactorWhenDragEnd * (1 - f);
                            }
                        } else {
                            float f2 = photoViewerDialogFragment.backgroundAlphaFactorWhenDragEnd;
                            f = f2 + ((1 - f2) * f);
                        }
                    }
                    photoViewerDialogFragment.backgroundAlphaFactor = f;
                    ConstraintLayout constraintLayout = this.LIZ.rootView;
                    if (constraintLayout != null && (background = constraintLayout.getBackground()) != null) {
                        background.setAlpha((int) (this.LIZ.backgroundAlphaFactor * 255));
                    }
                }
            });
        }
        ImageView imageView = this.closeButton;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, CameraPositionConfigMaxFrameSize.DEFAULT));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ConstraintLayout constraintLayout;
        TransitionPhotoDraweeView transitionPhotoDraweeView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3e8b, viewGroup, true);
            ImageView imageView = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            } else {
                constraintLayout = null;
            }
            this.rootView = constraintLayout;
            if (constraintLayout != null) {
                transitionPhotoDraweeView = (TransitionPhotoDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.tcg);
            } else {
                transitionPhotoDraweeView = null;
            }
            this.picView = transitionPhotoDraweeView;
            ConstraintLayout constraintLayout2 = this.rootView;
            if (constraintLayout2 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.cya);
            }
            this.closeButton = imageView;
            ConstraintLayout constraintLayout3 = this.rootView;
            if (constraintLayout3 != null) {
                constraintLayout3.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
        }
        return this.rootView;
    }
}
