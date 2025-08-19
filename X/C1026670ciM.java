package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026670ciM {

    @SerializedName("jump_tab_info")
    public final C1026650ciK LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1026670ciM) && Intrinsics.areEqual(this.LIZ, ((C1026670ciM) obj).LIZ);
    }

    public final int hashCode() {
        C1026650ciK c1026650ciK = this.LIZ;
        if (c1026650ciK == null) {
            return 0;
        }
        return c1026650ciK.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryJumpTabResponse(jumpTabInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1026650ciK LIZ() {
        return this.LIZ;
    }

    public C1026670ciM() {
        this(null);
    }

    public C1026670ciM(C1026650ciK c1026650ciK) {
        this.LIZ = c1026650ciK;
    }
}
