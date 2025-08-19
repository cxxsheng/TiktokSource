package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415290GAa {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("component_id")
    public final String LIZIZ;

    @SerializedName("version")
    public final String LIZJ;

    @SerializedName("index_url")
    public final String LIZLLL;

    @SerializedName("lynx_index_url")
    public final String LJ;

    @SerializedName("setting_url")
    public final String LJFF;

    @SerializedName("framework_type")
    public final int LJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C415290GAa)) {
            return false;
        }
        C415290GAa c415290GAa = (C415290GAa) obj;
        return Intrinsics.areEqual(this.LIZ, c415290GAa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c415290GAa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c415290GAa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c415290GAa.LIZLLL) && Intrinsics.areEqual(this.LJ, c415290GAa.LJ) && Intrinsics.areEqual(this.LJFF, c415290GAa.LJFF) && this.LJI == c415290GAa.LJI && Intrinsics.areEqual(this.LJII, c415290GAa.LJII);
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
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJI) * 31;
        String str7 = this.LJII;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentVersion(id=");
        sb.append(this.LIZ);
        sb.append(", componentId=");
        sb.append(this.LIZIZ);
        sb.append(", version=");
        sb.append(this.LIZJ);
        sb.append(", indexUrl=");
        sb.append(this.LIZLLL);
        sb.append(", lynxIndexUrl=");
        sb.append(this.LJ);
        sb.append(", settingUrl=");
        sb.append(this.LJFF);
        sb.append(", frameworkType=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C415290GAa() {
        this(null, null, null, null, null, null, -1, null);
    }

    public C415290GAa(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = i;
        this.LJII = str7;
    }
}
