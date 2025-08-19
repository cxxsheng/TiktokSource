package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D2L, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D2L {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final JSONObject LJIIIIZZ;

    public C0D2L() {
        this(null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D2L)) {
            return false;
        }
        C0D2L c0d2l = (C0D2L) obj;
        return Intrinsics.areEqual(this.LIZ, c0d2l.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d2l.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d2l.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0d2l.LIZLLL) && Intrinsics.areEqual(this.LJ, c0d2l.LJ) && Intrinsics.areEqual(this.LJFF, c0d2l.LJFF) && Intrinsics.areEqual(this.LJI, c0d2l.LJI) && Intrinsics.areEqual(this.LJII, c0d2l.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0d2l.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JSONObject jSONObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        JSONObject jSONObject3 = this.LJIIIIZZ;
        return iHashCode8 + (jSONObject3 != null ? jSONObject3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdEventParam(logExtra=");
        sb.append(this.LIZ);
        sb.append(", adExtraData=");
        sb.append(this.LIZIZ);
        sb.append(", entranceInfo=");
        sb.append(this.LIZJ);
        sb.append(", creativeId=");
        sb.append(this.LIZLLL);
        sb.append(", roomId=");
        sb.append(this.LJ);
        sb.append(", promotionId=");
        sb.append(this.LJFF);
        sb.append(", buyinTrack=");
        sb.append(this.LJI);
        sb.append(", cBizCombo=");
        sb.append(this.LJII);
        sb.append(", extra=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0D2L(String str, JSONObject jSONObject, JSONObject jSONObject2, String str2, String str3, int i) {
        str = (i & 1) != 0 ? null : str;
        jSONObject = (i & 2) != 0 ? null : jSONObject;
        jSONObject2 = (i & 4) != 0 ? null : jSONObject2;
        str2 = (i & 8) != 0 ? null : str2;
        str3 = (i & 16) != 0 ? null : str3;
        this.LIZ = str;
        this.LIZIZ = jSONObject;
        this.LIZJ = jSONObject2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }
}
