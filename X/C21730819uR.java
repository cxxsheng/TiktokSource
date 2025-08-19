package X;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.19uR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21730819uR {
    public static C21731119uU LIZ(String str, List<C21731119uU> list) {
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C21731119uU c21731119uU = (C21731119uU) it.next();
            if (str.equals(c21731119uU.LIZIZ.LIZ)) {
                return c21731119uU;
            }
        }
        return null;
    }

    public static List<C21731119uU> LIZIZ(C21714519ro c21714519ro, long j, long j2) throws IOException {
        boolean z;
        long j3 = j2 + j;
        c21714519ro.a.position(j);
        ArrayList arrayList = new ArrayList();
        while (j < j3) {
            c21714519ro.a.position(j);
            ByteBuffer byteBufferLIZIZ = C21730719uQ.LIZIZ(c21714519ro, 16);
            long j4 = 0;
            while (byteBufferLIZIZ.remaining() >= 4) {
                j4 = byteBufferLIZIZ.getInt() & 4294967295L;
                if (j4 != 0) {
                    break;
                }
            }
            if (byteBufferLIZIZ.remaining() < 4 || (j4 < 8 && j4 != 1)) {
                break;
            }
            String strLIZ = C21730719uQ.LIZ(4, byteBufferLIZIZ);
            if (j4 == 1) {
                if (byteBufferLIZIZ.remaining() < 8) {
                    break;
                }
                j4 = byteBufferLIZIZ.getLong();
                z = true;
            } else {
                z = false;
            }
            C21731019uT c21731019uT = new C21731019uT(strLIZ);
            c21731019uT.LIZIZ = j4;
            c21731019uT.LIZJ = z;
            arrayList.add(new C21731119uU(c21731019uT, j));
            j += c21731019uT.LIZIZ;
        }
        return arrayList;
    }
}
