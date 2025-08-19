package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;

/* renamed from: X.0ylb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1874360ylb {
    public Rect LIZIZ;
    public Bitmap LIZJ;
    public final C1874210ylM LJ;
    public CloseableReference<CloseableImage> LJFF;
    public int LIZ = 1;
    public boolean LIZLLL = true;

    public final void LIZ() {
        Bitmap bitmap = this.LIZJ;
        if (bitmap != null && !bitmap.isRecycled() && !this.LIZLLL) {
            this.LIZJ.recycle();
            this.LIZJ = null;
        }
        CloseableReference<CloseableImage> closeableReference = this.LJFF;
        if (closeableReference != null) {
            closeableReference.close();
        }
    }

    public C1874360ylb(C1874210ylM c1874210ylM) {
        this.LJ = c1874210ylM;
    }
}
