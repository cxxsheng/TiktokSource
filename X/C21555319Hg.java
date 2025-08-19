package X;

import com.ss.android.excitingvideo.track.ITrackerListener;
import com.ss.android.excitingvideo.track.TrackEventModel;

/* renamed from: X.19Hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21555319Hg implements ITrackerListener {
    public ITrackerListener LIZ;

    @Override // com.ss.android.excitingvideo.track.ITrackerListener
    public void onTrackEvent(TrackEventModel trackEventModel) {
        ITrackerListener iTrackerListener = this.LIZ;
        if (iTrackerListener == null) {
            return;
        }
        iTrackerListener.onTrackEvent(trackEventModel);
    }
}
