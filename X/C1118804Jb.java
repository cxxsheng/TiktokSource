package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Jb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1118804Jb extends C1128804Mx {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1118804Jb) && Intrinsics.areEqual(this.LIZ, ((C1118804Jb) obj).LIZ);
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
        sb.append("OnDrawerClosedData(closeType=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1118804Jb() {
        this("");
    }

    public C1118804Jb(String str) {
        this.LIZ = str;
    }
}
