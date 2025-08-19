package X;

import android.util.SparseArray;
import androidx.emoji2.text.TypefaceEmojiRasterizer;

/* renamed from: X.1EpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2297261EpF {
    public final SparseArray<C2297261EpF> LIZ;
    public TypefaceEmojiRasterizer LIZIZ;

    public C2297261EpF() {
        this(1);
    }

    public C2297261EpF(int i) {
        this.LIZ = new SparseArray<>(i);
    }

    public final void LIZ(TypefaceEmojiRasterizer typefaceEmojiRasterizer, int i, int i2) {
        C2297261EpF c2297261EpF;
        int iLIZ = typefaceEmojiRasterizer.LIZ(i);
        SparseArray<C2297261EpF> sparseArray = this.LIZ;
        if (sparseArray == null || (c2297261EpF = sparseArray.get(iLIZ)) == null) {
            c2297261EpF = new C2297261EpF();
            this.LIZ.put(typefaceEmojiRasterizer.LIZ(i), c2297261EpF);
        }
        if (i2 > i) {
            c2297261EpF.LIZ(typefaceEmojiRasterizer, i + 1, i2);
        } else {
            c2297261EpF.LIZIZ = typefaceEmojiRasterizer;
        }
    }
}
