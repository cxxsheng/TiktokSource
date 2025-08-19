package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282350jMk extends C13YX<Boolean> {
    public final boolean d;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VRFreezeDirector(");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1282350jMk(boolean z) {
        super(Boolean.valueOf(z), true);
        this.d = z;
    }
}
