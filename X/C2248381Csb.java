package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Csb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248381Csb {

    @SerializedName("app")
    public String LIZ;

    @SerializedName("appVersion")
    public String LIZIZ;

    @SerializedName("platform")
    public String LIZJ;

    @SerializedName("msgID")
    public String LIZLLL;

    @SerializedName("Business")
    public String LJ;

    @SerializedName("msgType")
    public String LJFF;

    @SerializedName("itemID")
    public String LJI;

    @SerializedName("bizMsgID")
    public String LJII;

    @SerializedName("action")
    public Integer LJIIIIZZ;

    @SerializedName("payload")
    public Map<String, String> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2248381Csb)) {
            return false;
        }
        C2248381Csb c2248381Csb = (C2248381Csb) obj;
        return Intrinsics.areEqual(this.LIZ, c2248381Csb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2248381Csb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2248381Csb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2248381Csb.LIZLLL) && Intrinsics.areEqual(this.LJ, c2248381Csb.LJ) && Intrinsics.areEqual(this.LJFF, c2248381Csb.LJFF) && Intrinsics.areEqual(this.LJI, c2248381Csb.LJI) && Intrinsics.areEqual(this.LJII, c2248381Csb.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2248381Csb.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2248381Csb.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, String> map = this.LJIIIZ;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneRecvMessage(app=");
        sb.append(this.LIZ);
        sb.append(", appVersion=");
        sb.append(this.LIZIZ);
        sb.append(", platform=");
        sb.append(this.LIZJ);
        sb.append(", msgID=");
        sb.append(this.LIZLLL);
        sb.append(", Business=");
        sb.append(this.LJ);
        sb.append(", msgType=");
        sb.append(this.LJFF);
        sb.append(", itemID=");
        sb.append(this.LJI);
        sb.append(", bizMsgID=");
        sb.append(this.LJII);
        sb.append(", action=");
        sb.append(this.LJIIIIZZ);
        sb.append(", payload=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2248381Csb() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public C2248381Csb(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = num;
        this.LJIIIZ = map;
    }
}
