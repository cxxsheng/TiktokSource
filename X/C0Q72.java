package X;

import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ui.BackgroundLoadCallback;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;

/* renamed from: X.0Q72, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q72 extends C0Q70 {
    @Override // X.C0Q70, com.bytedance.android.live.ui.BaseLiveBackground
    public final boolean useStaticBackground(IVoiceLiveTheme iVoiceLiveTheme) {
        return C309430Bxq.LJJLIIIJ(isAnchor(), true);
    }

    public C0Q72(HSImageView hSImageView, HSImageView hSImageView2, BackgroundLoadCallback backgroundLoadCallback) {
        super(hSImageView, hSImageView2, null, null, null, backgroundLoadCallback);
    }
}
