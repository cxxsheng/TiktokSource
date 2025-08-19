package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C358201Kn {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("rom_list")
    public final List<C319680CYh> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C358201Kn)) {
            return false;
        }
        C358201Kn c358201Kn = (C358201Kn) obj;
        return this.LIZ == c358201Kn.LIZ && Intrinsics.areEqual(this.LIZIZ, c358201Kn.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C319680CYh> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MPVisitRule(enable=");
        sb.append(this.LIZ);
        sb.append(", romRuleList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<C319680CYh> LIZIZ() {
        return this.LIZIZ;
    }

    public C358201Kn(boolean z, List<C319680CYh> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
