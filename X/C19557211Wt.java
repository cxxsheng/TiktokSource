package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.11Wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19557211Wt {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final List<String> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19557211Wt) {
            return CheckNpe.checkEqual(((C19557211Wt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RifleAdDownloadExtObj:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C19557211Wt() {
        this(null, "0", null, null, null, null);
    }

    public C19557211Wt(String str, String str2, String str3, String str4, List list, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = list;
    }
}
