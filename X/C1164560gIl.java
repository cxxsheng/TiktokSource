package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164560gIl {

    @SerializedName("inline_enable")
    public final boolean LIZ;

    @SerializedName("keyboard_pkg_name")
    public final String LIZIZ;

    @SerializedName("keyboard_oem_name")
    public final String LIZJ;

    @SerializedName("exclude_english_filter_name")
    public final String LIZLLL;

    @SerializedName("exclude_handwrite_filter_name")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1164560gIl)) {
            return false;
        }
        C1164560gIl c1164560gIl = (C1164560gIl) obj;
        return this.LIZ == c1164560gIl.LIZ && Intrinsics.areEqual(this.LIZIZ, c1164560gIl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1164560gIl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1164560gIl.LIZLLL) && Intrinsics.areEqual(this.LJ, c1164560gIl.LJ);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InlineConfig(inlineEnable=");
        sb.append(this.LIZ);
        sb.append(", keyboardPkgName=");
        sb.append(this.LIZIZ);
        sb.append(", keyboardOemName=");
        sb.append(this.LIZJ);
        sb.append(", excludeEnglishFilterName=");
        sb.append(this.LIZLLL);
        sb.append(", excludeHandwriteFilterName=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1164560gIl() {
        this(true, "", "", "sohu", "");
    }

    public C1164560gIl(boolean z, String keyboardPkgName, String keyboardOemName, String excludeEnglishFilterName, String str) {
        Intrinsics.checkNotNullParameter(keyboardPkgName, "keyboardPkgName");
        Intrinsics.checkNotNullParameter(keyboardOemName, "keyboardOemName");
        Intrinsics.checkNotNullParameter(excludeEnglishFilterName, "excludeEnglishFilterName");
        this.LIZ = z;
        this.LIZIZ = keyboardPkgName;
        this.LIZJ = keyboardOemName;
        this.LIZLLL = excludeEnglishFilterName;
        this.LJ = str;
    }
}
