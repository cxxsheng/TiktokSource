package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1025, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1025 {

    @SerializedName("show_count")
    public final int LIZ;

    @SerializedName("exit_days")
    public final int LIZIZ;

    @SerializedName("sync_interval_days")
    public final int LIZJ;

    @SerializedName("cell_title")
    public final String LIZLLL;

    @SerializedName("cell_desc")
    public final String LJ;

    @SerializedName("cell_button_text")
    public final String LJFF;

    @SerializedName("sync_success_text")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1025)) {
            return false;
        }
        AnonymousClass1025 anonymousClass1025 = (AnonymousClass1025) obj;
        return this.LIZ == anonymousClass1025.LIZ && this.LIZIZ == anonymousClass1025.LIZIZ && this.LIZJ == anonymousClass1025.LIZJ && Intrinsics.areEqual(this.LIZLLL, anonymousClass1025.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1025.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass1025.LJFF) && Intrinsics.areEqual(this.LJI, anonymousClass1025.LJI);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansNoticeSyncContactNameConfig(showCount=");
        sb.append(this.LIZ);
        sb.append(", exitDays=");
        sb.append(this.LIZIZ);
        sb.append(", syncIntervalDays=");
        sb.append(this.LIZJ);
        sb.append(", cellTitle=");
        sb.append(this.LIZLLL);
        sb.append(", cellDesc=");
        sb.append(this.LJ);
        sb.append(", cellButtonText=");
        sb.append(this.LJFF);
        sb.append(", syncSuccessText=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJI;
    }

    public AnonymousClass1025() {
        this(3, 7, 3, "同步通讯录朋友名字", "查找朋友更方便", "一键同步", "已同步通讯录好友");
    }

    public AnonymousClass1025(int i, int i2, int i3, String str, String str2, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
    }
}
