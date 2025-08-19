package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aVP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941760aVP {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("cover_url")
    public final String LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("sub_title")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C941760aVP)) {
            return false;
        }
        C941760aVP c941760aVP = (C941760aVP) obj;
        return Intrinsics.areEqual(this.LIZ, c941760aVP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c941760aVP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c941760aVP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c941760aVP.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseInfo(title=");
        sb.append(this.LIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C941760aVP() {
        this(null, null, null, null);
    }

    public C941760aVP(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
