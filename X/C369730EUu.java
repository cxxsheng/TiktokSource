package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0EUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369730EUu {
    public static final /* synthetic */ int LIZIZ = 0;
    public final float LIZ;

    public final int hashCode() {
        return Float.floatToIntBits(this.LIZ);
    }

    public final String toString() {
        float f = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaselineShift(multiplier=");
        sb.append(f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C369730EUu(float f) {
        this.LIZ = f;
    }

    public final boolean equals(Object obj) {
        float f = this.LIZ;
        if (!(obj instanceof C369730EUu) || Float.compare(f, ((C369730EUu) obj).LIZ) != 0) {
            return false;
        }
        return true;
    }
}
