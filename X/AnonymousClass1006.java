package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1006, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1006 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("sub_title")
    public final String LIZIZ;

    @SerializedName("cover")
    public final String LIZJ;

    @SerializedName("card_color")
    public final String LIZLLL;

    @SerializedName("live_time")
    public final Long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1006)) {
            return false;
        }
        AnonymousClass1006 anonymousClass1006 = (AnonymousClass1006) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1006.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1006.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1006.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1006.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1006.LJ);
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
        Long l = this.LJ;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceConfig(title=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", cover=");
        sb.append(this.LIZJ);
        sb.append(", cardColor=");
        sb.append(this.LIZLLL);
        sb.append(", liveTime=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public AnonymousClass1006() {
        this(null, null, null, null, null);
    }

    public AnonymousClass1006(String str, String str2, String str3, String str4, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = l;
    }
}
