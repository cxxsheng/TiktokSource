package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0NAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC593670NAc implements InterfaceC586290MsK {
    public final String LIZ;

    @Override // X.InterfaceC586290MsK
    public final String scene() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[preload]");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC593670NAc(String str) {
        this.LIZ = str;
    }
}
