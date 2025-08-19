package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList;
import com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage;

/* renamed from: X.0QAD, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QAD {
    public static final boolean LIZJ(IAudioSpeakingImageList iAudioSpeakingImageList) {
        ISpeakingImage maleImage;
        ISpeakingImage femaleImage;
        ISpeakingImage unknownImage;
        if (iAudioSpeakingImageList == null || iAudioSpeakingImageList.getMaleImage() == null || (maleImage = iAudioSpeakingImageList.getMaleImage()) == null || maleImage.getMedium() == null || iAudioSpeakingImageList.getFemaleImage() == null || (femaleImage = iAudioSpeakingImageList.getFemaleImage()) == null || femaleImage.getMedium() == null || iAudioSpeakingImageList.getUnknownImage() == null || (unknownImage = iAudioSpeakingImageList.getUnknownImage()) == null || unknownImage.getMedium() == null) {
            return false;
        }
        return true;
    }

    public static final IImageModel LIZIZ(IAudioSpeakingImageList iAudioSpeakingImageList, int i) {
        ISpeakingImage unknownImage;
        if (iAudioSpeakingImageList == null || iAudioSpeakingImageList.getUnknownImage() == null) {
            return null;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3 || (unknownImage = iAudioSpeakingImageList.getUnknownImage()) == null) {
                    return null;
                }
                return unknownImage.getHigh();
            }
            ISpeakingImage unknownImage2 = iAudioSpeakingImageList.getUnknownImage();
            if (unknownImage2 == null) {
                return null;
            }
            return unknownImage2.getMedium();
        }
        ISpeakingImage unknownImage3 = iAudioSpeakingImageList.getUnknownImage();
        if (unknownImage3 == null) {
            return null;
        }
        return unknownImage3.getLow();
    }

    public static final IImageModel LIZ(IAudioSpeakingImageList iAudioSpeakingImageList, int i, boolean z) {
        ISpeakingImage femaleImage;
        ISpeakingImage unknownImage;
        ISpeakingImage maleImage;
        ISpeakingImage audioStageSpeakingImage;
        if (z && iAudioSpeakingImageList != null && iAudioSpeakingImageList.getAudioStageSpeakingImage() != null) {
            if (iAudioSpeakingImageList == null || (audioStageSpeakingImage = iAudioSpeakingImageList.getAudioStageSpeakingImage()) == null) {
                return null;
            }
            return audioStageSpeakingImage.getMedium();
        }
        if (i == 1) {
            if (iAudioSpeakingImageList == null) {
                return null;
            }
            if (iAudioSpeakingImageList.getMaleImage() != null) {
                if (iAudioSpeakingImageList == null || (maleImage = iAudioSpeakingImageList.getMaleImage()) == null) {
                    return null;
                }
                return maleImage.getMedium();
            }
        } else if (i == 2) {
            if (iAudioSpeakingImageList == null) {
                return null;
            }
            if (iAudioSpeakingImageList.getFemaleImage() != null) {
                if (iAudioSpeakingImageList == null || (femaleImage = iAudioSpeakingImageList.getFemaleImage()) == null) {
                    return null;
                }
                return femaleImage.getMedium();
            }
        }
        if (iAudioSpeakingImageList == null || iAudioSpeakingImageList.getUnknownImage() == null || iAudioSpeakingImageList == null || (unknownImage = iAudioSpeakingImageList.getUnknownImage()) == null) {
            return null;
        }
        return unknownImage.getMedium();
    }
}
