package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CV2, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CV2 {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CV2) && Intrinsics.areEqual(this.LIZ, ((C0CV2) obj).LIZ);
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
        sb.append("SelectorViewConfig(finishBtnText=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CV2() {
        this(null);
    }

    public C0CV2(String str) {
        this.LIZ = str;
    }
}
