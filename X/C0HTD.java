package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.0HTD, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTD {
    public static final byte[] LJIIJ = {Byte.MAX_VALUE, 69, 76, 70};
    public final RandomAccessFile LIZ;
    public final byte[] LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;

    public final int LIZJ() {
        return (int) LJ(2);
    }

    public final int LIZIZ() {
        return this.LIZ.read() & 255;
    }

    public final void finalize() throws Throwable {
        try {
            try {
                this.LIZ.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.ReadElf", "clo", "java/io/IOException", ProfileManager.VERSION);
            }
        } finally {
            super.finalize();
        }
    }

    public final String LIZLLL(long j) throws IOException {
        long filePointer = this.LIZ.getFilePointer();
        this.LIZ.seek(j);
        RandomAccessFile randomAccessFile = this.LIZ;
        randomAccessFile.readFully(this.LIZIZ, 0, (int) Math.min(r7.length, randomAccessFile.length() - j));
        this.LIZ.seek(filePointer);
        int i = 0;
        while (true) {
            byte[] bArr = this.LIZIZ;
            if (i < bArr.length) {
                if (bArr[i] == 0) {
                    return new String(bArr, 0, i);
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final long LJ(int i) throws IOException {
        int i2 = 0;
        this.LIZ.readFully(this.LIZIZ, 0, i);
        if (this.LIZJ == 1) {
            for (int i3 = i - 1; i3 >= 0; i3--) {
                i2 = (i2 << 8) | (this.LIZIZ[i3] & 255);
            }
        } else {
            int i4 = i - 1;
            int i5 = 0;
            while (i2 <= i4) {
                i5 = (i5 << 8) | (this.LIZIZ[i2] & 255);
                i2++;
            }
            i2 = i5;
        }
        return i2;
    }

    public static boolean LIZ(File file) throws IOException {
        int iLIZIZ;
        String strLIZLLL;
        int i;
        int i2;
        C0HTD c0htd = new C0HTD(file);
        boolean z = false;
        if (Math.max(c0htd.LJFF, c0htd.LJIIIZ) <= 200000) {
            HashSet hashSet = new HashSet();
            byte[] bArr = new byte[(int) Math.max(c0htd.LJFF, c0htd.LJIIIZ)];
            c0htd.LIZ.seek(c0htd.LJ);
            c0htd.LIZ.readFully(bArr, 0, (int) c0htd.LJFF);
            int i3 = 0;
            while (i3 < c0htd.LJFF) {
                if (c0htd.LIZJ == 1) {
                    i = 0;
                    int i4 = 3;
                    do {
                        i = (i << 8) | (bArr[i4 + i3] & 255);
                        i4--;
                    } while (i4 >= 0);
                } else {
                    int i5 = 0;
                    i = 0;
                    do {
                        i = (i << 8) | (bArr[i5 + i3] & 255);
                        i5++;
                    } while (i5 <= 3);
                }
                long j = i;
                int i6 = i3 + 4;
                int i7 = c0htd.LIZLLL;
                if (i7 == 8) {
                    i2 = bArr[i6] & 255;
                    i3 = i6 + 1 + 19;
                } else {
                    int i8 = i6 + i7 + 4;
                    i2 = bArr[i8] & 255;
                    i3 = i8 + 1 + 3;
                }
                if (j != 0 && (i2 & 15) == 2) {
                    hashSet.add(Long.valueOf(j));
                }
            }
            c0htd.LIZ.seek(c0htd.LJIIIIZZ);
            c0htd.LIZ.readFully(bArr, 0, (int) c0htd.LJIIIZ);
            byte[] bytes = "je_malloc".getBytes();
            int length = bytes.length;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                int i9 = 0;
                while (i9 < length) {
                    int iLongValue = (int) (i9 + l.longValue());
                    if (iLongValue >= c0htd.LJIIIZ || bArr[iLongValue] != bytes[i9]) {
                        break;
                    }
                    i9++;
                }
                if (i9 == length && bArr[(int) (i9 + l.longValue())] == 0) {
                    z = true;
                    break;
                }
            }
        } else {
            c0htd.LIZ.seek(c0htd.LJ);
            while (c0htd.LIZ.getFilePointer() < c0htd.LJ + c0htd.LJFF) {
                long jLJ = c0htd.LJ(4);
                int i10 = c0htd.LIZLLL;
                if (i10 == 8) {
                    iLIZIZ = c0htd.LIZIZ();
                    c0htd.LIZIZ();
                    c0htd.LIZJ();
                    c0htd.LJ(c0htd.LIZLLL);
                    c0htd.LJ(c0htd.LIZLLL);
                } else {
                    c0htd.LJ(i10);
                    c0htd.LJ(4);
                    iLIZIZ = c0htd.LIZIZ();
                    c0htd.LIZIZ();
                    c0htd.LIZJ();
                }
                if (jLJ != 0) {
                    long j2 = c0htd.LJIIIIZZ;
                    long j3 = c0htd.LJIIIZ;
                    if (j2 != 0 && jLJ >= 0 && jLJ < j3) {
                        strLIZLLL = c0htd.LIZLLL(j2 + jLJ);
                    } else {
                        strLIZLLL = null;
                    }
                    if (TextUtils.equals("je_malloc", strLIZLLL) && new C0HTE(strLIZLLL, iLIZIZ).LIZJ == 2) {
                        z = true;
                        break;
                    }
                }
            }
        }
        try {
            c0htd.LIZ.close();
            return z;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.ReadElf", "clo", "java/io/IOException", ProfileManager.VERSION);
            return z;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if (r6 == 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0175, code lost:
    
        if (r6 == 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0179, code lost:
    
        if (r6 == 2) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x017d, code lost:
    
        if (r6 == 2) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0181, code lost:
    
        if (r6 == 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01c4, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("Invalid e_machine/EI_CLASS ELF combination: ");
        r1.append(r9);
        r1.append("/");
        r1.append((int) r6);
        r1.append(": ");
        r1.append(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e7, code lost:
    
        throw new java.io.IOException(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0HTD(java.io.File r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HTD.<init>(java.io.File):void");
    }
}
