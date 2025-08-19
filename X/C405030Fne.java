package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405030Fne {

    @SerializedName("expand_show_time")
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C405030Fne) && Intrinsics.areEqual(this.LIZ, ((C405030Fne) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowTimeConfig(expandShowTime=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C405030Fne() {
        this(null);
    }

    public C405030Fne(Long l) {
        this.LIZ = l;
    }
}
