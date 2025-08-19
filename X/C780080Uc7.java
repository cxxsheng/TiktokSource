package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uc7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780080Uc7 {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C780080Uc7) && Intrinsics.areEqual(this.LIZ, ((C780080Uc7) obj).LIZ);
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
        sb.append("PbAdapterConfig(pbRequestSwitches=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780080Uc7(String str) {
        this.LIZ = str;
    }
}
