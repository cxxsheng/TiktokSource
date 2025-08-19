package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01P6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01P6 {
    public static final /* synthetic */ int LIZIZ = 0;

    @SerializedName("sorts_select_status")
    public final C01P5 LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01P6) && Intrinsics.areEqual(this.LIZ, ((C01P6) obj).LIZ);
    }

    public final int hashCode() {
        C01P5 c01p5 = this.LIZ;
        if (c01p5 == null) {
            return 0;
        }
        return c01p5.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SortParams(sortSelectStatus=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01P6() {
        this(null);
    }

    public C01P6(C01P5 c01p5) {
        this.LIZ = c01p5;
    }
}
