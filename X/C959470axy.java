package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0axy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959470axy {

    @SerializedName("jump_tab_param")
    public final C959460axx LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C959470axy) && Intrinsics.areEqual(this.LIZ, ((C959470axy) obj).LIZ);
    }

    public final int hashCode() {
        C959460axx c959460axx = this.LIZ;
        if (c959460axx == null) {
            return 0;
        }
        return c959460axx.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JumpTabRequest(jumpTabParam=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C959470axy() {
        this(null);
    }

    public C959470axy(C959460axx c959460axx) {
        this.LIZ = c959460axx;
    }
}
