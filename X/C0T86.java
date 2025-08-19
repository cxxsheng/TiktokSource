package X;

import com.bytedance.android.live.revenuelink.connect.params.TimeOutType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T86, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T86 {
    public final String LIZ;
    public final TimeOutType LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0T86)) {
            return false;
        }
        C0T86 c0t86 = (C0T86) obj;
        return Intrinsics.areEqual(this.LIZ, c0t86.LIZ) && this.LIZIZ == c0t86.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeOutParams(toUserId=");
        sb.append(this.LIZ);
        sb.append(", timeOutType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0T86(String str, TimeOutType timeOutType) {
        Intrinsics.checkNotNullParameter(timeOutType, "timeOutType");
        this.LIZ = str;
        this.LIZIZ = timeOutType;
    }
}
