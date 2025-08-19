package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785820wSn {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public int LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1785820wSn) {
            return CheckNpe.checkEqual(((C1785820wSn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlbumHistory:%s,%s,%s,%s,%s", LIZ());
    }

    public C1785820wSn(int i, int i2, int i3, String uid, String albumId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        this.LIZ = i;
        this.LIZIZ = uid;
        this.LIZJ = albumId;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
