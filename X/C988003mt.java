package X;

import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentResizePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;

/* renamed from: X.03mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C988003mt extends Story2ContentResizePresenter {
    @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentResizePresenter
    public final float X() {
        Video video;
        Aweme aweme = this.j;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            return C988103mu.LIZ(this.j, (video.getHeight() * 1.0f) / video.getWidth());
        }
        return 0.0f;
    }
}
