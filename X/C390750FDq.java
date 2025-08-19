package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.contactpicker.ActionButtonState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FDq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390750FDq {
    public final ActionButtonState LIZ;
    public final C390740FDp LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C390750FDq)) {
            return false;
        }
        C390750FDq c390750FDq = (C390750FDq) obj;
        return this.LIZ == c390750FDq.LIZ && Intrinsics.areEqual(this.LIZIZ, c390750FDq.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C390740FDp c390740FDp = this.LIZIZ;
        return iHashCode + (c390740FDp == null ? 0 : c390740FDp.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonState(state=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C390750FDq(ActionButtonState state, C390740FDp c390740FDp) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = c390740FDp;
    }
}
