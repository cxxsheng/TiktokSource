package androidx.emoji2.text;

import X.C1A2G;
import X.C2297251EpE;
import X.C2297291EpI;
import X.C2297321EpL;
import java.nio.ByteBuffer;

/* loaded from: classes46.dex */
public final class TypefaceEmojiRasterizer {
    public static final ThreadLocal<C2297321EpL> LIZLLL = new ThreadLocal<>();
    public final int LIZ;
    public final C2297251EpE LIZIZ;
    public volatile int LIZJ;

    public final int LIZIZ() {
        C2297321EpL c2297321EpLLIZJ = LIZJ();
        int iLIZ = c2297321EpLLIZJ.LIZ(16);
        if (iLIZ != 0) {
            int i = iLIZ + c2297321EpLLIZJ.LIZ;
            return c2297321EpLLIZJ.LIZIZ.getInt(i + c2297321EpLLIZJ.LIZIZ.getInt(i));
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.1EpL, java.lang.Object] */
    public final C2297321EpL LIZJ() {
        ThreadLocal threadLocal = LIZLLL;
        C2297321EpL c2297321EpL = (C2297321EpL) threadLocal.get();
        C2297321EpL c2297321EpL2 = c2297321EpL;
        if (c2297321EpL == null) {
            ?? r4 = new C2297291EpI() { // from class: X.1EpL
            };
            threadLocal.set(r4);
            c2297321EpL2 = r4;
        }
        C1A2G c1a2g = this.LIZIZ.LIZ;
        int i = this.LIZ;
        int iLIZ = c1a2g.LIZ(6);
        if (iLIZ != 0) {
            int i2 = iLIZ + c1a2g.LIZ;
            int i3 = i2 + c1a2g.LIZIZ.getInt(i2) + 4 + (i * 4);
            c2297321EpL2.LIZIZ(i3 + c1a2g.LIZIZ.getInt(i3), c1a2g.LIZIZ);
        }
        return c2297321EpL2;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C2297321EpL c2297321EpLLIZJ = LIZJ();
        int iLIZ = c2297321EpLLIZJ.LIZ(4);
        if (iLIZ != 0) {
            i = c2297321EpLLIZJ.LIZIZ.getInt(iLIZ + c2297321EpLLIZJ.LIZ);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        int iLIZIZ = LIZIZ();
        for (int i2 = 0; i2 < iLIZIZ; i2++) {
            sb.append(Integer.toHexString(LIZ(i2)));
            sb.append(" ");
        }
        return sb.toString();
    }

    public final int LIZ(int i) {
        C2297321EpL c2297321EpLLIZJ = LIZJ();
        int iLIZ = c2297321EpLLIZJ.LIZ(16);
        if (iLIZ != 0) {
            ByteBuffer byteBuffer = c2297321EpLLIZJ.LIZIZ;
            int i2 = iLIZ + c2297321EpLLIZJ.LIZ;
            return byteBuffer.getInt(i2 + byteBuffer.getInt(i2) + 4 + (i * 4));
        }
        return 0;
    }

    public TypefaceEmojiRasterizer(C2297251EpE c2297251EpE, int i) {
        this.LIZIZ = c2297251EpE;
        this.LIZ = i;
    }
}
