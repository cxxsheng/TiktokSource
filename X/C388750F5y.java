package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388750F5y {
    public final C389280F7z LIZ;
    public final String LIZIZ;

    public C388750F5y() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C388750F5y)) {
            return false;
        }
        C388750F5y c388750F5y = (C388750F5y) obj;
        return Intrinsics.areEqual(this.LIZ, c388750F5y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c388750F5y.LIZIZ);
    }

    public final int hashCode() {
        C389280F7z c389280F7z = this.LIZ;
        return ((c389280F7z == null ? 0 : c389280F7z.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperationPageNavUIState(backIcon=");
        sb.append(this.LIZ);
        sb.append(", pageTitle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C388750F5y(int i) {
        this(null, "");
    }

    public C388750F5y(C389280F7z c389280F7z, String pageTitle) {
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        this.LIZ = c389280F7z;
        this.LIZIZ = pageTitle;
    }
}
