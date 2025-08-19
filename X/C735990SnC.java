package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0SnC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735990SnC implements InterfaceC735970SnA {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;

    @Override // X.InterfaceC735970SnA
    public final float getCenterX() {
        return this.LIZ;
    }

    @Override // X.InterfaceC735970SnA
    public final float getCenterY() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC735970SnA
    public final float getHeight() {
        return this.LJFF;
    }

    @Override // X.InterfaceC735970SnA
    public final float getWidth() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("centerX: ");
        sb.append(this.LIZ);
        sb.append(" centerY: ");
        sb.append(this.LIZIZ);
        sb.append(" rotation: ");
        sb.append(this.LIZJ);
        sb.append(" scale: ");
        sb.append(this.LIZLLL);
        sb.append(" width: ");
        sb.append(this.LJ);
        sb.append(" height: ");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }
}
