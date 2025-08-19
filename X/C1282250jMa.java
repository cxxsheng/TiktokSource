package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jMa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282250jMa extends C13YX<Float> {
    public final float d;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaySpeed(");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1282250jMa(float f) {
        super(Float.valueOf(f), true);
        this.d = f;
    }
}
