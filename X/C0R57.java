package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0R57, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R57 extends C0R5M {
    public final boolean LIZ;
    public int LIZIZ = 1;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchDurationConfigEvent{isShortMode=");
        sb.append(this.LIZ);
        sb.append("isEnabled=");
        sb.append(true);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0R57(boolean z) {
        this.LIZ = z;
    }
}
