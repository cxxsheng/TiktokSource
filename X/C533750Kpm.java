package X;

import com.ss.android.ugc.aweme.services.publish.IShortVideoFutureDelegate;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;

/* renamed from: X.0Kpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533750Kpm extends AbstractC755840Te7 {
    public final IShortVideoFutureDelegate LIZ = C2268221DjV.LIZ().LJIIJJI().LJJI();

    @Override // X.AbstractC755840Te7
    public final C755690Tds LIZ(VideoPublishEditModel videoPublishEditModel) {
        return this.LIZ.createVideoSynthesisFuture(videoPublishEditModel, null);
    }

    @Override // X.AbstractC755840Te7
    public final void LIZIZ(VideoPublishEditModel videoPublishEditModel) {
        this.LIZ.isSaveToCamera(videoPublishEditModel);
    }

    public C533750Kpm(int i) {
    }
}
