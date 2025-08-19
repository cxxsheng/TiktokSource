package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.0Lew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552510Lew {
    public Bitmap LIZ;
    public Bitmap LIZIZ;
    public Bitmap LIZJ;
    public Bitmap LIZLLL;
    public Bitmap LJ;
    public Bitmap LJFF;
    public Bitmap LJI;
    public Bitmap LJII;
    public Bitmap LJIIIIZZ;
    public Bitmap LJIIIZ;
    public List<Bitmap> LJIIJ;
    public Bitmap LJIIJJI;

    public final String toString() {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bitmapModel:avatar=");
        Bitmap bitmap = this.LIZ;
        Integer numValueOf5 = null;
        if (bitmap != null) {
            numValueOf = Integer.valueOf(bitmap.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", avatarBg");
        Bitmap bitmap2 = this.LIZIZ;
        if (bitmap2 != null) {
            numValueOf2 = Integer.valueOf(bitmap2.hashCode());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(", dotText=");
        Bitmap bitmap3 = this.LIZJ;
        if (bitmap3 != null) {
            numValueOf3 = Integer.valueOf(bitmap3.hashCode());
        } else {
            numValueOf3 = null;
        }
        sb.append(numValueOf3);
        sb.append(", dotBg=");
        Bitmap bitmap4 = this.LIZLLL;
        if (bitmap4 != null) {
            numValueOf4 = Integer.valueOf(bitmap4.hashCode());
        } else {
            numValueOf4 = null;
        }
        sb.append(numValueOf4);
        sb.append(", msgBt=");
        Bitmap bitmap5 = this.LJ;
        if (bitmap5 != null) {
            numValueOf5 = Integer.valueOf(bitmap5.hashCode());
        }
        sb.append(numValueOf5);
        return StringBuilderCache.release(sb);
    }
}
