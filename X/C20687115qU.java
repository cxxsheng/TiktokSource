package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.model.WebShareMode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15qU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20687115qU {

    @SerializedName("image")
    public final String LIZ;

    @SerializedName("innerUrl")
    public final String LIZIZ;

    @SerializedName("shareEntriesForbidList")
    public final List<String> LIZJ;

    @SerializedName("shareitems")
    public final List<String> LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;

    @SerializedName("url")
    public final String LJFF;

    @SerializedName("platform")
    public final String LJI;

    @SerializedName("desc")
    public final String LJII;

    @SerializedName("shareChannels")
    public final List<WebShareMode> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20687115qU)) {
            return false;
        }
        C20687115qU c20687115qU = (C20687115qU) obj;
        return Intrinsics.areEqual(this.LIZ, c20687115qU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20687115qU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20687115qU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20687115qU.LIZLLL) && Intrinsics.areEqual(this.LJ, c20687115qU.LJ) && Intrinsics.areEqual(this.LJFF, c20687115qU.LJFF) && Intrinsics.areEqual(this.LJI, c20687115qU.LJI) && Intrinsics.areEqual(this.LJII, c20687115qU.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20687115qU.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<WebShareMode> list3 = this.LJIIIIZZ;
        return iHashCode8 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareInfo(image=");
        sb.append(this.LIZ);
        sb.append(", innerUrl=");
        sb.append(this.LIZIZ);
        sb.append(", forbitList=");
        sb.append(this.LIZJ);
        sb.append(", shareItems=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", url=");
        sb.append(this.LJFF);
        sb.append(", platform=");
        sb.append(this.LJI);
        sb.append(", desc=");
        sb.append(this.LJII);
        sb.append(", shareChannels=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final List<WebShareMode> LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public C20687115qU() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C20687115qU(String str, String str2, List<String> list, List<String> list2, String str3, String str4, String str5, String str6, List<WebShareMode> list3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = list3;
    }
}
