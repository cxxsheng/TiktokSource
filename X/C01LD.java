package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LD {

    @SerializedName("day_dialog")
    public final C01LC LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01LD) && Intrinsics.areEqual(this.LIZ, ((C01LD) obj).LIZ);
    }

    public final int hashCode() {
        C01LC c01lc = this.LIZ;
        if (c01lc == null) {
            return 0;
        }
        return c01lc.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RealFastTimeManagerAntiAddictStrategy(dayDialogStrategy=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01LD() {
        this(null);
    }

    public C01LD(C01LC c01lc) {
        this.LIZ = c01lc;
    }
}
