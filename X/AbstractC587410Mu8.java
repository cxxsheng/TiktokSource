package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Mu8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC587410Mu8 implements InterfaceC586290MsK {
    public final String LIZ;

    @Override // X.InterfaceC586290MsK
    public final String scene() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CROSS]");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC587410Mu8(String str) {
        this.LIZ = str;
    }
}
