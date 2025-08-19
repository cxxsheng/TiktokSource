package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.archivepatcher.shared.PatchConstants$DeltaFormat;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: X.19x2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21746919x2 extends AbstractC21746119wu {
    public final File LIZ;
    public final InterfaceC21745019wj LIZIZ;
    public final ExecutorService LIZJ;

    public final AbstractC21746119wu LIZLLL(PatchConstants$DeltaFormat patchConstants$DeltaFormat) {
        int i = C1756170vgy.LIZ[patchConstants$DeltaFormat.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return new C21745119wk(this.LIZIZ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected delta format ");
                sb.append(patchConstants$DeltaFormat);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return new C21746919x2(this.LIZ, null, null, null);
        }
        return new AbstractC21746119wu() { // from class: X.19x1
            @Override // X.AbstractC21746119wu
            public final void LIZIZ(AbstractC21746619wz abstractC21746619wz, InputStream inputStream, OutputStream outputStream, C21745719wq c21745719wq) throws IOException {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 4096);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream, 16384);
                try {
                    C21746719x0.LIZ(abstractC21746619wz, bufferedOutputStream, bufferedInputStream);
                } finally {
                    bufferedOutputStream.flush();
                }
            }
        };
    }

    public static List LJ(List list, AbstractC21749319xQ abstractC21749319xQ) {
        long jLIZIZ;
        long jLIZIZ2 = abstractC21749319xQ.LIZIZ();
        long jLIZIZ3 = abstractC21749319xQ.LIZIZ() + abstractC21749319xQ.LIZ();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        long jLIZIZ4 = 0;
        long j = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC21746619wz abstractC21746619wz = (AbstractC21746619wz) it.next();
            if (abstractC21746619wz != null && j < jLIZIZ3) {
                if (j >= jLIZIZ2) {
                    if (abstractC21746619wz.LIZIZ() + j <= jLIZIZ3) {
                        arrayList.add(abstractC21746619wz);
                        jLIZIZ = abstractC21746619wz.LIZIZ();
                        j += jLIZIZ;
                    } else {
                        arrayList.add(abstractC21746619wz.LJ(0L, jLIZIZ3 - j));
                        break;
                    }
                } else {
                    if (abstractC21746619wz.LIZIZ() + j <= jLIZIZ2) {
                        jLIZIZ = abstractC21746619wz.LIZIZ();
                    } else {
                        long j2 = jLIZIZ2 - j;
                        if (abstractC21746619wz.LIZIZ() + j <= jLIZIZ3) {
                            arrayList.add(abstractC21746619wz.LJ(j2, abstractC21746619wz.LIZIZ() - j2));
                            jLIZIZ = abstractC21746619wz.LIZIZ();
                        } else {
                            arrayList.add(abstractC21746619wz.LJ(j2, jLIZIZ3 - jLIZIZ2));
                            break;
                        }
                    }
                    j += jLIZIZ;
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC21746619wz abstractC21746619wz2 = (AbstractC21746619wz) it2.next();
            if (abstractC21746619wz2 != null) {
                jLIZIZ4 += abstractC21746619wz2.LIZIZ();
            }
        }
        if (jLIZIZ4 == abstractC21749319xQ.LIZ()) {
            return arrayList;
        }
        throw new RuntimeException("real size not equals to required");
    }

    public C21746919x2(File file, C21745819wr c21745819wr, ExecutorService executorService, InterfaceC21745019wj interfaceC21745019wj) {
        this.LIZ = file == null ? new File(System.getProperty("java.io.tmpdir")) : file;
        C21749419xR.LIZ = c21745819wr;
        this.LIZIZ = interfaceC21745019wj;
        this.LIZJ = executorService;
    }

    @Override // X.AbstractC21746119wu
    public final void LIZIZ(AbstractC21746619wz abstractC21746619wz, InputStream inputStream, OutputStream outputStream, C21745719wq c21745719wq) throws IOException {
        File fileCreateTempFile;
        if (!this.LIZ.exists()) {
            this.LIZ.mkdirs();
        }
        File file = this.LIZ;
        if (C21749419xR.LIZ != null) {
            fileCreateTempFile = C21744619wf.LIZIZ("gfbfv1", "old");
        } else {
            fileCreateTempFile = File.createTempFile("gfbfv1", "old", file);
        }
        try {
            LIZJ(abstractC21746619wz, fileCreateTempFile, inputStream, outputStream, c21745719wq);
        } finally {
            if (fileCreateTempFile != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileCreateTempFile);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0309 A[Catch: all -> 0x0349, TryCatch #6 {all -> 0x0349, blocks: (B:74:0x021c, B:75:0x0226, B:77:0x022a, B:79:0x0244, B:81:0x025b, B:84:0x0261, B:96:0x02b7, B:98:0x02bc, B:100:0x02c1, B:107:0x02f6, B:114:0x0304, B:116:0x0309, B:117:0x030c, B:103:0x02cb, B:104:0x02d4, B:106:0x02ec, B:118:0x030d, B:119:0x0314, B:120:0x0315, B:121:0x0329, B:123:0x032c), top: B:164:0x021c }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x034f  */
    /* JADX WARN: Type inference failed for: r11v4, types: [X.19rp] */
    /* JADX WARN: Type inference failed for: r1v27, types: [X.19xQ] */
    /* JADX WARN: Type inference failed for: r1v30, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.19x6] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.19rp] */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.19x5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.AbstractC21746619wz r32, java.io.File r33, final java.io.InputStream r34, final java.io.OutputStream r35, X.C21745719wq r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 891
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21746919x2.LIZJ(X.19wz, java.io.File, java.io.InputStream, java.io.OutputStream, X.19wq):void");
    }
}
