package X;

import androidx.fragment.app.DialogFragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LCN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LCN {
    public final boolean LIZ;
    public final DialogFragment LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LCN)) {
            return false;
        }
        C0LCN c0lcn = (C0LCN) obj;
        return this.LIZ == c0lcn.LIZ && Intrinsics.areEqual(this.LIZIZ, c0lcn.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        DialogFragment dialogFragment = this.LIZIZ;
        return i + (dialogFragment == null ? 0 : dialogFragment.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowResult(canGoNext=");
        sb.append(this.LIZ);
        sb.append(", dialog=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LCN(DialogFragment dialogFragment, boolean z) {
        this.LIZ = z;
        this.LIZIZ = dialogFragment;
    }
}
