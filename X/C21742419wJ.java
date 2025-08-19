package X;

import android.media.ExifInterface;
import android.os.Build;
import android.os.SystemClock;
import com.adobe.xmp.XMPException;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.19wJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21742419wJ {
    public static final byte[] LIZ = "Exif\u0000\u0000".getBytes(Charset.forName("US-ASCII"));

    public static String LIZJ(C2375811Hse c2375811Hse) {
        byte[] bArrLIZIZ = LIZIZ(c2375811Hse);
        if (bArrLIZIZ != null) {
            return new String(bArrLIZIZ, StandardCharsets.UTF_8);
        }
        return null;
    }

    public static byte[] LIZIZ(C2375811Hse c2375811Hse) {
        try {
            C2376001Hsx c2376001Hsx = new C2376001Hsx();
            c2376001Hsx.LJI(64, true);
            c2376001Hsx.LJI(16, true);
            return C21742819wN.LIZ(c2375811Hse, c2376001Hsx);
        } catch (XMPException e) {
            e.toString();
            boolean z = C21742519wK.LIZ;
            return null;
        }
    }

    public static boolean LJFF(byte[] bArr) {
        byte[] bArr2;
        if (bArr.length < 29) {
            return false;
        }
        try {
            bArr2 = new byte[29];
            System.arraycopy(bArr, 0, bArr2, 0, 29);
        } catch (UnsupportedEncodingException unused) {
        }
        if (!new String(bArr2, "UTF-8").equals("http://ns.adobe.com/xap/1.0/\u0000")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        r3 = r5.LIZJ;
        r2 = r3.length - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r2 < 1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (r3[r2] != 62) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        if (r3[r2 - 1] == 63) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        r4 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        r4 = r4 - 29;
        r2 = new byte[r4];
        java.lang.System.arraycopy(r5.LIZJ, 29, r2, 0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        r2 = r2 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        r4 = r3.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        r0 = X.C21742819wN.LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        return X.C2375891Hsm.LIZIZ(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        r0.toString();
        r0 = X.C21742519wK.LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2375811Hse LIZ(java.io.InputStream r6) throws java.io.IOException {
        /*
            r4 = 1
            java.util.ArrayList r0 = LIZLLL(r6, r4)
            r6 = 0
            if (r0 != 0) goto Lb
            boolean r0 = X.C21742519wK.LIZ
            return r6
        Lb:
            java.util.Iterator r1 = r0.iterator()
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L57
            java.lang.Object r5 = r1.next()
            X.19us r5 = (X.C21733519us) r5
            byte[] r0 = r5.LIZJ
            boolean r0 = LJFF(r0)
            if (r0 == 0) goto Lf
            byte[] r3 = r5.LIZJ
            int r2 = r3.length
            int r2 = r2 - r4
        L27:
            if (r2 < r4) goto L48
            r1 = r3[r2]
            r0 = 62
            if (r1 != r0) goto L45
            int r0 = r2 + (-1)
            r1 = r3[r0]
            r0 = 63
            if (r1 == r0) goto L45
            int r4 = r2 + 1
        L39:
            r3 = 29
            int r4 = r4 - r3
            byte[] r2 = new byte[r4]
            byte[] r1 = r5.LIZJ
            r0 = 0
            java.lang.System.arraycopy(r1, r3, r2, r0, r4)
            goto L4a
        L45:
            int r2 = r2 + (-1)
            goto L27
        L48:
            int r4 = r3.length
            goto L39
        L4a:
            X.1Hsq r0 = X.C21742819wN.LIZ     // Catch: com.adobe.xmp.XMPException -> L51
            X.1Hse r0 = X.C2375891Hsm.LIZIZ(r2)     // Catch: com.adobe.xmp.XMPException -> L51
            return r0
        L51:
            r0 = move-exception
            r0.toString()
            boolean r0 = X.C21742519wK.LIZ
        L57:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21742419wJ.LIZ(java.io.InputStream):X.1Hse");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        if (r10 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
    
        r2 = new X.C21733519us();
        r2.LIZ = r6;
        r2.LIZIZ = -1;
        r1 = r9.available();
        r0 = new byte[r1];
        r2.LIZJ = r0;
        r9.read(r0, 0, r1);
        r3.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007a, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList LIZLLL(java.io.InputStream r9, boolean r10) throws java.io.IOException {
        /*
            r8 = 0
            int r0 = r9.read()     // Catch: java.io.IOException -> L7e
            r5 = 255(0xff, float:3.57E-43)
            if (r0 != r5) goto L7d
            int r1 = r9.read()     // Catch: java.io.IOException -> L7e
            r0 = 216(0xd8, float:3.03E-43)
            if (r1 != r0) goto L7d
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.io.IOException -> L7e
            r3.<init>()     // Catch: java.io.IOException -> L7e
        L16:
            int r0 = r9.read()     // Catch: java.io.IOException -> L7e
            r7 = -1
            if (r0 == r7) goto L7c
            if (r0 == r5) goto L20
            return r8
        L20:
            int r6 = r9.read()     // Catch: java.io.IOException -> L7e
            if (r6 == r5) goto L20
            if (r6 != r7) goto L29
            return r8
        L29:
            r0 = 218(0xda, float:3.05E-43)
            r4 = 0
            if (r6 != r0) goto L31
            if (r10 != 0) goto L7a
            goto L63
        L31:
            int r1 = r9.read()     // Catch: java.io.IOException -> L7e
            int r0 = r9.read()     // Catch: java.io.IOException -> L7e
            if (r1 == r7) goto L7b
            if (r0 == r7) goto L7b
            int r1 = r1 << 8
            r1 = r1 | r0
            if (r10 == 0) goto L4d
            r0 = 225(0xe1, float:3.15E-43)
            if (r6 == r0) goto L4d
            int r0 = r1 + (-2)
            long r0 = (long) r0     // Catch: java.io.IOException -> L7e
            r9.skip(r0)     // Catch: java.io.IOException -> L7e
            goto L16
        L4d:
            X.19us r2 = new X.19us     // Catch: java.io.IOException -> L7e
            r2.<init>()     // Catch: java.io.IOException -> L7e
            r2.LIZ = r6     // Catch: java.io.IOException -> L7e
            r2.LIZIZ = r1     // Catch: java.io.IOException -> L7e
            int r1 = r1 + (-2)
            byte[] r0 = new byte[r1]     // Catch: java.io.IOException -> L7e
            r2.LIZJ = r0     // Catch: java.io.IOException -> L7e
            r9.read(r0, r4, r1)     // Catch: java.io.IOException -> L7e
            r3.add(r2)     // Catch: java.io.IOException -> L7e
            goto L16
        L63:
            X.19us r2 = new X.19us     // Catch: java.io.IOException -> L7e
            r2.<init>()     // Catch: java.io.IOException -> L7e
            r2.LIZ = r6     // Catch: java.io.IOException -> L7e
            r2.LIZIZ = r7     // Catch: java.io.IOException -> L7e
            int r1 = r9.available()     // Catch: java.io.IOException -> L7e
            byte[] r0 = new byte[r1]     // Catch: java.io.IOException -> L7e
            r2.LIZJ = r0     // Catch: java.io.IOException -> L7e
            r9.read(r0, r4, r1)     // Catch: java.io.IOException -> L7e
            r3.add(r2)     // Catch: java.io.IOException -> L7e
        L7a:
            return r3
        L7b:
            return r8
        L7c:
            return r3
        L7d:
            return r8
        L7e:
            boolean r0 = X.C21742519wK.LIZ
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21742419wJ.LIZLLL(java.io.InputStream, boolean):java.util.ArrayList");
    }

    public static List LJ(ArrayList arrayList, C2375811Hse c2375811Hse) {
        byte[] bArrLIZIZ;
        if (arrayList != null) {
            int i = 1;
            if (arrayList.size() > 1 && (bArrLIZIZ = LIZIZ(c2375811Hse)) != null && bArrLIZIZ.length <= 65502) {
                boolean z = C21742519wK.LIZ;
                int length = bArrLIZIZ.length;
                byte[] bArr = new byte[length + 29];
                System.arraycopy("http://ns.adobe.com/xap/1.0/\u0000".getBytes(), 0, bArr, 0, 29);
                System.arraycopy(bArrLIZIZ, 0, bArr, 29, bArrLIZIZ.length);
                C21733519us c21733519us = new C21733519us();
                c21733519us.LIZ = 225;
                c21733519us.LIZIZ = length + 31;
                c21733519us.LIZJ = bArr;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((C21733519us) arrayList.get(i2)).LIZ == 225 && LJFF(((C21733519us) arrayList.get(i2)).LIZJ)) {
                        arrayList.set(i2, c21733519us);
                        return arrayList;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                if (((C21733519us) arrayList.get(0)).LIZ != 225) {
                    i = 0;
                }
                arrayList2.addAll(arrayList.subList(0, i));
                arrayList2.add(c21733519us);
                arrayList2.addAll(arrayList.subList(i, arrayList.size()));
                return arrayList2;
            }
            return null;
        }
        return null;
    }

    public static boolean LJI(InputStream inputStream, String str, C2375811Hse c2375811Hse) throws Throwable {
        FileOutputStream fileOutputStream;
        ExifInterface exifInterface;
        byte[] bArrLIZIZ;
        byte[] bArr;
        boolean zHasAttribute;
        try {
            List listLJ = LJ(LIZLLL(inputStream, false), c2375811Hse);
            if (listLJ == null) {
                return false;
            }
            C21742619wL.LIZ(inputStream);
            try {
                fileOutputStream = new FileOutputStream(str);
                try {
                    try {
                        fileOutputStream.write(255);
                        fileOutputStream.write(216);
                        ArrayList arrayList = (ArrayList) listLJ;
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C21733519us c21733519us = (C21733519us) it.next();
                            fileOutputStream.write(255);
                            fileOutputStream.write(c21733519us.LIZ);
                            int i = c21733519us.LIZIZ;
                            if (i > 0) {
                                fileOutputStream.write(i >> 8);
                                fileOutputStream.write(i & 255);
                            }
                            fileOutputStream.write(c21733519us.LIZJ);
                        }
                        C21742619wL.LIZ(fileOutputStream);
                        int i2 = 0;
                        boolean z = false;
                        while (true) {
                            if (i2 < arrayList.size()) {
                                byte[] bArr2 = ((C21733519us) arrayList.get(i2)).LIZJ;
                                if (bArr2 != null && (bArr = LIZ) != null && bArr2.length >= bArr.length && bArr2.length != 0 && bArr.length != 0) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 < bArr.length) {
                                            if (bArr2[i3] == bArr[i3]) {
                                                i3++;
                                            }
                                        } else {
                                            try {
                                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(((C21733519us) arrayList.get(i2)).LIZJ);
                                                if (Build.VERSION.SDK_INT >= 30) {
                                                    zHasAttribute = new ExifInterface(byteArrayInputStream, 1).hasAttribute("Xmp");
                                                } else {
                                                    zHasAttribute = false;
                                                }
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("maybeModifyExifXmp xmpPartOfExif:");
                                                sb.append(zHasAttribute);
                                                StringBuilderCache.release(sb);
                                                boolean z2 = C21742519wK.LIZ;
                                                if (!zHasAttribute) {
                                                    break;
                                                }
                                            } catch (Exception unused) {
                                            }
                                            z = true;
                                        }
                                    }
                                }
                                i2++;
                            } else if (z) {
                                SystemClock.elapsedRealtime();
                                try {
                                    exifInterface = new ExifInterface(str);
                                    bArrLIZIZ = LIZIZ(c2375811Hse);
                                } catch (Exception e) {
                                    e.toString();
                                    boolean z3 = C21742519wK.LIZ;
                                }
                                if (bArrLIZIZ != null) {
                                    exifInterface.setAttribute("Xmp", new String(bArrLIZIZ, StandardCharsets.UTF_8));
                                    exifInterface.saveAttributes();
                                    if (C21742519wK.LIZIZ) {
                                        SystemClock.elapsedRealtime();
                                        return true;
                                    }
                                }
                            }
                        }
                        return true;
                    } catch (IOException e2) {
                        e = e2;
                        e.toString();
                        boolean z4 = C21742519wK.LIZ;
                        C21742619wL.LIZ(fileOutputStream);
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    C21742619wL.LIZ(fileOutputStream);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
                C21742619wL.LIZ(fileOutputStream);
                throw th;
            }
        } finally {
            C21742619wL.LIZ(inputStream);
        }
    }
}
