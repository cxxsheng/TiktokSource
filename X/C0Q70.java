package X;

import android.graphics.Path;
import android.widget.ImageView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ui.BackgroundLoadCallback;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.ui.ClipImageView;
import com.bytedance.android.live.ui.IVideoThemeView;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q70, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0Q70 extends BaseLiveBackground {
    @Override // com.bytedance.android.live.ui.BaseLiveBackground
    public final int getPlaceHolder() {
        return 0;
    }

    @Override // com.bytedance.android.live.ui.BaseLiveBackground
    public final IVoiceLiveTheme getDefaultBackground() {
        IVoiceLiveTheme iVoiceLiveThemeLIZLLL = C666940Pz7.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(iVoiceLiveThemeLIZLLL, "videoTalkRoomDefaultTheme(...)");
        return iVoiceLiveThemeLIZLLL;
    }

    @Override // com.bytedance.android.live.ui.BaseLiveBackground
    public boolean useStaticBackground(IVoiceLiveTheme iVoiceLiveTheme) {
        return C309430Bxq.LJJLIIIJ(isAnchor(), false);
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

    @Override // com.bytedance.android.live.ui.BaseLiveBackground, com.bytedance.android.live.ui.IThemeElement
    public final void onUnload(IVoiceLiveTheme iVoiceLiveTheme) {
        super.onUnload(iVoiceLiveTheme);
        if (getStaticBackground() instanceof ClipImageView) {
            HSImageView staticBackground = getStaticBackground();
            Intrinsics.checkNotNull(staticBackground, "null cannot be cast to non-null type com.bytedance.android.live.ui.ClipImageView");
            ((ClipImageView) staticBackground).setMClipPath(null);
        }
        if (getAnimateBackground() instanceof ClipImageView) {
            HSImageView animateBackground = getAnimateBackground();
            Intrinsics.checkNotNull(animateBackground, "null cannot be cast to non-null type com.bytedance.android.live.ui.ClipImageView");
            ((ClipImageView) animateBackground).setMClipPath(null);
        }
    }

    public C0Q70(boolean z, ClipImageView clipImageView, ClipImageView clipImageView2, C664420Pv3 c664420Pv3) {
        super(z, false, clipImageView, clipImageView2, null, null, null, c664420Pv3);
    }

    public C0Q70(HSImageView hSImageView, HSImageView hSImageView2, IVideoThemeView iVideoThemeView, HSImageView hSImageView3, ImageView imageView, BackgroundLoadCallback backgroundLoadCallback) {
        super(false, true, hSImageView, hSImageView2, iVideoThemeView, hSImageView3, imageView, backgroundLoadCallback);
    }
}
