package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0EzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386750EzG implements Comparable<C386750EzG> {
    public static final /* synthetic */ int b = 0;
    public final float a;

    public static final boolean LIZIZ(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.a);
    }

    public final String toString() {
        return LIZJ(this.a);
    }

    public /* synthetic */ C386750EzG(float f) {
        this.a = f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C386750EzG c386750EzG) {
        return Float.compare(this.a, c386750EzG.a);
    }

    public static String LIZJ(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(f);
        sb.append(".dp");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        float f = this.a;
        if (!(obj instanceof C386750EzG) || Float.compare(f, ((C386750EzG) obj).a) != 0) {
            return false;
        }
        return true;
    }
}
