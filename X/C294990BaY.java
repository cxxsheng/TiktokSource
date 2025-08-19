package X;

import android.net.Uri;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.config.LIVE_AUDIO_LIVE_WEBP;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;

/* renamed from: X.0BaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294990BaY implements InterfaceC1443860nZF {
    public final HSImageView a;
    public final HSImageView b;

    public final void LIZ(float f) {
        HSImageView hSImageView = this.a;
        if (hSImageView != null) {
            hSImageView.setAlpha(0.6f);
        }
        HSImageView hSImageView2 = this.b;
        if (hSImageView2 != null) {
            hSImageView2.setAlpha(0.6f);
        }
    }

    @Override // X.InterfaceC1443860nZF
    public final void LLLLLLLZIL(ImageModel imageModel) {
        if (imageModel == null) {
            HSImageView hSImageView = this.a;
            if (hSImageView != null) {
                hSImageView.setController(null);
                return;
            }
            return;
        }
        ImageLoader.LJFF(this.a, imageModel);
    }

    @Override // X.InterfaceC1443860nZF
    public final void LLFF(IVoiceLiveTheme iVoiceLiveTheme) {
        if (iVoiceLiveTheme == null) {
            HSImageView hSImageView = this.b;
            if (hSImageView != null) {
                hSImageView.setController(null);
                return;
            }
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        if (!iVoiceLiveTheme.isUgcImage() && VoiceLiveTheme.isImageModelValid(iVoiceLiveTheme.getEffectAvatarTalk())) {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, iVoiceLiveTheme.getEffectAvatarTalk()));
        } else {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(LIVE_AUDIO_LIVE_WEBP.INSTANCE.getValue()));
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        HSImageView hSImageView2 = this.b;
        if (hSImageView2 != null) {
            hSImageView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    public C294990BaY(HSImageView hSImageView, HSImageView hSImageView2) {
        this.a = hSImageView;
        this.b = hSImageView2;
    }
}
