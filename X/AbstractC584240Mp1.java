package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Mp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC584240Mp1 implements InterfaceC586290MsK {
    public final String LIZ;

    @Override // X.InterfaceC586290MsK
    public final String scene() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PITAYA_PREFETCH]");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC584240Mp1(String str) {
        this.LIZ = str;
    }
}
