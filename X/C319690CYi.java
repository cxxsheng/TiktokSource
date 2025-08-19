package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319690CYi {

    @SerializedName("enable_all_tab")
    public final boolean LIZ;

    @SerializedName("enable_tabs")
    public final Set<String> LIZIZ;

    @SerializedName("pre_verify_pizza")
    public final boolean LIZJ;

    @SerializedName("pre_verify_environment")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319690CYi)) {
            return false;
        }
        C319690CYi c319690CYi = (C319690CYi) obj;
        return this.LIZ == c319690CYi.LIZ && Intrinsics.areEqual(this.LIZIZ, c319690CYi.LIZIZ) && this.LIZJ == c319690CYi.LIZJ && this.LIZLLL == c319690CYi.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Set<String> set = this.LIZIZ;
        return ((((i + (set == null ? 0 : set.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleShowOptConfig(enableAllTab=");
        sb.append(this.LIZ);
        sb.append(", enableTabs=");
        sb.append(this.LIZIZ);
        sb.append(", enablePreVerifyPizza=");
        sb.append(this.LIZJ);
        sb.append(", enablePreVerifyEnvironment=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final Set<String> LIZLLL() {
        return this.LIZIZ;
    }

    public C319690CYi() {
        this(false, null, false, false);
    }

    public C319690CYi(boolean z, Set<String> set, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = set;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }
}
