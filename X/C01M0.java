package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01M0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01M0 {

    @SerializedName("tag_id")
    public final long LIZ;

    @SerializedName("tag_name")
    public final String LIZIZ;

    @SerializedName("prob")
    public final float LIZJ;

    @SerializedName("level")
    public final long LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Float.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01M0) {
            return CheckNpe.checkEqual(((C01M0) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RoomTag:%s,%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public C01M0(long j, String tagName, float f, long j2) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        this.LIZ = j;
        this.LIZIZ = tagName;
        this.LIZJ = f;
        this.LIZLLL = j2;
    }
}
