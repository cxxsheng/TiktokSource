package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21581919Rm {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("use_icon")
    public boolean LIZIZ;

    @SerializedName("icon_style")
    public int LIZJ;

    @SerializedName("no_fold_text")
    public String LIZLLL;

    @SerializedName("fold_text")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21581919Rm)) {
            return false;
        }
        C21581919Rm c21581919Rm = (C21581919Rm) obj;
        return this.LIZ == c21581919Rm.LIZ && this.LIZIZ == c21581919Rm.LIZIZ && this.LIZJ == c21581919Rm.LIZJ && Intrinsics.areEqual(this.LIZLLL, c21581919Rm.LIZLLL) && Intrinsics.areEqual(this.LJ, c21581919Rm.LJ);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", useIcon=");
        sb.append(this.LIZIZ);
        sb.append(", iconStyle=");
        sb.append(this.LIZJ);
        sb.append(", noFoldText=");
        sb.append(this.LIZLLL);
        sb.append(", foldText=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public C21581919Rm() {
        this(false, false, 0, "展开", "展开");
    }

    public C21581919Rm(boolean z, boolean z2, int i, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
