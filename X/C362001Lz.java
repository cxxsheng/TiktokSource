package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C362001Lz {

    @SerializedName("tag_id")
    public final long LIZ;

    @SerializedName("tag_name")
    public final String LIZIZ;

    @SerializedName("level")
    public final long LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C362001Lz) {
            return CheckNpe.checkEqual(((C362001Lz) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RoomTagV4:%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C362001Lz(long j, String tagName, long j2) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        this.LIZ = j;
        this.LIZIZ = tagName;
        this.LIZJ = j2;
    }
}
