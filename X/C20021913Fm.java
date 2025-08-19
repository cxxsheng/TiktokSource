package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20021913Fm {

    @SerializedName("ad_count")
    public final int LIZ;

    @SerializedName("creator_id")
    public final String LIZIZ;

    @SerializedName("pre_send_cnt")
    public final int LIZJ;

    @SerializedName("rit")
    public final int LIZLLL;

    @SerializedName("rt")
    public final int LJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20021913Fm) {
            return CheckNpe.checkEqual(((C20021913Fm) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimilarIncentiveAdInfo:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public C20021913Fm() {
        this(3, "2801002", 0, 28010, 0);
    }

    public C20021913Fm(int i, String creatorId, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        this.LIZ = i;
        this.LIZIZ = creatorId;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
