package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391650mD2 {

    @SerializedName("default")
    public final boolean LIZ;

    @SerializedName("beautify")
    public final String LIZIZ;

    @SerializedName("is_none")
    public final boolean LIZJ;

    @SerializedName("is_style")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1391650mD2)) {
            return false;
        }
        C1391650mD2 c1391650mD2 = (C1391650mD2) obj;
        return this.LIZ == c1391650mD2.LIZ && Intrinsics.areEqual(this.LIZIZ, c1391650mD2.LIZIZ) && this.LIZJ == c1391650mD2.LIZJ && this.LIZLLL == c1391650mD2.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CXItemBeautyExtra(default=");
        sb.append(this.LIZ);
        sb.append(", beautify=");
        sb.append(this.LIZIZ);
        sb.append(", isNone=");
        sb.append(this.LIZJ);
        sb.append(", isStyle=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C1391650mD2() {
        this(false, null, false, false);
    }

    public C1391650mD2(boolean z, String str, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }
}
