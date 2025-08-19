package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qy3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574560qy3 {

    @SerializedName("component_id")
    public final Integer LIZ;

    @SerializedName("template_data")
    public final String LIZIZ;

    @SerializedName("template_file_type")
    public final Integer LIZJ;

    @SerializedName("template_uri")
    public final String LIZLLL;

    @SerializedName("template_url")
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1574560qy3) {
            return CheckNpe.checkEqual(((C1574560qy3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public C1574560qy3() {
        this(null, null, null, null, null);
    }

    public C1574560qy3(Integer num, String str, Integer num2, String str2, String str3) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
