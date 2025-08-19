package X;

import com.google.archivepatcher.shared.PartiallyUncompressingPipe;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.19xA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21747719xA {
    public static List<C21748119xE<Object>> LIZIZ(List<AbstractC21749319xQ> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (AbstractC21749319xQ abstractC21749319xQ : list) {
            abstractC21749319xQ.getClass();
            arrayList.add(new C21748119xE(abstractC21749319xQ, null));
        }
        return arrayList;
    }

    public static void LIZ(List list, AbstractC21746619wz abstractC21746619wz, C21714619rp c21714619rp) {
        InputStream inputStreamLIZJ;
        List<C21748119xE<Object>> listLIZIZ = LIZIZ(list);
        PartiallyUncompressingPipe partiallyUncompressingPipe = new PartiallyUncompressingPipe(c21714619rp);
        try {
            Iterator it = ((ArrayList) listLIZIZ).iterator();
            long jLIZIZ = 0;
            while (it.hasNext()) {
                C21748119xE c21748119xE = (C21748119xE) it.next();
                long jLIZIZ2 = c21748119xE.LIZIZ() - jLIZIZ;
                if (jLIZIZ2 > 0) {
                    try {
                        InputStream inputStreamLIZJ2 = abstractC21746619wz.LJ(jLIZIZ, jLIZIZ2).LIZJ();
                        try {
                            partiallyUncompressingPipe.LIZ(inputStreamLIZJ2, PartiallyUncompressingPipe.Mode.COPY);
                            if (inputStreamLIZJ2 != null) {
                                inputStreamLIZJ2.close();
                            }
                        } finally {
                        }
                    } finally {
                    }
                }
                inputStreamLIZJ = abstractC21746619wz.LJ(c21748119xE.LIZIZ(), c21748119xE.LIZ()).LIZJ();
                try {
                    partiallyUncompressingPipe.LIZ(inputStreamLIZJ, PartiallyUncompressingPipe.Mode.UNCOMPRESS_NOWRAP);
                    if (inputStreamLIZJ != null) {
                        inputStreamLIZJ.close();
                    }
                    jLIZIZ = c21748119xE.LIZIZ() + c21748119xE.LIZ();
                } finally {
                }
            }
            long jLIZIZ3 = abstractC21746619wz.LIZIZ() - jLIZIZ;
            if (jLIZIZ3 > 0) {
                inputStreamLIZJ = abstractC21746619wz.LJ(jLIZIZ, jLIZIZ3).LIZJ();
                try {
                    partiallyUncompressingPipe.LIZ(inputStreamLIZJ, PartiallyUncompressingPipe.Mode.COPY);
                    if (inputStreamLIZJ != null) {
                        inputStreamLIZJ.close();
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            partiallyUncompressingPipe.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    partiallyUncompressingPipe.close();
                    throw th2;
                } finally {
                    th.addSuppressed(th);
                }
            }
        }
    }
}
