package X;

import android.graphics.RectF;
import com.ss.android.ugc.aweme.infoSticker.customsticker.crop.CropWindowMoveHandler;

/* renamed from: X.1AQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183411AQm {
    public CropWindowMoveHandler.Type LIZ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public final RectF LIZIZ = new RectF();
    public final RectF LIZJ = new RectF();
    public float LJIIJJI = 1.0f;
    public float LJIIL = 1.0f;

    public final RectF LIZ() {
        this.LIZJ.set(this.LIZIZ);
        return this.LIZJ;
    }

    public static boolean LIZIZ(float f, float f2, float f3, float f4, float f5) {
        if (Math.max(Math.abs(f - f3), Math.abs(f2 - f4)) <= f5) {
            return true;
        }
        return false;
    }
}
