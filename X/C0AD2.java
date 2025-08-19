package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AD2, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AD2 {

    @SerializedName("data")
    public final List<C964830b6c> LIZ;

    @SerializedName("need_update")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AD2)) {
            return false;
        }
        C0AD2 c0ad2 = (C0AD2) obj;
        return Intrinsics.areEqual(this.LIZ, c0ad2.LIZ) && this.LIZIZ == c0ad2.LIZIZ;
    }

    public final int hashCode() {
        List<C964830b6c> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachComponentVerifyParams(data=");
        sb.append(this.LIZ);
        sb.append(", needUpdate=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C964830b6c> LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C0AD2() {
        this(null, false);
    }

    public C0AD2(List<C964830b6c> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
