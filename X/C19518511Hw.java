package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19518511Hw {
    public String LIZ;

    public C19518511Hw() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19518511Hw) && Intrinsics.areEqual(this.LIZ, ((C19518511Hw) obj).LIZ);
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
        sb.append("GuideUseLunaDialogLaunchLogInfo(fromAction=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19518511Hw(int i) {
        this.LIZ = "btn";
    }
}
