package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.archivepatcher.shared.JreDeflateParameters;
import com.ss.android.ttapkdiffpatch.SoLoadUtils;
import com.ss.android.ttapkdiffpatch.applier.ApplyPatchFailException;
import com.ss.android.ttapkdiffpatch.applier.DiffType;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* renamed from: X.19wY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21743919wY implements InterfaceC21744219wb {
    public final C21744819wh LIZ;
    public final C21745419wn LIZIZ;

    public final InterfaceC21744119wa LIZ(DiffType diffType) throws ApplyPatchFailException {
        if (diffType != null) {
            int i = C21743719wW.LIZ[diffType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return this.LIZ;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown diff type");
                sb.append(diffType);
                throw new ApplyPatchFailException(1010, StringBuilderCache.release(sb));
            }
            return this.LIZIZ;
        }
        throw new ApplyPatchFailException(1010, "empty diffType");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.19wn] */
    public C21743919wY(final ExecutorService executorService, long j) {
        final C21744819wh c21744819wh = new C21744819wh(new SoLoadUtils(), j);
        this.LIZ = c21744819wh;
        this.LIZIZ = new InterfaceC21744119wa(c21744819wh, executorService) { // from class: X.19wn
            public final C21746919x2 LIZ;
            public final long LIZIZ = 1;

            /* JADX WARN: Type inference failed for: r0v0, types: [X.19wr] */
            {
                this.LIZ = new C21746919x2(C21744619wf.LIZLLL(), new InterfaceC21745919ws() { // from class: X.19wr
                }, executorService, c21744819wh);
            }

            @Override // X.InterfaceC21744119wa
            public final int LIZ(String str, String str2, String str3, C21743819wX c21743819wX) throws Throwable {
                InputStream inputStream;
                FileOutputStream fileOutputStream;
                int[] iArr;
                int i;
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    C21745519wo c21745519wo = new C21745519wo();
                    int i2 = 1;
                    c21745519wo.LJ = true;
                    int i3 = 2;
                    boolean[] zArr = {true, false};
                    int[] iArr2 = {0, 1, 2};
                    int[] iArr3 = {1, 2, 3, 4, 5, 6, 7, 8, 9};
                    int i4 = 0;
                    loop0: while (true) {
                        InputStream inputStream2 = null;
                        if (i4 < i3) {
                            boolean z = zArr[i4];
                            if (z != c21745519wo.LIZJ) {
                                Deflater deflater = c21745519wo.LIZLLL;
                                if (deflater != null) {
                                    deflater.end();
                                    c21745519wo.LIZLLL = null;
                                }
                                c21745519wo.LIZJ = z;
                            }
                            int i5 = 0;
                            do {
                                int i6 = iArr2[i5];
                                Deflater deflater2 = c21745519wo.LIZLLL;
                                if (deflater2 != null && i6 != c21745519wo.LIZIZ) {
                                    deflater2.reset();
                                    c21745519wo.LIZLLL.setStrategy(i6);
                                }
                                c21745519wo.LIZIZ = i6;
                                if (i6 == i3) {
                                    iArr = new int[i2];
                                    iArr[0] = i2;
                                } else {
                                    iArr = iArr3;
                                }
                                int length = iArr.length;
                                for (int i7 = 0; i7 < length; i7++) {
                                    i = iArr[i7];
                                    if (i < 0 || i > 9) {
                                        break loop0;
                                    }
                                    Deflater deflater3 = c21745519wo.LIZLLL;
                                    if (deflater3 != null && i != c21745519wo.LIZ) {
                                        deflater3.reset();
                                        c21745519wo.LIZLLL.setLevel(i);
                                    }
                                    c21745519wo.LIZ = i;
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    try {
                                        c21745519wo.LIZ(new ByteArrayInputStream(C1778540wH3.LIZ), byteArrayOutputStream);
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        messageDigest.reset();
                                        byte[] bArrDigest = messageDigest.digest(byteArray);
                                        StringBuilder sb = new StringBuilder();
                                        for (byte b : bArrDigest) {
                                            int i8 = b & 255;
                                            if (i8 < 16) {
                                                sb.append('0');
                                            }
                                            sb.append(Integer.toHexString(i8));
                                        }
                                        map2.put(JreDeflateParameters.of(i, i6, z), sb.toString());
                                    } catch (IOException e) {
                                        throw new RuntimeException(e);
                                    }
                                }
                                i5++;
                                i2 = 1;
                                i3 = 2;
                            } while (i5 < 3);
                            i4++;
                        } else {
                            Deflater deflater4 = c21745519wo.LIZLLL;
                            if (deflater4 != null) {
                                deflater4.end();
                            }
                            for (Map.Entry<JreDeflateParameters, String> entry : C1757140viX.LIZ.entrySet()) {
                                String str4 = (String) map2.get(entry.getKey());
                                if (!str4.equals(entry.getValue())) {
                                    map.put(entry.getKey(), str4);
                                }
                            }
                            if (!map.isEmpty()) {
                                System.err.println("zlib not compatible on this system");
                                return 1;
                            }
                            File file = new File(str);
                            Inflater inflater = new Inflater(true);
                            try {
                                InputStream fileInputStream = new FileInputStream(str2);
                                try {
                                    InputStream inflaterInputStream = new InflaterInputStream(fileInputStream, inflater, 32768);
                                    try {
                                        fileOutputStream = new FileOutputStream(str3);
                                        try {
                                            C21748719xK c21748719xKLIZIZ = C21748719xK.LIZIZ();
                                            c21743819wX.getClass();
                                            C21745719wq c21745719wq = new C21745719wq(c21748719xKLIZIZ);
                                            c21745719wq.LIZIZ = false;
                                            c21745719wq.LIZ = false;
                                            c21745719wq.LIZJ = false;
                                            long j2 = this.LIZIZ;
                                            if (j2 > 0) {
                                                c21745719wq.LIZLLL = j2;
                                            }
                                            this.LIZ.LIZ(file, inflaterInputStream, fileOutputStream, c21745719wq);
                                            C21744919wi.LIZ(fileInputStream);
                                            C21744919wi.LIZ(inflaterInputStream);
                                            C21744919wi.LIZ(fileOutputStream);
                                            inflater.end();
                                            return 0;
                                        } catch (IOException e2) {
                                            e = e2;
                                            inputStream2 = inflaterInputStream;
                                            inputStream = inputStream2;
                                            inputStream2 = fileInputStream;
                                            try {
                                                CatcherTrace.reportThrowable(e, "c.s.a.ttapkdiffpatch.diffapplier.ArchivePatcherDiffApplier", "applyDiff", "java/io/IOException", ProfileManager.VERSION);
                                                if (C19586811dP.LIZ(e)) {
                                                    throw new ApplyPatchFailException(2011, e);
                                                }
                                                throw new ApplyPatchFailException(2010, e);
                                            } catch (Throwable th) {
                                                th = th;
                                                C21744919wi.LIZ(inputStream2);
                                                C21744919wi.LIZ(inputStream);
                                                C21744919wi.LIZ(fileOutputStream);
                                                inflater.end();
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            inputStream2 = inflaterInputStream;
                                            inputStream = inputStream2;
                                            inputStream2 = fileInputStream;
                                            C21744919wi.LIZ(inputStream2);
                                            C21744919wi.LIZ(inputStream);
                                            C21744919wi.LIZ(fileOutputStream);
                                            inflater.end();
                                            throw th;
                                        }
                                    } catch (IOException e3) {
                                        e = e3;
                                        fileOutputStream = null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        fileOutputStream = null;
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    fileOutputStream = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                    fileOutputStream = null;
                                }
                            } catch (IOException e5) {
                                e = e5;
                                inputStream = null;
                                fileOutputStream = null;
                            } catch (Throwable th5) {
                                th = th5;
                                inputStream = null;
                                fileOutputStream = null;
                            }
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("compressionLevel must be in the range [0,9]: ");
                    sb2.append(i);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                } catch (NoSuchAlgorithmException e6) {
                    throw new RuntimeException("System doesn't support SHA-256", e6);
                }
            }
        };
    }
}
