package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370430EXm {
    public final boolean LIZ;
    public final Boolean LIZIZ;

    public C370430EXm() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C370430EXm)) {
            return false;
        }
        C370430EXm c370430EXm = (C370430EXm) obj;
        return this.LIZ == c370430EXm.LIZ && Intrinsics.areEqual(this.LIZIZ, c370430EXm.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Boolean bool = this.LIZIZ;
        return i + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerFeedbackUiState(isSendingFeedback=");
        sb.append(this.LIZ);
        sb.append(", isSendFeedbackSuccess=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C370430EXm(int i) {
        this(false, null);
    }

    public C370430EXm(boolean z, Boolean bool) {
        this.LIZ = z;
        this.LIZIZ = bool;
    }
}
