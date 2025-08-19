package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0N3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC591950N3m implements InterfaceC586290MsK {
    public final String LIZ;

    @Override // X.InterfaceC586290MsK
    public final String scene() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CARD]");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC591950N3m(String str) {
        this.LIZ = str;
    }
}
