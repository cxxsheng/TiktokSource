package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471560IUl {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("sample_rate")
    public final float LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471560IUl) {
            return CheckNpe.checkEqual(((C471560IUl) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewInflateTeaConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public C471560IUl() {
        this(false, 0.05f);
    }

    public C471560IUl(boolean z, float f) {
        this.LIZ = z;
        this.LIZIZ = f;
    }
}
