package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C362201Mb {

    @SerializedName("xigua_bubble_1")
    public final String LIZ;

    @SerializedName("xigua_toast_1")
    public final String LIZIZ;

    @SerializedName("xigua_toast_2")
    public final String LIZJ;

    @SerializedName("xigua_toast_3")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C362201Mb)) {
            return false;
        }
        C362201Mb c362201Mb = (C362201Mb) obj;
        return Intrinsics.areEqual(this.LIZ, c362201Mb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c362201Mb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c362201Mb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c362201Mb.LIZLLL);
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
        sb.append("XiguaSynchroIncomText(popRemindText=");
        sb.append(this.LIZ);
        sb.append(", popWindow=");
        sb.append(this.LIZIZ);
        sb.append(", incomePopWindow=");
        sb.append(this.LIZJ);
        sb.append(", toBindPopWindow=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public C362201Mb() {
        this("", "", "", "");
    }

    public C362201Mb(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
