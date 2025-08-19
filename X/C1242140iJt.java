package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.logbook.tessa.data.RouterTessa;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242140iJt {

    @SerializedName("tessa")
    public final RouterTessa LIZ;

    @SerializedName("sample_checkin_url")
    public String LIZIZ;
    public final transient String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1242140iJt)) {
            return false;
        }
        C1242140iJt c1242140iJt = (C1242140iJt) obj;
        return Intrinsics.areEqual(this.LIZ, c1242140iJt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1242140iJt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1242140iJt.LIZJ);
    }

    public final int hashCode() {
        RouterTessa routerTessa = this.LIZ;
        int iHashCode = (routerTessa != null ? routerTessa.hashCode() : 0) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final RouterTessa LIZJ() {
        return this.LIZ;
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObjectLIZJ = this.LIZ.LIZJ();
        jSONObjectLIZJ.put("change_type", this.LIZJ);
        jSONObjectLIZJ.put("sample_checkin_url", this.LIZIZ);
        return jSONObjectLIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(" => ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(String str) {
        this.LIZIZ = str;
    }

    public C1242140iJt(RouterTessa routerTessa, String str, String str2) {
        this.LIZ = routerTessa;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
