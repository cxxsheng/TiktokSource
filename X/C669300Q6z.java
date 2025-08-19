package X;

import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ui.BackgroundLoadCallback;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.livesdk.config.LiveBlurBgConfig;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C669300Q6z extends BaseLiveBackground {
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
        return LiveAudioBgConfig.useStaticBackground(isAnchor());
    }

    public C669300Q6z(HSImageView hSImageView, HSImageView hSImageView2, BackgroundLoadCallback backgroundLoadCallback) {
        super(false, true, hSImageView, hSImageView2, null, null, null, backgroundLoadCallback);
    }
}
