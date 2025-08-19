package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZ1, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZ1 {

    @SerializedName("images")
    public final List<String> LIZ;

    @SerializedName("description_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZ1)) {
            return false;
        }
        C0CZ1 c0cz1 = (C0CZ1) obj;
        return Intrinsics.areEqual(this.LIZ, c0cz1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cz1.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImagePreviewActionData(images=");
        sb.append(this.LIZ);
        sb.append(", descriptionList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C0CZ1() {
        this(null, null);
    }

    public C0CZ1(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
