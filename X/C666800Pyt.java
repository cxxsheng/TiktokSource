package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ui.IThemeElement;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666800Pyt implements IThemeElement {
    public final HSImageView LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;

    public final void LIZLLL() {
        this.LIZ.setController(null);
        this.LIZ.setVisibility(8);
    }

    @Override // com.bytedance.android.live.ui.IThemeElement
    public final void onUnload(IVoiceLiveTheme iVoiceLiveTheme) {
        LIZLLL();
    }

    @Override // com.bytedance.android.live.ui.IThemeElement
    public final void onLoad(IVoiceLiveTheme iVoiceLiveTheme) {
        if (iVoiceLiveTheme != null) {
            LIZIZ(iVoiceLiveTheme);
            LIZJ(iVoiceLiveTheme);
        }
    }

    @Override // com.bytedance.android.live.ui.IThemeElement
    public final void onThemeChanged(IVoiceLiveTheme iVoiceLiveTheme) {
        if (iVoiceLiveTheme != null) {
            LIZIZ(iVoiceLiveTheme);
            LIZJ(iVoiceLiveTheme);
        }
    }

    public final void LIZIZ(IVoiceLiveTheme iVoiceLiveTheme) {
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        if (!iVoiceLiveTheme.isUgcImage() && IVoiceLiveTheme.Companion.isImageModelValid(iVoiceLiveTheme.getEffectAvatarTalk())) {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, iVoiceLiveTheme.getEffectAvatarTalk()));
        } else {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(C0Q6W.LJIJJ());
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(this.LIZJ);
        this.LIZ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        UtilityKotlinExtentionsKt.LJIL(this.LIZ);
    }

    @Override // com.bytedance.android.live.ui.IThemeElement
    public final void LIZ(boolean z) {
        Animatable animatable;
        DraweeController controller;
        Animatable animatable2;
        Animatable animatable3;
        DraweeController controller2;
        Animatable animatable4;
        this.LIZJ = z;
        if (this.LIZ.getVisibility() == 0) {
            if (z) {
                DraweeController controller3 = this.LIZ.getController();
                if (controller3 != null && (animatable3 = controller3.getAnimatable()) != null && !animatable3.isRunning() && (controller2 = this.LIZ.getController()) != null && (animatable4 = controller2.getAnimatable()) != null) {
                    animatable4.start();
                    return;
                }
                return;
            }
            DraweeController controller4 = this.LIZ.getController();
            if (controller4 == null || (animatable = controller4.getAnimatable()) == null || !animatable.isRunning() || (controller = this.LIZ.getController()) == null || (animatable2 = controller.getAnimatable()) == null) {
                return;
            }
            animatable2.stop();
        }
    }

    public final void LIZJ(IVoiceLiveTheme iVoiceLiveTheme) {
        if (this.LIZIZ) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            if (iVoiceLiveTheme != null && !iVoiceLiveTheme.isUgcImage() && IVoiceLiveTheme.Companion.isImageModelValid(iVoiceLiveTheme.getEffectAvatarTalk())) {
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, iVoiceLiveTheme.getEffectAvatarTalk()));
            } else {
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(C0Q6W.LJIJJ());
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(this.LIZJ);
            this.LIZ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            UtilityKotlinExtentionsKt.LJIL(this.LIZ);
            return;
        }
        String strLJIJJ = C0Q6W.LJIJJ();
        if (TextUtils.isEmpty(strLJIJJ)) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri(Uri.parse(strLJIJJ));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(this.LIZJ);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        this.LIZ.setController(abstractDraweeControllerBuild);
        this.LIZ.setVisibility(0);
    }

    public C666800Pyt(HSImageView avatarEffect, boolean z) {
        Intrinsics.checkNotNullParameter(avatarEffect, "avatarEffect");
        this.LIZ = avatarEffect;
        this.LIZIZ = z;
        this.LIZJ = true;
    }
}
