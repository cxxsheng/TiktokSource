package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ica, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253730ica {

    @SerializedName("page_class_name")
    public final String LIZ;

    @SerializedName("is_page_url_in_extra")
    public final boolean LIZIZ;

    @SerializedName("enable_upload_extra")
    public final boolean LIZJ;

    @SerializedName("page_url_value_in_extra_key_name")
    public final String LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1253730ica) {
            return CheckNpe.checkEqual(((C1253730ica) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageReportConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public C1253730ica(String str, boolean z, boolean z2, String str2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = str2;
    }
}
