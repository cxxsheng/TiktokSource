package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* renamed from: X.1GIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334171GIi {
    public static void LIZ(C2334181GIj c2334181GIj, C2334161GIh c2334161GIh) throws IOException {
        c2334181GIj.LIZJ();
        c2334161GIh.LJIIJ.clear();
        while (true) {
            int iLJ = c2334181GIj.LJ();
            if (iLJ != -1) {
                switch (iLJ) {
                    case 1:
                        c2334161GIh.LIZIZ = c2334181GIj.LJII();
                        break;
                    case 2:
                        int iLJIIIIZZ = c2334181GIj.LJIIIIZZ();
                        c2334161GIh.LIZJ = iLJIIIIZZ;
                        if (iLJIIIIZZ != 0) {
                            break;
                        } else {
                            return;
                        }
                    case 3:
                        boolean z = true;
                        if (c2334181GIj.LJIIIIZZ() != 1) {
                            z = false;
                        }
                        c2334161GIh.LIZLLL = z;
                        return;
                    case 4:
                        c2334161GIh.LJ = c2334181GIj.LJIIIIZZ();
                        return;
                    case 5:
                        c2334161GIh.LJFF = c2334181GIj.LJIIIZ();
                        return;
                    case 6:
                        c2334161GIh.LJI = Float.intBitsToFloat(c2334181GIj.LJFF());
                        return;
                    case 7:
                        c2334161GIh.LJII = Double.longBitsToDouble(c2334181GIj.LJI());
                        return;
                    case 8:
                        c2334161GIh.LJIIIIZZ = c2334181GIj.LJII();
                        return;
                    case 9:
                        long jLIZIZ = c2334181GIj.LIZIZ();
                        C2334211GIm c2334211GIm = c2334181GIj.LIZ;
                        c2334211GIm.getClass();
                        byte[] bArr = new byte[(int) jLIZIZ];
                        c2334211GIm.LIZ.get(bArr);
                        c2334161GIh.LJIIIZ = bArr;
                        return;
                    case 10:
                        c2334161GIh.LJIIJ.add(c2334181GIj.LJII());
                        break;
                    default:
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unexpected tag: ");
                        sb.append(iLJ);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            } else {
                return;
            }
        }
    }
}
