package X;

import android.graphics.Typeface;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.TypefaceEmojiRasterizer;

/* renamed from: X.1EpE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297251EpE {
    public final C1A2G LIZ;
    public final char[] LIZIZ;
    public final C2297261EpF LIZJ = new C2297261EpF(1024);
    public final Typeface LIZLLL;

    public C2297251EpE(Typeface typeface, C1A2G c1a2g) {
        int i;
        int i2;
        boolean z;
        this.LIZLLL = typeface;
        this.LIZ = c1a2g;
        int iLIZ = c1a2g.LIZ(6);
        if (iLIZ != 0) {
            int i3 = iLIZ + c1a2g.LIZ;
            i = c1a2g.LIZIZ.getInt(i3 + c1a2g.LIZIZ.getInt(i3));
        } else {
            i = 0;
        }
        this.LIZIZ = new char[i * 2];
        int iLIZ2 = c1a2g.LIZ(6);
        if (iLIZ2 != 0) {
            int i4 = iLIZ2 + c1a2g.LIZ;
            int i5 = c1a2g.LIZIZ.getInt(i4 + c1a2g.LIZIZ.getInt(i4));
            for (int i6 = 0; i6 < i5; i6++) {
                TypefaceEmojiRasterizer typefaceEmojiRasterizer = new TypefaceEmojiRasterizer(this, i6);
                C2297321EpL c2297321EpLLIZJ = typefaceEmojiRasterizer.LIZJ();
                int iLIZ3 = c2297321EpLLIZJ.LIZ(4);
                if (iLIZ3 != 0) {
                    i2 = c2297321EpLLIZJ.LIZIZ.getInt(iLIZ3 + c2297321EpLLIZJ.LIZ);
                } else {
                    i2 = 0;
                }
                Character.toChars(i2, this.LIZIZ, i6 * 2);
                Preconditions.checkNotNull(typefaceEmojiRasterizer, "emoji metadata cannot be null");
                if (typefaceEmojiRasterizer.LIZIZ() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                Preconditions.LIZ(z, "invalid metadata codepoint length");
                this.LIZJ.LIZ(typefaceEmojiRasterizer, 0, typefaceEmojiRasterizer.LIZIZ() - 1);
            }
        }
    }
}
