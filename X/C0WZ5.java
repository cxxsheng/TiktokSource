package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZ5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WZ5 {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("icon")
    public final String LIZJ;

    @SerializedName("pop_icon")
    public final String LIZLLL;

    @SerializedName("schema")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WZ5)) {
            return false;
        }
        C0WZ5 c0wz5 = (C0WZ5) obj;
        return Intrinsics.areEqual(this.LIZ, c0wz5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0wz5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0wz5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0wz5.LIZLLL) && Intrinsics.areEqual(this.LJ, c0wz5.LJ);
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
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MoreOptionItem(id=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", icon=");
        sb.append(this.LIZJ);
        sb.append(", popIcon=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C0WZ5() {
        this(null, null, null, null, null);
    }

    public C0WZ5(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
