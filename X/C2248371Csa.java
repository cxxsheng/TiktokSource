package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Csa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248371Csa {

    @SerializedName("app")
    public String LIZ;

    @SerializedName("appVersion")
    public String LIZIZ;

    @SerializedName("platform")
    public String LIZJ;

    @SerializedName("business")
    public String LIZLLL;

    @SerializedName("msgType")
    public String LJ;

    @SerializedName("sceneType")
    public String LJFF;

    @SerializedName("itemID")
    public String LJI;

    @SerializedName("action")
    public Integer LJII;

    @SerializedName("payload")
    public HashMap<String, String> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2248371Csa)) {
            return false;
        }
        C2248371Csa c2248371Csa = (C2248371Csa) obj;
        return Intrinsics.areEqual(this.LIZ, c2248371Csa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2248371Csa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2248371Csa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2248371Csa.LIZLLL) && Intrinsics.areEqual(this.LJ, c2248371Csa.LJ) && Intrinsics.areEqual(this.LJFF, c2248371Csa.LJFF) && Intrinsics.areEqual(this.LJI, c2248371Csa.LJI) && Intrinsics.areEqual(this.LJII, c2248371Csa.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2248371Csa.LJIIIIZZ);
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
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        HashMap<String, String> map = this.LJIIIIZZ;
        return iHashCode8 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneInOutMessage(app=");
        sb.append(this.LIZ);
        sb.append(", appVersion=");
        sb.append(this.LIZIZ);
        sb.append(", platform=");
        sb.append(this.LIZJ);
        sb.append(", business=");
        sb.append(this.LIZLLL);
        sb.append(", msgType=");
        sb.append(this.LJ);
        sb.append(", sceneType=");
        sb.append(this.LJFF);
        sb.append(", itemID=");
        sb.append(this.LJI);
        sb.append(", action=");
        sb.append(this.LJII);
        sb.append(", payload=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2248371Csa() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C2248371Csa(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, HashMap<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = num;
        this.LJIIIIZZ = map;
    }
}
