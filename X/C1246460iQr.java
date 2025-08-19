package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246460iQr {

    @SerializedName("default_value")
    public final String LIZ;

    @SerializedName("type_info")
    public final C775970UPg LIZIZ;

    @SerializedName("default_result")
    public final Object LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1246460iQr) {
            return CheckNpe.checkEqual(((C1246460iQr) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReturnConfig:%s,%s,%s", LIZJ());
    }

    public final Object LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final C775970UPg LIZLLL() {
        return this.LIZIZ;
    }

    public C1246460iQr() {
        this(null, null, null);
    }

    public C1246460iQr(String str, C775970UPg c775970UPg, Object obj) {
        this.LIZ = str;
        this.LIZIZ = c775970UPg;
        this.LIZJ = obj;
    }
}
