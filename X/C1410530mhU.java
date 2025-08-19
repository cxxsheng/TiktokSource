package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410530mhU {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1410530mhU) {
            return CheckNpe.checkEqual(((C1410530mhU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorColumnPosterInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1410530mhU(String avatarUrl, String anchorUserID, String anchorNickname, String columnTitle, String columnIntroduction, String columnBackgroundUrl, String columnBackgroundColor) {
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(anchorUserID, "anchorUserID");
        Intrinsics.checkNotNullParameter(anchorNickname, "anchorNickname");
        Intrinsics.checkNotNullParameter(columnTitle, "columnTitle");
        Intrinsics.checkNotNullParameter(columnIntroduction, "columnIntroduction");
        Intrinsics.checkNotNullParameter(columnBackgroundUrl, "columnBackgroundUrl");
        Intrinsics.checkNotNullParameter(columnBackgroundColor, "columnBackgroundColor");
        this.LIZ = avatarUrl;
        this.LIZIZ = anchorUserID;
        this.LIZJ = anchorNickname;
        this.LIZLLL = columnTitle;
        this.LJ = columnIntroduction;
        this.LJFF = columnBackgroundUrl;
        this.LJI = columnBackgroundColor;
    }
}
