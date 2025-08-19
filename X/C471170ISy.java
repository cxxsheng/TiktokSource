package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ISy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471170ISy {

    @SerializedName("collect_expose_screen_size_small")
    public int LIZ;

    @SerializedName("collect_expose_screen_size_big")
    public int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471170ISy) {
            return CheckNpe.checkEqual(((C471170ISy) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectExposeUISize:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C471170ISy() {
        this(640, 880);
    }

    public C471170ISy(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
