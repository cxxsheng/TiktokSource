package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0iOB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244800iOB {
    public final Integer LIZ;
    public JSONObject LIZIZ;
    public final boolean LIZJ;
    public final Map<String, String> LIZLLL;
    public final Integer LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244800iOB) {
            return CheckNpe.checkEqual(((C1244800iOB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionAppLogHelper$ApiReportDataInRam:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1244800iOB() {
        this(null, null, false, null, null, null);
    }

    public C1244800iOB(Integer num, JSONObject jSONObject, boolean z, Map<String, String> map, Integer num2, String str) {
        this.LIZ = num;
        this.LIZIZ = jSONObject;
        this.LIZJ = z;
        this.LIZLLL = map;
        this.LJ = num2;
        this.LJFF = str;
    }
}
