package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0MuI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC587510MuI implements InterfaceC586290MsK {
    public final String LIZ;

    @Override // X.InterfaceC586290MsK
    public final String scene() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ACTION]");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC587510MuI(String str) {
        this.LIZ = str;
    }
}
