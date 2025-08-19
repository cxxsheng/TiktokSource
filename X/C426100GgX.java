package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GgX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426100GgX {

    @SerializedName("close_days")
    public final float LIZ;

    @SerializedName("show_count")
    public final int LIZIZ;

    @SerializedName("hide_days")
    public final float LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C426100GgX) {
            return CheckNpe.checkEqual(((C426100GgX) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DraftBoxPromptShowConfig$Config:%s,%s,%s", LIZJ());
    }

    public final float LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C426100GgX() {
        this(7.0f, 3, 7.0f);
    }

    public C426100GgX(float f, int i, float f2) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = f2;
    }
}
