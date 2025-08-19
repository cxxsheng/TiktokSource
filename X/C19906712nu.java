package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19906712nu {

    @SerializedName("address_intro")
    public final C207518162f LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19906712nu) && Intrinsics.areEqual(this.LIZ, ((C19906712nu) obj).LIZ);
    }

    public final int hashCode() {
        C207518162f c207518162f = this.LIZ;
        if (c207518162f == null) {
            return 0;
        }
        return c207518162f.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RichInfo(addressIntro=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19906712nu() {
        this(null);
    }

    public C19906712nu(C207518162f c207518162f) {
        this.LIZ = c207518162f;
    }
}
