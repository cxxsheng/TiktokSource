package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0b45, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963260b45 {

    @SerializedName("expire_time")
    public final long LIZ;

    @SerializedName("unit_disable")
    public final int LIZIZ;

    @SerializedName("pattern_confidence")
    public final float LIZJ;

    @SerializedName("patterns")
    public final List<String> LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C963260b45) {
            return CheckNpe.checkEqual(((C963260b45) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TokenConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C963260b45() {
        this(Long.MAX_VALUE, 0, 0.0f, CollectionsKt__CollectionsKt.emptyList());
    }

    public C963260b45(long j, int i, float f, List<String> list) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = list;
    }
}
