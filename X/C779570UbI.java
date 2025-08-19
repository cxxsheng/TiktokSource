package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779570UbI {

    @SerializedName("enable_keep_screen_on")
    public final boolean LIZ;

    @SerializedName("support_scene")
    public final List<C779560UbH> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779570UbI)) {
            return false;
        }
        C779570UbI c779570UbI = (C779570UbI) obj;
        return this.LIZ == c779570UbI.LIZ && Intrinsics.areEqual(this.LIZIZ, c779570UbI.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        List<C779560UbH> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeepScreenOnConfig(enableKeepScreenOn=");
        sb.append(this.LIZ);
        sb.append(", supportScene=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<C779560UbH> LIZIZ() {
        return this.LIZIZ;
    }

    public C779570UbI() {
        this(false, null);
    }

    public C779570UbI(boolean z, List<C779560UbH> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
