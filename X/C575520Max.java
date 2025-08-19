package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Max, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575520Max {

    @SerializedName("share_id")
    public String LIZ;

    @SerializedName("invite_url")
    public String LIZIZ;

    @SerializedName("invite_title")
    public String LIZJ;

    @SerializedName("invite_hint")
    public String LIZLLL;

    @SerializedName("ui_config")
    public C575530May LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C575520Max)) {
            return false;
        }
        C575520Max c575520Max = (C575520Max) obj;
        return Intrinsics.areEqual(this.LIZ, c575520Max.LIZ) && Intrinsics.areEqual(this.LIZIZ, c575520Max.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c575520Max.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c575520Max.LIZLLL) && Intrinsics.areEqual(this.LJ, c575520Max.LJ);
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
        C575530May c575530May = this.LJ;
        return iHashCode4 + (c575530May != null ? c575530May.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCardStatus(shareId=");
        sb.append(this.LIZ);
        sb.append(", inviteUrl=");
        sb.append(this.LIZIZ);
        sb.append(", inviteTitle=");
        sb.append(this.LIZJ);
        sb.append(", inviteHint=");
        sb.append(this.LIZLLL);
        sb.append(", uiConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final C575530May LJ() {
        return this.LJ;
    }

    public C575520Max() {
        this(null, null, null, null, null);
    }

    public C575520Max(String str, String str2, String str3, String str4, C575530May c575530May) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = c575530May;
    }
}
