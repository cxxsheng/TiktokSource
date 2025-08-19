package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.035m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8287035m {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("allowBundleList")
    public final List<C784200Uil> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8287035m)) {
            return false;
        }
        C8287035m c8287035m = (C8287035m) obj;
        return this.LIZ == c8287035m.LIZ && Intrinsics.areEqual(this.LIZIZ, c8287035m.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C784200Uil> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateBundlePassConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", allowBundleList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C784200Uil> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C8287035m() {
        this(false, null);
    }

    public C8287035m(boolean z, List<C784200Uil> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
