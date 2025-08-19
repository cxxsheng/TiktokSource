package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745920vQR implements State {
    public final boolean a;
    public final String b;

    public C1745920vQR() {
        this(3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1745920vQR)) {
            return false;
        }
        C1745920vQR c1745920vQR = (C1745920vQR) obj;
        return this.a == c1745920vQR.a && Intrinsics.areEqual(this.b, c1745920vQR.b);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        String str = this.b;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletDebugState(show=");
        sb.append(this.a);
        sb.append(", debugMessage=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1745920vQR(int i) {
        this(false, null);
    }

    public C1745920vQR(boolean z, String str) {
        this.a = z;
        this.b = str;
    }
}
