package X;

import com.bd.im.model.font.IMFontType;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0y33, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846740y33 {
    public final float LIZ;
    public final float LIZIZ;
    public final IMFontType LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1846740y33)) {
            return false;
        }
        C1846740y33 c1846740y33 = (C1846740y33) obj;
        return Float.compare(this.LIZ, c1846740y33.LIZ) == 0 && Float.compare(this.LIZIZ, c1846740y33.LIZIZ) == 0 && this.LIZJ == c1846740y33.LIZJ;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        IMFontType iMFontType = this.LIZJ;
        return iFloatToIntBits + (iMFontType == null ? 0 : iMFontType.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMFontParam(fontScale=");
        sb.append(this.LIZ);
        sb.append(", viewZoom=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1846740y33() {
        this(0.0f, 0.0f, null);
    }

    public final boolean LIZ() {
        if (this.LIZJ == IMFontType.LargeFont130V2) {
            return true;
        }
        return false;
    }

    public C1846740y33(float f, float f2, IMFontType iMFontType) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = iMFontType;
    }
}
