package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645100PBx {
    public final String LIZ;
    public final double LIZIZ;
    public final double LIZJ;
    public final double LIZLLL;
    public final double LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final IRegion.Status LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C645100PBx)) {
            return false;
        }
        C645100PBx c645100PBx = (C645100PBx) obj;
        return Intrinsics.areEqual(this.LIZ, c645100PBx.LIZ) && Double.compare(this.LIZIZ, c645100PBx.LIZIZ) == 0 && Double.compare(this.LIZJ, c645100PBx.LIZJ) == 0 && Double.compare(this.LIZLLL, c645100PBx.LIZLLL) == 0 && Double.compare(this.LJ, c645100PBx.LJ) == 0 && this.LJFF == c645100PBx.LJFF && this.LJI == c645100PBx.LJI && this.LJII == c645100PBx.LJII;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZIZ);
        int i = (iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.LIZJ);
        int i2 = (i + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.LIZLLL);
        int i3 = (i2 + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.LJ);
        return ((((((i3 + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)))) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicRegion(linkerID=");
        sb.append(this.LIZ);
        sb.append(", x=");
        sb.append(this.LIZIZ);
        sb.append(", y=");
        sb.append(this.LIZJ);
        sb.append(", w=");
        sb.append(this.LIZLLL);
        sb.append(", h=");
        sb.append(this.LJ);
        sb.append(", isLocal=");
        sb.append(this.LJFF);
        sb.append(", muteAudio=");
        sb.append(this.LJI);
        sb.append(", status=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.LIZ;
        if (str == null) {
            str = "";
        }
        jSONObject.put("uid_str", str);
        jSONObject.put("loading", this.LJFF ? 1 : 0);
        jSONObject.put("x", this.LIZIZ);
        jSONObject.put("y", this.LIZJ);
        jSONObject.put("w", this.LIZLLL);
        jSONObject.put("h", this.LJ);
        jSONObject.put("mute_audio", this.LJI ? 1 : 0);
        jSONObject.put("stat", this.LJII.toSeiFormat());
        return jSONObject;
    }

    public C645100PBx(String str, double d, double d2, double d3, double d4, boolean z, boolean z2, IRegion.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = str;
        this.LIZIZ = d;
        this.LIZJ = d2;
        this.LIZLLL = d3;
        this.LJ = d4;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = status;
    }
}
