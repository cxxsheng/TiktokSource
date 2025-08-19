package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.PhotosCommentCloseMobDetector;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dyg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075230dyg implements InterfaceC1049220dIj {
    public final C1075220dyf LIZ;
    public final PhotosCommentCloseMobDetector LIZIZ;
    public boolean LIZJ;

    @Override // X.InterfaceC1049220dIj
    public final void Vi() {
    }

    @Override // X.InterfaceC1049220dIj
    public final void Yi() {
        PhotosCommentCloseMobDetector photosCommentCloseMobDetector = this.LIZIZ;
        if (photosCommentCloseMobDetector != null) {
            photosCommentCloseMobDetector.pause();
        }
        this.LIZJ = false;
    }

    @Override // X.InterfaceC1049220dIj
    public final void onDestroy() {
        PhotosCommentCloseMobDetector photosCommentCloseMobDetector = this.LIZIZ;
        if (photosCommentCloseMobDetector != null) {
            photosCommentCloseMobDetector.LIZ("other_type");
        }
        this.LIZJ = false;
    }

    @Override // X.InterfaceC1049220dIj
    public final void onStop() {
        PhotosCommentCloseMobDetector photosCommentCloseMobDetector = this.LIZIZ;
        if (photosCommentCloseMobDetector != null) {
            photosCommentCloseMobDetector.LIZ("other_type");
        }
        this.LIZJ = false;
    }

    @Override // X.InterfaceC1049220dIj
    public final void onResume() {
        if (this.LIZ.LIZLLL) {
            PhotosCommentCloseMobDetector photosCommentCloseMobDetector = this.LIZIZ;
            if (photosCommentCloseMobDetector != null) {
                photosCommentCloseMobDetector.start();
            }
            this.LIZJ = true;
        }
    }

    @Override // X.InterfaceC1049220dIj
    public final void onStart() {
        if (this.LIZ.LIZLLL) {
            PhotosCommentCloseMobDetector photosCommentCloseMobDetector = this.LIZIZ;
            if (photosCommentCloseMobDetector != null) {
                photosCommentCloseMobDetector.start();
            }
            this.LIZJ = true;
        }
    }

    @Override // X.InterfaceC1049220dIj
    public final void Wi(String closeType) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        PhotosCommentCloseMobDetector photosCommentCloseMobDetector = this.LIZIZ;
        if (photosCommentCloseMobDetector != null) {
            photosCommentCloseMobDetector.LIZ("other_type");
        }
        this.LIZJ = false;
    }

    @Override // X.InterfaceC1049220dIj
    public void onInnerFlowLifeCycleEvent(Lifecycle.Event event) {
        PhotosCommentCloseMobDetector photosCommentCloseMobDetector;
        PhotosCommentCloseMobDetector photosCommentCloseMobDetector2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            if (!this.LIZJ && (photosCommentCloseMobDetector2 = this.LIZIZ) != null) {
                photosCommentCloseMobDetector2.start();
                return;
            }
            return;
        }
        if (event != Lifecycle.Event.ON_PAUSE || this.LIZJ || (photosCommentCloseMobDetector = this.LIZIZ) == null) {
            return;
        }
        photosCommentCloseMobDetector.pause();
    }

    public C1075230dyg(C1075220dyf commentState, PhotosCommentCloseMobDetector photosCommentCloseMobDetector) {
        Intrinsics.checkNotNullParameter(commentState, "commentState");
        this.LIZ = commentState;
        this.LIZIZ = photosCommentCloseMobDetector;
    }

    @Override // X.InterfaceC1049220dIj
    public final void Xi(String closeType, C03B7 trackParams) {
        long j;
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        PhotosCommentCloseMobDetector photosCommentCloseMobDetector = this.LIZIZ;
        if (photosCommentCloseMobDetector != null) {
            photosCommentCloseMobDetector.LIZ("other_type");
            j = photosCommentCloseMobDetector.a;
        } else {
            j = 0;
        }
        trackParams.LIZJ(Long.valueOf(j), "duration_middle", false, "default");
    }
}
