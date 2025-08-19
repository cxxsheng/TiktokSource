package X;

import com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage;

/* renamed from: X.0QAF, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QAF {
    public static final boolean LIZ(ISpeakingImage iSpeakingImage) {
        if (iSpeakingImage != null && iSpeakingImage.getLow() != null && iSpeakingImage.getMedium() != null && iSpeakingImage.getHigh() != null) {
            return true;
        }
        return false;
    }
}
