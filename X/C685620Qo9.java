package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Qo9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C685620Qo9 {
    public final boolean LIZ;
    public boolean LIZIZ = true;
    public String LIZJ;

    public static C685620Qo9 LIZ() {
        return new C685620Qo9(true);
    }

    public static C685620Qo9 LIZIZ() {
        return new C685620Qo9(false);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrontRearChangeEvent{toFront=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C685620Qo9(boolean z) {
        this.LIZ = z;
    }
}
