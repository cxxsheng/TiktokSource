package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19906812nv {

    @SerializedName("address_intro")
    public final C207517162e LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19906812nv) && Intrinsics.areEqual(this.LIZ, ((C19906812nv) obj).LIZ);
    }

    public final int hashCode() {
        C207517162e c207517162e = this.LIZ;
        if (c207517162e == null) {
            return 0;
        }
        return c207517162e.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RichInfo(addressIntro=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19906812nv() {
        this(null);
    }

    public C19906812nv(C207517162e c207517162e) {
        this.LIZ = c207517162e;
    }
}
