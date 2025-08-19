package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12mn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19899812mn {

    @SerializedName("try_asking")
    public final C212559180c LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19899812mn) && Intrinsics.areEqual(this.LIZ, ((C19899812mn) obj).LIZ);
    }

    public final int hashCode() {
        C212559180c c212559180c = this.LIZ;
        if (c212559180c == null) {
            return 0;
        }
        return c212559180c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PatchTryAsking(tryAsking=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C212559180c LIZ() {
        return this.LIZ;
    }

    public C19899812mn() {
        this(null);
    }

    public C19899812mn(C212559180c c212559180c) {
        this.LIZ = c212559180c;
    }
}
