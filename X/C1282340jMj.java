package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282340jMj extends C13YX<Boolean> {
    public final boolean d;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetTextureBackground(");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1282340jMj(boolean z) {
        super(Boolean.valueOf(z), true);
        this.d = z;
    }
}
