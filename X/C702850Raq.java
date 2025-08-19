package X;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Raq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702850Raq extends AbstractC702920Rax {
    public final MediaModel LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final VideoSegment LIZLLL;
    public final boolean LJ;

    public C702850Raq(MediaModel newMediaModel, boolean z, boolean z2, VideoSegment videoSegment, boolean z3) {
        Intrinsics.checkNotNullParameter(newMediaModel, "newMediaModel");
        Intrinsics.checkNotNullParameter(videoSegment, "videoSegment");
        this.LIZ = newMediaModel;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = videoSegment;
        this.LJ = z3;
    }
}
