package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19243810Af {

    @SerializedName("action_str")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19243810Af) && Intrinsics.areEqual(this.LIZ, ((C19243810Af) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Action(actionStr=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C19243810Af() {
        this(null);
    }

    public C19243810Af(String str) {
        this.LIZ = str;
    }
}
