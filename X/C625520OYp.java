package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0OYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C625520OYp {

    @Serialized("audio_threshold")
    public int audioThreshold = 100;

    @Serialized("video_threshold")
    public int videoThreshold = CameraPositionSearchWaitTime.DEFAULT;

    public final int LIZ() {
        return this.audioThreshold;
    }

    public final int LIZIZ() {
        return this.videoThreshold;
    }
}
