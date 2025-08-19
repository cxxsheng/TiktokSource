package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0U97, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U97 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("auto_apply_and_panel_show")
    public final boolean LIZIZ;

    @SerializedName("upload_insert_to_edit_panel")
    public final boolean LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0U97) {
            return CheckNpe.checkEqual(((C0U97) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiEffectInsertConfig:%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C0U97() {
        this(false, false, false);
    }

    public C0U97(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
