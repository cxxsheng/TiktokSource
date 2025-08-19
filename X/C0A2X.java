package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0A2X, reason: invalid class name */
/* loaded from: classes51.dex */
public abstract class C0A2X implements InterfaceC263170ACy {
    public final String LIZ;
    public final boolean LIZIZ;

    public boolean equals(Object obj) {
        return this == obj;
    }

    public int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Primitive(");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0A2X(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
