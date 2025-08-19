package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ZOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903060ZOb {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomContainerParams(playerX=");
        sb.append(this.LIZ);
        sb.append(", playerY=");
        sb.append(this.LIZIZ);
        sb.append(", playerW=");
        sb.append(this.LIZJ);
        sb.append(", playerH=");
        sb.append(this.LIZLLL);
        sb.append(", containerX=");
        sb.append(this.LJ);
        sb.append(", containerY=");
        sb.append(this.LJFF);
        sb.append(", containerW=");
        sb.append(this.LJI);
        sb.append(", containerH=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C903060ZOb(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
        this.LJI = f7;
        this.LJII = f8;
    }
}
