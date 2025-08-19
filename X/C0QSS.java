package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QSS, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QSS implements InterfaceC19675511ri {
    public final String LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QSS)) {
            return false;
        }
        C0QSS c0qss = (C0QSS) obj;
        return Intrinsics.areEqual(this.LIZ, c0qss.LIZ) && this.LIZIZ == c0qss.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionMonitorIntent(className=");
        sb.append(this.LIZ);
        sb.append(", actionType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0QSS(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
