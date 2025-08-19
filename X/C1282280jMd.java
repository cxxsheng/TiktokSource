package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282280jMd extends C13YX<Integer> {
    public final int d;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StartProgress(");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1282280jMd(int i) {
        super(Integer.valueOf(i), true);
        this.d = i;
    }
}
