package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0NF4, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NF4 implements InterfaceC586290MsK {
    public final String LIZ;

    @Override // X.InterfaceC586290MsK
    public final String scene() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[LIFECYCLE]");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C0NF4(String str) {
        this.LIZ = str;
    }
}
