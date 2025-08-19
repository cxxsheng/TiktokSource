package X;

import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042900d8X extends AbstractC1042870d8U {
    public ViewGroup LIZIZ;
    public int LIZJ;

    public C1042900d8X() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1042900d8X)) {
            return false;
        }
        C1042900d8X c1042900d8X = (C1042900d8X) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1042900d8X.LIZIZ) && this.LIZJ == c1042900d8X.LIZJ;
    }

    public final int hashCode() {
        ViewGroup viewGroup = this.LIZIZ;
        return ((viewGroup == null ? 0 : viewGroup.hashCode()) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnCreateViewHolderEvent(parent=");
        sb.append(this.LIZIZ);
        sb.append(", viewType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1042900d8X(int i) {
        this.LIZIZ = null;
        this.LIZJ = 0;
    }
}
