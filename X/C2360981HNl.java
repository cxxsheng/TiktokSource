package X;

import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360981HNl {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final InterfaceC2361011HNo LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final List<GifEmoji> LJIIIIZZ;
    public final boolean LJIIIZ;
    public final LogPbBean LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2360981HNl)) {
            return false;
        }
        C2360981HNl c2360981HNl = (C2360981HNl) obj;
        return Intrinsics.areEqual(this.LIZ, c2360981HNl.LIZ) && this.LIZIZ == c2360981HNl.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2360981HNl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2360981HNl.LIZLLL) && Intrinsics.areEqual(this.LJ, c2360981HNl.LJ) && Intrinsics.areEqual(this.LJFF, c2360981HNl.LJFF) && Intrinsics.areEqual(this.LJI, c2360981HNl.LJI) && Intrinsics.areEqual(this.LJII, c2360981HNl.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2360981HNl.LJIIIIZZ) && this.LJIIIZ == c2360981HNl.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c2360981HNl.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2360981HNl.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2360981HNl.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2360981HNl.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        InterfaceC2361011HNo interfaceC2361011HNo = this.LJ;
        int iHashCode2 = (((((((((((iHashCode + (interfaceC2361011HNo == null ? 0 : interfaceC2361011HNo.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        LogPbBean logPbBean = this.LJIIJ;
        return ((((((iHashCode2 + (logPbBean != null ? logPbBean.hashCode() : 0)) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode();
    }

    public final String toString() {
        return "GifEmojiListRequestParam(keyword=" + this.LIZ + ", cursor=" + this.LIZIZ + ", awemeId=" + this.LIZJ + ", source=" + this.LIZLLL + ", requestProxy=" + this.LJ + ", awemeUid=" + this.LJFF + ", awemeTitle=" + this.LJI + ", awemeText=" + this.LJII + ", gifEmojiList=" + this.LJIIIIZZ + ", hasMore=" + this.LJIIIZ + ", logPb=" + this.LJIIJ + ", commentId=" + this.LJIIJJI + ", commentUid=" + this.LJIIL + ", commentText=" + this.LJIILIIL + ')';
    }

    public C2360981HNl(String keyword, int i, String awemeId, String source, InterfaceC2361011HNo interfaceC2361011HNo, String awemeUid, String awemeTitle, String awemeText, List<GifEmoji> gifEmojiList, boolean z, LogPbBean logPbBean, String commentId, String commentUid, String commentText) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(awemeUid, "awemeUid");
        Intrinsics.checkNotNullParameter(awemeTitle, "awemeTitle");
        Intrinsics.checkNotNullParameter(awemeText, "awemeText");
        Intrinsics.checkNotNullParameter(gifEmojiList, "gifEmojiList");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(commentUid, "commentUid");
        Intrinsics.checkNotNullParameter(commentText, "commentText");
        this.LIZ = keyword;
        this.LIZIZ = i;
        this.LIZJ = awemeId;
        this.LIZLLL = source;
        this.LJ = interfaceC2361011HNo;
        this.LJFF = awemeUid;
        this.LJI = awemeTitle;
        this.LJII = awemeText;
        this.LJIIIIZZ = gifEmojiList;
        this.LJIIIZ = z;
        this.LJIIJ = logPbBean;
        this.LJIIJJI = commentId;
        this.LJIIL = commentUid;
        this.LJIILIIL = commentText;
    }
}
