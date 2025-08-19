package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0FPQ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FPQ {
    public final String LIZ = "";
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final long LJFF;
    public final int LJI;
    public final boolean LJII;
    public final ArrayList<C0FPS> LJIIIIZZ;
    public final C0FPS LJIIIZ;
    public boolean LJIIJ;

    public final void LIZJ() {
        if (!this.LJIIJ) {
            return;
        }
        "ImageVector.Builder is single use, create a new instance to create a new ImageVector".toString();
        throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
    }

    public final void LIZIZ() {
        LIZJ();
        C0FPS c0fpsRemove = this.LJIIIIZZ.remove(r1.size() - 1);
        this.LJIIIIZZ.get(r2.size() - 1).LJIIIZ.add(new C390040FAx(c0fpsRemove.LIZ, c0fpsRemove.LIZIZ, c0fpsRemove.LIZJ, c0fpsRemove.LIZLLL, c0fpsRemove.LJ, c0fpsRemove.LJFF, c0fpsRemove.LJI, c0fpsRemove.LJII, c0fpsRemove.LJIIIIZZ, c0fpsRemove.LJIIIZ));
    }

    public C0FPQ(float f, float f2, float f3, float f4, long j, int i, boolean z) {
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = j;
        this.LJI = i;
        this.LJII = z;
        ArrayList<C0FPS> arrayList = new ArrayList<>();
        this.LJIIIIZZ = arrayList;
        C0FPS c0fps = new C0FPS(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.LJIIIZ = c0fps;
        arrayList.add(c0fps);
    }

    public final void LIZ(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list) {
        LIZJ();
        this.LJIIIIZZ.add(new C0FPS(str, f, f2, f3, f4, f5, f6, f7, list, 512));
    }
}
