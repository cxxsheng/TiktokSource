package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0NFP, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NFP implements InterfaceC586290MsK {
    public final String LIZ;

    @Override // X.InterfaceC586290MsK
    public final String scene() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[INIT]");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C0NFP(String str) {
        this.LIZ = str;
    }
}
