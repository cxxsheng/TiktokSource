package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Mvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC588550Mvy implements InterfaceC586290MsK {
    public final String LIZ;

    @Override // X.InterfaceC586290MsK
    public final String scene() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DATA]");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC588550Mvy(String str) {
        this.LIZ = str;
    }
}
