package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0MxI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC589370MxI implements InterfaceC586290MsK {
    public final String LIZ;

    @Override // X.InterfaceC586290MsK
    public final String scene() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FRAME]");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC589370MxI(String str) {
        this.LIZ = str;
    }
}
