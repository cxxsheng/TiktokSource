package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319650CYe {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("tabs")
    public final Set<String> LIZIZ;

    @SerializedName("ignore_tabs")
    public final Set<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319650CYe)) {
            return false;
        }
        C319650CYe c319650CYe = (C319650CYe) obj;
        return this.LIZ == c319650CYe.LIZ && Intrinsics.areEqual(this.LIZIZ, c319650CYe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319650CYe.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Set<String> set = this.LIZIZ;
        int iHashCode = (i + (set == null ? 0 : set.hashCode())) * 31;
        Set<String> set2 = this.LIZJ;
        return iHashCode + (set2 != null ? set2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToastPositionOptConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", enableTabs=");
        sb.append(this.LIZIZ);
        sb.append(", ignoreTabs=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Set<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final Set<String> LIZJ() {
        return this.LIZJ;
    }

    public C319650CYe() {
        this(false, null, null);
    }

    public C319650CYe(boolean z, Set<String> set, Set<String> set2) {
        this.LIZ = z;
        this.LIZIZ = set;
        this.LIZJ = set2;
    }
}
