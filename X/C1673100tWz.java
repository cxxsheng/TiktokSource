package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673100tWz implements InterfaceC374620Efh {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1673100tWz) {
            return CheckNpe.checkEqual(((C1673100tWz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PhotoPageChangeEventModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("from_pos", this.LIZ);
        jSONObject.put("to_pos", this.LIZIZ);
        jSONObject.put("to_pos_uri", this.LIZJ);
        jSONObject.put("is_by_hand", this.LIZLLL);
        jSONObject.put("is_in_fullpage", this.LJ);
        jSONObject.put("play_times", this.LJFF);
        return jSONObject;
    }

    public C1673100tWz(String toPosUri, int i, boolean z, int i2, int i3, boolean z2) {
        Intrinsics.checkNotNullParameter(toPosUri, "toPosUri");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = toPosUri;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = i3;
    }
}
