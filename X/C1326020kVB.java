package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kVB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326020kVB {
    public static final /* synthetic */ int LJII = 0;
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final UrlModel LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1326020kVB) {
            return CheckNpe.checkEqual(((C1326020kVB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedBottomVideoCutSamePresenter$BarInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1326020kVB(long j, String title, String templateTitle, UrlModel iconUrl, String templateCover, String authorId, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(templateTitle, "templateTitle");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(templateCover, "templateCover");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        this.LIZ = j;
        this.LIZIZ = title;
        this.LIZJ = templateTitle;
        this.LIZLLL = iconUrl;
        this.LJ = templateCover;
        this.LJFF = authorId;
        this.LJI = i;
    }
}
