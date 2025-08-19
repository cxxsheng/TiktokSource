package X;

import android.graphics.Path;
import android.widget.ImageView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.ui.ClipImageView;
import com.bytedance.android.live.ui.IVideoThemeView;
import com.bytedance.android.livesdk.config.LiveBlurBgConfig;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdk.radio.VideoThemeView;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q71, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q71 extends BaseLiveBackground {
    public boolean LJIJ;

    @Override // com.bytedance.android.live.ui.BaseLiveBackground
    public final IVoiceLiveTheme getDefaultBackground() {
        IVoiceLiveTheme iVoiceLiveThemeDefaultVoiceLiveTheme = LiveAudioBgConfig.defaultVoiceLiveTheme();
        Intrinsics.checkNotNullExpressionValue(iVoiceLiveThemeDefaultVoiceLiveTheme, "defaultVoiceLiveTheme(...)");
        return iVoiceLiveThemeDefaultVoiceLiveTheme;
    }

    @Override // com.bytedance.android.live.ui.BaseLiveBackground
    public final int getPlaceHolder() {
        if (((LiveBlurBgConfig) C0Q6W.r3.getValue(null, C0Q6W.LIZ[456])).audioPlaceHolder) {
            return 0;
        }
        return R.drawable.__res_0x7f0860af;
    }

    @Override // com.bytedance.android.live.ui.BaseLiveBackground
    public final boolean useStaticBackground(IVoiceLiveTheme iVoiceLiveTheme) {
        if (!this.LJIJ && !LiveAudioBgConfig.useStaticBackground(isAnchor())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.ui.BaseLiveBackground
    public final void LJII(Path clipPath) {
        Intrinsics.checkNotNullParameter(clipPath, "clipPath");
        if (getStaticBackground() instanceof ClipImageView) {
            HSImageView staticBackground = getStaticBackground();
            Intrinsics.checkNotNull(staticBackground, "null cannot be cast to non-null type com.bytedance.android.live.ui.ClipImageView");
            ((ClipImageView) staticBackground).setMClipPath(clipPath);
        }
        if (getAnimateBackground() instanceof ClipImageView) {
            HSImageView animateBackground = getAnimateBackground();
            Intrinsics.checkNotNull(animateBackground, "null cannot be cast to non-null type com.bytedance.android.live.ui.ClipImageView");
            ((ClipImageView) animateBackground).setMClipPath(clipPath);
        }
    }

    public final void LJIIIIZZ(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVisibility: visible=");
        sb.append(z);
        sb.append(" & source=");
        sb.append(str);
        ALogger.i("[VoiceTalk]BaseLiveBackground", StringBuilderCache.release(sb));
        if (z) {
            HSImageView staticBackground = getStaticBackground();
            if (staticBackground != null) {
                staticBackground.setAlpha(1.0f);
            }
            HSImageView animateBackground = getAnimateBackground();
            if (animateBackground != null) {
                animateBackground.setAlpha(1.0f);
            }
            IVideoThemeView videoBackground = getVideoBackground();
            if (videoBackground != null) {
                videoBackground.setThemeViewAlpha(1.0f);
            }
            HSImageView auditingMaskView = getAuditingMaskView();
            if (auditingMaskView != null) {
                auditingMaskView.setAlpha(1.0f);
            }
            ImageView videoDarkMask = getVideoDarkMask();
            if (videoDarkMask != null) {
                videoDarkMask.setAlpha(1.0f);
                return;
            }
            return;
        }
        HSImageView staticBackground2 = getStaticBackground();
        if (staticBackground2 != null) {
            staticBackground2.setAlpha(0.0f);
        }
        HSImageView animateBackground2 = getAnimateBackground();
        if (animateBackground2 != null) {
            animateBackground2.setAlpha(0.0f);
        }
        IVideoThemeView videoBackground2 = getVideoBackground();
        if (videoBackground2 != null) {
            videoBackground2.setThemeViewAlpha(0.0f);
        }
        HSImageView auditingMaskView2 = getAuditingMaskView();
        if (auditingMaskView2 != null) {
            auditingMaskView2.setAlpha(0.0f);
        }
        ImageView videoDarkMask2 = getVideoDarkMask();
        if (videoDarkMask2 == null) {
            return;
        }
        videoDarkMask2.setAlpha(0.0f);
    }

    public C0Q71(boolean z, ClipImageView clipImageView, ClipImageView clipImageView2, VideoThemeView videoThemeView, HSImageView hSImageView, ImageView imageView, C0Q4E c0q4e) {
        super(z, false, clipImageView, clipImageView2, videoThemeView, hSImageView, imageView, c0q4e);
    }
}
