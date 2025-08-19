package X;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.bytertc.engine.VideoStreamDescription;

/* renamed from: X.0P0D, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P0D {
    public static final VideoStreamDescription LIZ;

    static {
        VideoStreamDescription.EncoderPreference encoderPreference = VideoStreamDescription.EncoderPreference.MaintainQuality;
        LIZ = new VideoStreamDescription(360, 640, 15, 800, encoderPreference.getValue());
        new VideoStreamDescription(272, 480, 15, LivePhotoEditExperiments.DEFAULT, encoderPreference.getValue());
    }
}
