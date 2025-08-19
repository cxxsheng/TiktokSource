package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0esa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109890esa {

    @SerializedName("micro")
    public List<C968480bCV> LIZ;

    @SerializedName("shortcut")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1109890esa)) {
            return false;
        }
        C1109890esa c1109890esa = (C1109890esa) obj;
        return Intrinsics.areEqual(this.LIZ, c1109890esa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1109890esa.LIZIZ);
    }

    public final int hashCode() {
        List<C968480bCV> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopAppList(microList=");
        sb.append(this.LIZ);
        sb.append(", shortcutList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C968480bCV> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C1109890esa() {
        this(null, null);
    }

    public C1109890esa(List<C968480bCV> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
