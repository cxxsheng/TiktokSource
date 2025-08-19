package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802760VUh {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZIZ;

    @SerializedName("abandon_button")
    public String LIZJ;

    @SerializedName("confirm_button")
    public String LIZLLL;

    @SerializedName("confirm_url")
    public String LJ;

    @SerializedName("message_model")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C802760VUh)) {
            return false;
        }
        C802760VUh c802760VUh = (C802760VUh) obj;
        return Intrinsics.areEqual(this.LIZ, c802760VUh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c802760VUh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c802760VUh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c802760VUh.LIZLLL) && Intrinsics.areEqual(this.LJ, c802760VUh.LJ) && Intrinsics.areEqual(this.LJFF, c802760VUh.LJFF);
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
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockResponseDataNotice(title=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", abandonButton=");
        sb.append(this.LIZJ);
        sb.append(", confirmButton=");
        sb.append(this.LIZLLL);
        sb.append(", confirmUrl=");
        sb.append(this.LJ);
        sb.append(", messagModel=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C802760VUh() {
        this("", "", "", "", "", "");
    }

    public C802760VUh(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
