package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rkr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709060Rkr {
    public final VideoPublishEditModel LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final AVMusic LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C709060Rkr)) {
            return false;
        }
        C709060Rkr c709060Rkr = (C709060Rkr) obj;
        return Intrinsics.areEqual(this.LIZ, c709060Rkr.LIZ) && this.LIZIZ == c709060Rkr.LIZIZ && this.LIZJ == c709060Rkr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c709060Rkr.LIZLLL) && this.LJ == c709060Rkr.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        AVMusic aVMusic = this.LIZLLL;
        return ((iHashCode + (aVMusic == null ? 0 : aVMusic.hashCode())) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditActivityData(videoPublishEditModel=");
        sb.append(this.LIZ);
        sb.append(", mIsFromSysShare=");
        sb.append(this.LIZIZ);
        sb.append(", draftToEditFrom=");
        sb.append(this.LIZJ);
        sb.append(", mOldMusicModel=");
        sb.append(this.LIZLLL);
        sb.append(", isFromPhotoChooseTab=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C709060Rkr(VideoPublishEditModel videoPublishEditModel, boolean z, int i, AVMusic aVMusic, boolean z2) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        this.LIZ = videoPublishEditModel;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = aVMusic;
        this.LJ = z2;
    }
}
