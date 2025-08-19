package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08EO, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08EO {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("page_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08EO)) {
            return false;
        }
        C08EO c08eo = (C08EO) obj;
        return this.LIZ == c08eo.LIZ && Intrinsics.areEqual(this.LIZIZ, c08eo.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveWindWaneABConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", pageList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C08EO() {
        this(false, CollectionsKt__CollectionsJVMKt.listOf(""));
    }

    public C08EO(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
