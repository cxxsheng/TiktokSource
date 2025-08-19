package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375930Eho {
    public final int LIZ;
    public final InterfaceC375920Ehn LIZIZ;

    public C375930Eho() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C375930Eho)) {
            return false;
        }
        C375930Eho c375930Eho = (C375930Eho) obj;
        return this.LIZ == c375930Eho.LIZ && Intrinsics.areEqual(this.LIZIZ, c375930Eho.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        InterfaceC375920Ehn interfaceC375920Ehn = this.LIZIZ;
        return i + (interfaceC375920Ehn == null ? 0 : interfaceC375920Ehn.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterConfig(noValue=");
        sb.append(this.LIZ);
        sb.append(", filterCallback=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C375930Eho(C0FEO c0feo, int i) {
        c0feo = (i & 2) != 0 ? null : c0feo;
        this.LIZ = 0;
        this.LIZIZ = c0feo;
    }
}
