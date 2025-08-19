package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0viP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1757060viP implements InterfaceC1757080viR {
    public final int LIZ;

    @Override // X.InterfaceC1757080viR
    public final String errorMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expected at least ");
        sb.append(this.LIZ);
        sb.append(" digits");
        return StringBuilderCache.release(sb);
    }

    public C1757060viP(int i) {
        this.LIZ = i;
    }
}
