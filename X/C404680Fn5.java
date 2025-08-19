package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fn5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404680Fn5 {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C404690Fn6 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404680Fn5)) {
            return false;
        }
        C404680Fn5 c404680Fn5 = (C404680Fn5) obj;
        return this.LIZ == c404680Fn5.LIZ && Intrinsics.areEqual(this.LIZIZ, c404680Fn5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404680Fn5.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        C404690Fn6 c404690Fn6 = this.LIZJ;
        return iHashCode + (c404690Fn6 == null ? 0 : c404690Fn6.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsBridgeResultParamsModel(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C404680Fn5() {
        this(0, "", null);
    }

    public C404680Fn5(int i, String msg, C404690Fn6 c404690Fn6) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = i;
        this.LIZIZ = msg;
        this.LIZJ = c404690Fn6;
    }
}
