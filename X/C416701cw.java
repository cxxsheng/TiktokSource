package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C416701cw {

    @SerializedName("bubble")
    public final C1107540eon LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C416701cw) && Intrinsics.areEqual(this.LIZ, ((C416701cw) obj).LIZ);
    }

    public final int hashCode() {
        C1107540eon c1107540eon = this.LIZ;
        if (c1107540eon == null) {
            return 0;
        }
        return c1107540eon.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EdgeBubbleData(bubble=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1107540eon LIZ() {
        return this.LIZ;
    }

    public C416701cw() {
        this(new C1107540eon("drag", "", 3));
    }

    public C416701cw(C1107540eon c1107540eon) {
        this.LIZ = c1107540eon;
    }
}
