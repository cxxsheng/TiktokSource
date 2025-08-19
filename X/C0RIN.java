package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RIN, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RIN {
    public final CommerceModel LIZ;
    public final boolean LIZIZ;
    public final CommentVideoModel LIZJ;
    public final int LIZLLL;
    public final List<User> LJ;
    public final int LJFF;
    public final boolean LJI;
    public final NearbyModel LJII;
    public final AnchorNoteModel LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RIN)) {
            return false;
        }
        C0RIN c0rin = (C0RIN) obj;
        return Intrinsics.areEqual(this.LIZ, c0rin.LIZ) && this.LIZIZ == c0rin.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0rin.LIZJ) && this.LIZLLL == c0rin.LIZLLL && Intrinsics.areEqual(this.LJ, c0rin.LJ) && this.LJFF == c0rin.LJFF && this.LJI == c0rin.LJI && Intrinsics.areEqual(this.LJII, c0rin.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0rin.LJIIIIZZ);
    }

    public final int hashCode() {
        CommerceModel commerceModel = this.LIZ;
        int iHashCode = (((commerceModel == null ? 0 : commerceModel.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        CommentVideoModel commentVideoModel = this.LIZJ;
        int iHashCode2 = (((iHashCode + (commentVideoModel == null ? 0 : commentVideoModel.hashCode())) * 31) + this.LIZLLL) * 31;
        List<User> list = this.LJ;
        int iHashCode3 = (((((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        NearbyModel nearbyModel = this.LJII;
        int iHashCode4 = (iHashCode3 + (nearbyModel == null ? 0 : nearbyModel.hashCode())) * 31;
        AnchorNoteModel anchorNoteModel = this.LJIIIIZZ;
        return iHashCode4 + (anchorNoteModel != null ? anchorNoteModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoEditBackRecordEvent(commerceModel=");
        sb.append(this.LIZ);
        sb.append(", needCleanMusic=");
        sb.append(this.LIZIZ);
        sb.append(", commentVideoModel=");
        sb.append(this.LIZJ);
        sb.append(", isPrivate=");
        sb.append(this.LIZLLL);
        sb.append(", excludeUserList=");
        sb.append(this.LJ);
        sb.append(", allowRecommend=");
        sb.append(this.LJFF);
        sb.append(", isQuickSaveLocal=");
        sb.append(this.LJI);
        sb.append(", nearbyModel=");
        sb.append(this.LJII);
        sb.append(", anchorNoteModel=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0RIN(CommerceModel commerceModel, boolean z, CommentVideoModel commentVideoModel, int i, List<? extends User> list, int i2, boolean z2, NearbyModel nearbyModel, AnchorNoteModel anchorNoteModel) {
        this.LIZ = commerceModel;
        this.LIZIZ = z;
        this.LIZJ = commentVideoModel;
        this.LIZLLL = i;
        this.LJ = list;
        this.LJFF = i2;
        this.LJI = z2;
        this.LJII = nearbyModel;
        this.LJIIIIZZ = anchorNoteModel;
    }
}
