package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0trS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685790trS extends C13YX<Boolean> {
    public final boolean d;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequireSurface(");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1685790trS(boolean z) {
        super(Boolean.valueOf(z), true);
        this.d = z;
    }
}
