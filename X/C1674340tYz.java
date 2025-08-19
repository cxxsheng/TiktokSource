package X;

import com.ss.android.ugc.aweme.familiar.feed.api.story.model.StoryLoadDirection;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674340tYz {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public String LJIILIIL;
    public StoryLoadDirection LJIILJJIL;

    public C1674340tYz(Aweme aweme, String enterFromStr, int i, long j, long j2, boolean z, String str) {
        boolean zIsLifeStyle;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFromStr, "enterFromStr");
        String authorUid = aweme.getAuthorUid();
        authorUid = authorUid == null ? "" : authorUid;
        String secAuthorUid = aweme.getSecAuthorUid();
        secAuthorUid = secAuthorUid == null ? "" : secAuthorUid;
        User author = aweme.getAuthor();
        if (author != null) {
            zIsLifeStyle = author.isLifeStyle();
        } else {
            zIsLifeStyle = false;
        }
        boolean zIsFamiliar = aweme.isFamiliar();
        String hasInsertCreateTime = aweme.getHasInsertCreateTime();
        hasInsertCreateTime = hasInsertCreateTime == null ? "" : hasInsertCreateTime;
        boolean zLJIILL = C21629519e6.LJIILL(aweme);
        String storyUpload = aweme.getStoryUpload();
        this.LIZ = authorUid;
        this.LIZIZ = secAuthorUid;
        this.LIZJ = enterFromStr;
        this.LIZLLL = i;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = zIsLifeStyle;
        this.LJII = zIsFamiliar;
        this.LJIIIIZZ = z;
        this.LJIIIZ = hasInsertCreateTime;
        this.LJIIJ = zLJIILL ? 1 : 0;
        this.LJIIJJI = str;
        this.LJIIL = storyUpload;
        this.LJIILIIL = "";
        this.LJIILJJIL = StoryLoadDirection.LOAD_MORE;
    }
}
