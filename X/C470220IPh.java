package X;

import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoModel;

/* renamed from: X.0IPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470220IPh implements VideoInfoListener {
    public static final C470220IPh a = new C470220IPh();

    @Override // com.ss.ttvideoengine.VideoInfoListener
    public final boolean onFetchedVideoInfo(VideoModel videoModel) {
        C652010Pb2.LIZLLL(videoModel.toString());
        return false;
    }
}
