package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PUA, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PUA extends AbstractC650230PVq {

    @SerializedName("midiUsers")
    public Object LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0PUA) && Intrinsics.areEqual(this.LIZ, ((C0PUA) obj).LIZ);
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RtChorusMidiScoreSeiModel(midiUsers=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object LIZIZ() {
        return this.LIZ;
    }

    public C0PUA() {
        this(null);
    }

    public C0PUA(Object obj) {
        this.LIZ = obj;
    }
}
