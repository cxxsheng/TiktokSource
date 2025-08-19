package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771340U7l {
    public C771410U7s LIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C771340U7l) && Intrinsics.areEqual(this.LIZ, ((C771340U7l) obj).LIZ);
    }

    public final int hashCode() {
        C771410U7s c771410U7s = this.LIZ;
        if (c771410U7s == null) {
            return 0;
        }
        return c771410U7s.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateApplyConfig(applyConfig=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
