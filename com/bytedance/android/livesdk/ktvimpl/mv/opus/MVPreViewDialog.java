package com.bytedance.android.livesdk.ktvimpl.mv.opus;

import X.AbstractC658040Pkl;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C656380Pi5;
import X.C656390Pi6;
import Y.ACListenerS28S0200000_15;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.view.PreviewProgressView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MVPreViewDialog extends DialogFragment {
    public static final C656380Pi5 Companion = new Object() { // from class: X.0Pi5
    };
    public Function1<? super TextView, Unit> bottomBtnInitConfig;
    public final String cover;
    public HSImageView coverImg;
    public long duration;
    public final View mInteractView;
    public PreviewProgressView mPreviewProgressView;
    public Function1<? super Boolean, Unit> playClickListener;
    public final AbstractC658040Pkl<?> playerClient;
    public final Function1<C656390Pi6, Unit> previewMvInfoCb;
    public TextureView renderView;
    public final Function0<Unit> selectedListener;
    public final String videoUrl;

    public final Function1<TextView, Unit> getBottomBtnInitConfig() {
        return this.bottomBtnInitConfig;
    }

    public final String getCover() {
        return this.cover;
    }

    public final View getMInteractView() {
        return this.mInteractView;
    }

    public final Function1<Boolean, Unit> getPlayClickListener() {
        return this.playClickListener;
    }

    public final AbstractC658040Pkl<?> getPlayerClient() {
        return this.playerClient;
    }

    public final Function1<C656390Pi6, Unit> getPreviewMvInfoCb() {
        return this.previewMvInfoCb;
    }

    public final Function0<Unit> getSelectedListener() {
        return this.selectedListener;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final HSImageView getCoverImg() {
        HSImageView hSImageView = this.coverImg;
        if (hSImageView != null) {
            return hSImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coverImg");
        return null;
    }

    public final TextureView getRenderView() {
        TextureView textureView = this.renderView;
        if (textureView != null) {
            return textureView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("renderView");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.playerClient.stop();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Dialog dialog;
        Window window;
        super.onStart();
        if (getDialog() != null && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    public final void setBottomBtnInitConfig(Function1<? super TextView, Unit> function1) {
        this.bottomBtnInitConfig = function1;
    }

    public final void setPlayClickListener(Function1<? super Boolean, Unit> function1) {
        this.playClickListener = function1;
    }

    public final void setCoverImg(HSImageView hSImageView) {
        Intrinsics.checkNotNullParameter(hSImageView, "<set-?>");
        this.coverImg = hSImageView;
    }

    public final void setRenderView(TextureView textureView) {
        Intrinsics.checkNotNullParameter(textureView, "<set-?>");
        this.renderView = textureView;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.playerClient.stop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
        }
    }

    public final void playPreview(Surface surface) {
        this.playerClient.setSurface(surface);
        this.playerClient.setDataSource(this.videoUrl);
        this.playerClient.start();
    }

    public final boolean show(Context context) {
        FragmentActivity fragmentActivityLIZIZ;
        FragmentManager supportFragmentManager;
        if (context != null && (fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context)) != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
            show(supportFragmentManager, "");
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 800));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._25z_res_0x7f0abd14);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setRenderView((TextureView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fb__res_0x7f0a270e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setCoverImg((HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getRenderView(), new ACListenerS28S0200000_15(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.skm), 6));
        PreviewProgressView previewProgressView = (PreviewProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uj7);
        previewProgressView.setProgressColor(C1621630sBy.LJ(R.color.__res_0x7f06203e));
        previewProgressView.setDragProgressListener(new ALambdaS899S0100000_15(this, 653));
        previewProgressView.setProgress(0.0f);
        this.mPreviewProgressView = previewProgressView;
        View view2 = this.mInteractView;
        if (view2 != null) {
            ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(view2);
            if (viewGroupLJIILLIIL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, this.mInteractView);
            }
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wjk);
            if (viewGroup != null) {
                viewGroup.addView(view2);
            }
        }
        String str = this.cover;
        if (str != null && (!TextUtils.isEmpty(str))) {
            getCoverImg().setImageURI(str);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1y1_res_0x7f0ab5b0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            if (this.mInteractView == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 801));
            Function1<? super TextView, Unit> function1 = this.bottomBtnInitConfig;
            if (function1 != null) {
                function1.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
        }
        getRenderView().setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0Pi4
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.a.playPreview(new Surface(surface));
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.playerClient.setLooping(true);
        this.playerClient.LJIIJJI(this.previewMvInfoCb);
        this.playerClient.LJIIJ(new ALambdaS899S0100000_15(this, 652));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2022, viewGroup, false);
    }

    public MVPreViewDialog(String str, String videoUrl, View view, AbstractC658040Pkl<?> playerClient, Function0<Unit> selectedListener) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(playerClient, "playerClient");
        Intrinsics.checkNotNullParameter(selectedListener, "selectedListener");
        this.cover = str;
        this.videoUrl = videoUrl;
        this.mInteractView = view;
        this.playerClient = playerClient;
        this.selectedListener = selectedListener;
        this.previewMvInfoCb = new ALambdaS899S0100000_15(this, 654);
    }
}
