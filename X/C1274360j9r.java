package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.opt.profileinstall.profile.FileSectionType;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.0j9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274360j9r {
    public static final byte[] LIZ = {112, 114, 111, 0};
    public static final byte[] LIZIZ = {112, 114, 109, 0};

    public static int[] LIZLLL(int i, InputStream inputStream) {
        int[] iArr = new int[i];
        int iLJ = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iLJ += C460370Hui.LJ(inputStream);
            iArr[i2] = iLJ;
        }
        return iArr;
    }

    public static void LJIIJ(OutputStream outputStream, C1274370j9s c1274370j9s) throws IOException {
        int iIntValue = 0;
        for (int i : c1274370j9s.LJII) {
            Integer numValueOf = Integer.valueOf(i);
            C460370Hui.LJI(outputStream, numValueOf.intValue() - iIntValue);
            iIntValue = numValueOf.intValue();
        }
    }

    public static void LJIILJJIL(OutputStream outputStream, C1274370j9s c1274370j9s) throws IOException {
        int i = 0;
        for (Map.Entry<Integer, Integer> entry : c1274370j9s.LJIIIIZZ.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                C460370Hui.LJI(outputStream, iIntValue - i);
                C460370Hui.LJI(outputStream, 0);
                i = iIntValue;
            }
        }
    }

    public static void LJIIJJI(OutputStream outputStream, C1274370j9s c1274370j9s) throws IOException {
        LJIILJJIL(outputStream, c1274370j9s);
        LJIIJ(outputStream, c1274370j9s);
        byte[] bArr = new byte[((((c1274370j9s.LJI * 2) + 8) - 1) & (-8)) / 8];
        for (Map.Entry<Integer, Integer> entry : c1274370j9s.LJIIIIZZ.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if ((iIntValue2 & 2) != 0) {
                int iLIZJ = LIZJ(2, iIntValue, c1274370j9s.LJI);
                int i = iLIZJ / 8;
                bArr[i] = (byte) ((1 << (iLIZJ % 8)) | bArr[i]);
            }
            if ((iIntValue2 & 4) != 0) {
                int iLIZJ2 = LIZJ(4, iIntValue, c1274370j9s.LJI);
                int i2 = iLIZJ2 / 8;
                bArr[i2] = (byte) ((1 << (iLIZJ2 % 8)) | bArr[i2]);
            }
        }
        outputStream.write(bArr);
    }

    public static byte[] LIZ(C1274370j9s[] c1274370j9sArr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (C1274370j9s c1274370j9s : c1274370j9sArr) {
            length += LIZIZ(c1274370j9s.LIZ, c1274370j9s.LIZIZ, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + (c1274370j9s.LJ * 2) + c1274370j9s.LJFF + (((((c1274370j9s.LJI * 2) + 8) - 1) & (-8)) / 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, C1274340j9p.LIZJ)) {
            int length2 = c1274370j9sArr.length;
            while (i < length2) {
                C1274370j9s c1274370j9s2 = c1274370j9sArr[i];
                LJIIL(byteArrayOutputStream, c1274370j9s2, LIZIZ(c1274370j9s2.LIZ, c1274370j9s2.LIZIZ, bArr));
                LJIIJJI(byteArrayOutputStream, c1274370j9s2);
                i++;
            }
        } else {
            for (C1274370j9s c1274370j9s3 : c1274370j9sArr) {
                LJIIL(byteArrayOutputStream, c1274370j9s3, LIZIZ(c1274370j9s3.LIZ, c1274370j9s3.LIZIZ, bArr));
            }
            int length3 = c1274370j9sArr.length;
            while (i < length3) {
                LJIIJJI(byteArrayOutputStream, c1274370j9sArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The bytes saved do not match expectation. actual=");
        sb.append(byteArrayOutputStream.size());
        sb.append(" expected=");
        sb.append(length);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static int LIZJ(int i, int i2, int i3) {
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    return i2 + i3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected flag: ");
                sb.append(i);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            return i2;
        }
        throw new IllegalStateException("HOT methods are not stored in the bitmap");
    }

    public static void LJIIL(OutputStream outputStream, C1274370j9s c1274370j9s, String str) throws IOException {
        C460370Hui.LJI(outputStream, str.getBytes(StandardCharsets.UTF_8).length);
        C460370Hui.LJI(outputStream, c1274370j9s.LJ);
        C460370Hui.LJFF(outputStream, c1274370j9s.LJFF, 4);
        C460370Hui.LJFF(outputStream, c1274370j9s.LIZJ, 4);
        C460370Hui.LJFF(outputStream, c1274370j9s.LJI, 4);
        outputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    public static C1274370j9s[] LJFF(InputStream inputStream, int i, C1274370j9s[] c1274370j9sArr) {
        if (inputStream.available() == 0) {
            return new C1274370j9s[0];
        }
        if (i == c1274370j9sArr.length) {
            String[] strArr = new String[i];
            int[] iArr = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                int iLJ = C460370Hui.LJ(inputStream);
                iArr[i2] = C460370Hui.LJ(inputStream);
                strArr[i2] = new String(C460370Hui.LIZIZ(iLJ, inputStream), StandardCharsets.UTF_8);
            }
            for (int i3 = 0; i3 < i; i3++) {
                C1274370j9s c1274370j9s = c1274370j9sArr[i3];
                if (c1274370j9s.LIZIZ.equals(strArr[i3])) {
                    int i4 = iArr[i3];
                    c1274370j9s.LJ = i4;
                    c1274370j9s.LJII = LIZLLL(i4, inputStream);
                } else {
                    throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
                }
            }
            return c1274370j9sArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static C1274370j9s[] LJII(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (Arrays.equals(bArr, C1274340j9p.LIZIZ)) {
            int iLIZLLL = (int) C460370Hui.LIZLLL(1, inputStream);
            byte[] bArrLIZJ = C460370Hui.LIZJ(inputStream, (int) C460370Hui.LIZLLL(4, inputStream), (int) C460370Hui.LIZLLL(4, inputStream));
            if (inputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrLIZJ);
                try {
                    C1274370j9s[] c1274370j9sArrLJIIIIZZ = LJIIIIZZ(byteArrayInputStream, iLIZLLL, str);
                    byteArrayInputStream.close();
                    return c1274370j9sArrLJIIIIZZ;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "readProfile", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        byteArrayInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "readProfile", "java/lang/Throwable", ProfileManager.VERSION);
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        }
        throw new IllegalStateException("Unsupported version");
    }

    public static void LJIILIIL(OutputStream outputStream, int i, C1274370j9s c1274370j9s) throws IOException {
        byte[] bArr = new byte[((((Integer.bitCount(i & (-2)) * c1274370j9s.LJI) + 8) - 1) & (-8)) / 8];
        for (Map.Entry<Integer, Integer> entry : c1274370j9s.LJIIIIZZ.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            int i2 = 0;
            for (int i3 = 1; i3 <= 4; i3 <<= 1) {
                if (i3 != 1 && (i3 & i) != 0) {
                    if ((i3 & iIntValue2) == i3) {
                        int i4 = (c1274370j9s.LJI * i2) + iIntValue;
                        int i5 = i4 / 8;
                        bArr[i5] = (byte) ((1 << (i4 % 8)) | bArr[i5]);
                    }
                    i2++;
                }
            }
        }
        outputStream.write(bArr);
    }

    public static String LIZIZ(String str, String str2, byte[] bArr) {
        Object obj;
        byte[] bArr2 = C1274340j9p.LJ;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = C1274340j9p.LIZLLL;
        String str3 = "!";
        if (!zEquals && !Arrays.equals(bArr, bArr3)) {
            obj = "!";
        } else {
            obj = Constants.COLON_SEPARATOR;
        }
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(Constants.COLON_SEPARATOR, "!");
            }
            if (!Constants.COLON_SEPARATOR.equals(obj)) {
                return str2;
            }
            return str2.replace("!", Constants.COLON_SEPARATOR);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (!str2.contains("!") && !str2.contains(Constants.COLON_SEPARATOR)) {
            if (str2.endsWith(".apk")) {
                return str2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            if (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) {
                str3 = Constants.COLON_SEPARATOR;
            }
            sb.append(str3);
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        if ("!".equals(obj)) {
            return str2.replace(Constants.COLON_SEPARATOR, "!");
        }
        if (!Constants.COLON_SEPARATOR.equals(obj)) {
            return str2;
        }
        return str2.replace("!", Constants.COLON_SEPARATOR);
    }

    public static C1274370j9s[] LJIIIIZZ(InputStream inputStream, int i, String str) throws IOException {
        int i2;
        if (inputStream.available() == 0) {
            return new C1274370j9s[0];
        }
        C1274370j9s[] c1274370j9sArr = new C1274370j9s[i];
        for (int i3 = 0; i3 < i; i3++) {
            int iLJ = C460370Hui.LJ(inputStream);
            int iLJ2 = C460370Hui.LJ(inputStream);
            c1274370j9sArr[i3] = new C1274370j9s(str, new String(C460370Hui.LIZIZ(iLJ, inputStream), StandardCharsets.UTF_8), C460370Hui.LIZLLL(4, inputStream), iLJ2, (int) C460370Hui.LIZLLL(4, inputStream), (int) C460370Hui.LIZLLL(4, inputStream), new int[iLJ2], new TreeMap());
        }
        for (int i4 = 0; i4 < i; i4++) {
            C1274370j9s c1274370j9s = c1274370j9sArr[i4];
            int iAvailable = inputStream.available() - c1274370j9s.LJFF;
            int iLJ3 = 0;
            while (inputStream.available() > iAvailable) {
                iLJ3 += C460370Hui.LJ(inputStream);
                c1274370j9s.LJIIIIZZ.put(Integer.valueOf(iLJ3), 1);
                for (int iLJ4 = C460370Hui.LJ(inputStream); iLJ4 > 0; iLJ4--) {
                    C460370Hui.LJ(inputStream);
                    int iLIZLLL = (int) C460370Hui.LIZLLL(1, inputStream);
                    if (iLIZLLL != 6 && iLIZLLL != 7) {
                        while (iLIZLLL > 0) {
                            C460370Hui.LIZLLL(1, inputStream);
                            for (int iLIZLLL2 = (int) C460370Hui.LIZLLL(1, inputStream); iLIZLLL2 > 0; iLIZLLL2--) {
                                C460370Hui.LJ(inputStream);
                            }
                            iLIZLLL--;
                        }
                    }
                }
            }
            if (inputStream.available() == iAvailable) {
                c1274370j9s.LJII = LIZLLL(c1274370j9s.LJ, inputStream);
                BitSet bitSetValueOf = BitSet.valueOf(C460370Hui.LIZIZ(((((c1274370j9s.LJI * 2) + 8) - 1) & (-8)) / 8, inputStream));
                int i5 = 0;
                while (true) {
                    int i6 = c1274370j9s.LJI;
                    if (i5 < i6) {
                        if (bitSetValueOf.get(LIZJ(2, i5, i6))) {
                            i2 = 2;
                        } else {
                            i2 = 0;
                        }
                        if (bitSetValueOf.get(LIZJ(4, i5, i6))) {
                            i2 |= 4;
                        }
                        if (i2 != 0) {
                            Integer num = c1274370j9s.LJIIIIZZ.get(Integer.valueOf(i5));
                            if (num == null) {
                                num = 0;
                            }
                            c1274370j9s.LJIIIIZZ.put(Integer.valueOf(i5), Integer.valueOf(num.intValue() | i2));
                        }
                        i5++;
                    }
                }
            } else {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
        }
        return c1274370j9sArr;
    }

    public static boolean LJIIIZ(OutputStream outputStream, byte[] bArr, C1274370j9s[] c1274370j9sArr) throws Throwable {
        int length;
        int i;
        byte[] bArr2 = C1274340j9p.LIZ;
        if (Arrays.equals(bArr, bArr2)) {
            ArrayList arrayList = new ArrayList(3);
            ArrayList arrayList2 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                C460370Hui.LJI(byteArrayOutputStream, c1274370j9sArr.length);
                int i2 = 2;
                for (C1274370j9s c1274370j9s : c1274370j9sArr) {
                    try {
                        i = i2 + 4;
                    } catch (Throwable th) {
                        th = th;
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "writeDexFileSection", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "writeDexFileSection", "java/lang/Throwable", ProfileManager.VERSION);
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                    try {
                        C460370Hui.LJFF(byteArrayOutputStream, c1274370j9s.LIZJ, 4);
                        C460370Hui.LJFF(byteArrayOutputStream, c1274370j9s.LIZLLL, 4);
                        C460370Hui.LJFF(byteArrayOutputStream, c1274370j9s.LJI, 4);
                        String strLIZIZ = LIZIZ(c1274370j9s.LIZ, c1274370j9s.LIZIZ, bArr2);
                        int length2 = strLIZIZ.getBytes(StandardCharsets.UTF_8).length;
                        C460370Hui.LJI(byteArrayOutputStream, length2);
                        i2 = i + 4 + 4 + 2 + length2;
                        byteArrayOutputStream.write(strLIZIZ.getBytes(StandardCharsets.UTF_8));
                    } catch (Throwable th3) {
                        th = th3;
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "writeDexFileSection", "java/lang/Throwable", ProfileManager.VERSION);
                        byteArrayOutputStream.close();
                        throw th;
                    }
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (i2 == byteArray.length) {
                    C1274380j9t c1274380j9t = new C1274380j9t(FileSectionType.DEX_FILES, byteArray, false);
                    byteArrayOutputStream.close();
                    arrayList.add(c1274380j9t);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    int i3 = 0;
                    for (int i4 = 0; i4 < c1274370j9sArr.length; i4++) {
                        try {
                            C1274370j9s c1274370j9s2 = c1274370j9sArr[i4];
                            C460370Hui.LJI(byteArrayOutputStream2, i4);
                            C460370Hui.LJI(byteArrayOutputStream2, c1274370j9s2.LJ);
                            i3 = i3 + 2 + 2 + (c1274370j9s2.LJ * 2);
                            LJIIJ(byteArrayOutputStream2, c1274370j9s2);
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                    if (i3 == byteArray2.length) {
                        C1274380j9t c1274380j9t2 = new C1274380j9t(FileSectionType.CLASSES, byteArray2, true);
                        byteArrayOutputStream2.close();
                        arrayList.add(c1274380j9t2);
                        ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                        int i5 = 0;
                        for (int i6 = 0; i6 < c1274370j9sArr.length; i6++) {
                            try {
                                C1274370j9s c1274370j9s3 = c1274370j9sArr[i6];
                                Iterator<Map.Entry<Integer, Integer>> it = c1274370j9s3.LJIIIIZZ.entrySet().iterator();
                                int iIntValue = 0;
                                while (it.hasNext()) {
                                    iIntValue |= it.next().getValue().intValue();
                                }
                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                try {
                                    try {
                                        LJIILIIL(byteArrayOutputStream4, iIntValue, c1274370j9s3);
                                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                                        byteArrayOutputStream4.close();
                                        ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                                        try {
                                            LJIILJJIL(byteArrayOutputStream5, c1274370j9s3);
                                            byte[] byteArray4 = byteArrayOutputStream5.toByteArray();
                                            byteArrayOutputStream5.close();
                                            C460370Hui.LJI(byteArrayOutputStream3, i6);
                                            int length3 = byteArray3.length + 2 + byteArray4.length;
                                            C460370Hui.LJFF(byteArrayOutputStream3, length3, 4);
                                            C460370Hui.LJI(byteArrayOutputStream3, iIntValue);
                                            byteArrayOutputStream3.write(byteArray3);
                                            byteArrayOutputStream3.write(byteArray4);
                                            i5 = i5 + 2 + 4 + length3;
                                        } catch (Throwable th5) {
                                            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "createMethodsWithInlineCaches", "java/lang/Throwable", ProfileManager.VERSION);
                                            try {
                                                byteArrayOutputStream5.close();
                                            } catch (Throwable th6) {
                                                CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "createMethodsWithInlineCaches", "java/lang/Throwable", ProfileManager.VERSION);
                                                th5.addSuppressed(th6);
                                            }
                                            throw th5;
                                        }
                                    } finally {
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "createCompressibleMethodsSection", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        byteArrayOutputStream3.close();
                                        throw th;
                                    } catch (Throwable th8) {
                                        CatcherTrace.reportThrowable(th8, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "createCompressibleMethodsSection", "java/lang/Throwable", ProfileManager.VERSION);
                                        th.addSuppressed(th8);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        }
                        byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
                        if (i5 == byteArray5.length) {
                            C1274380j9t c1274380j9t3 = new C1274380j9t(FileSectionType.METHODS, byteArray5, true);
                            byteArrayOutputStream3.close();
                            arrayList.add(c1274380j9t3);
                            int i7 = 4;
                            long j = 4;
                            long size = j + j + 4 + (arrayList.size() * 16);
                            C460370Hui.LJFF(outputStream, arrayList.size(), 4);
                            int i8 = 0;
                            while (i8 < arrayList.size()) {
                                C1274380j9t c1274380j9t4 = (C1274380j9t) arrayList.get(i8);
                                C460370Hui.LJFF(outputStream, c1274380j9t4.LIZ.getValue(), i7);
                                C460370Hui.LJFF(outputStream, size, i7);
                                if (c1274380j9t4.LIZJ) {
                                    byte[] bArr3 = c1274380j9t4.LIZIZ;
                                    long length4 = bArr3.length;
                                    byte[] bArrLIZ = C460370Hui.LIZ(bArr3);
                                    arrayList2.add(bArrLIZ);
                                    C460370Hui.LJFF(outputStream, bArrLIZ.length, i7);
                                    C460370Hui.LJFF(outputStream, length4, i7);
                                    length = bArrLIZ.length;
                                } else {
                                    arrayList2.add(c1274380j9t4.LIZIZ);
                                    C460370Hui.LJFF(outputStream, c1274380j9t4.LIZIZ.length, i7);
                                    C460370Hui.LJFF(outputStream, 0L, i7);
                                    length = c1274380j9t4.LIZIZ.length;
                                }
                                size += length;
                                i8++;
                                i7 = 4;
                            }
                            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                                outputStream.write((byte[]) arrayList2.get(i9));
                            }
                            return true;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Expected size ");
                        sb.append(i5);
                        sb.append(", does not match actual size ");
                        sb.append(byteArray5.length);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                    try {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Expected size ");
                        sb2.append(i3);
                        sb2.append(", does not match actual size ");
                        sb2.append(byteArray2.length);
                        throw new IllegalStateException(StringBuilderCache.release(sb2));
                    } catch (Throwable th10) {
                        th = th10;
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "createCompressibleClassSection", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            byteArrayOutputStream2.close();
                            throw th;
                        } catch (Throwable th11) {
                            CatcherTrace.reportThrowable(th11, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "createCompressibleClassSection", "java/lang/Throwable", ProfileManager.VERSION);
                            th.addSuppressed(th11);
                            throw th;
                        }
                    }
                }
                try {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Expected size ");
                    sb3.append(i2);
                    sb3.append(", does not match actual size ");
                    sb3.append(byteArray.length);
                    throw new IllegalStateException(StringBuilderCache.release(sb3));
                } catch (Throwable th12) {
                    th = th12;
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "writeDexFileSection", "java/lang/Throwable", ProfileManager.VERSION);
                    byteArrayOutputStream.close();
                    throw th;
                }
            } catch (Throwable th13) {
                th = th13;
            }
        } else {
            byte[] bArr4 = C1274340j9p.LIZIZ;
            if (Arrays.equals(bArr, bArr4)) {
                byte[] bArrLIZ2 = LIZ(c1274370j9sArr, bArr4);
                C460370Hui.LJFF(outputStream, c1274370j9sArr.length, 1);
                C460370Hui.LJFF(outputStream, bArrLIZ2.length, 4);
                byte[] bArrLIZ3 = C460370Hui.LIZ(bArrLIZ2);
                C460370Hui.LJFF(outputStream, bArrLIZ3.length, 4);
                outputStream.write(bArrLIZ3);
                return true;
            }
            byte[] bArr5 = C1274340j9p.LIZLLL;
            if (Arrays.equals(bArr, bArr5)) {
                C460370Hui.LJFF(outputStream, c1274370j9sArr.length, 1);
                for (C1274370j9s c1274370j9s4 : c1274370j9sArr) {
                    int size2 = c1274370j9s4.LJIIIIZZ.size() * 4;
                    String strLIZIZ2 = LIZIZ(c1274370j9s4.LIZ, c1274370j9s4.LIZIZ, bArr5);
                    C460370Hui.LJI(outputStream, strLIZIZ2.getBytes(StandardCharsets.UTF_8).length);
                    C460370Hui.LJI(outputStream, c1274370j9s4.LJII.length);
                    C460370Hui.LJFF(outputStream, size2, 4);
                    C460370Hui.LJFF(outputStream, c1274370j9s4.LIZJ, 4);
                    outputStream.write(strLIZIZ2.getBytes(StandardCharsets.UTF_8));
                    Iterator<Integer> it2 = c1274370j9s4.LJIIIIZZ.keySet().iterator();
                    while (it2.hasNext()) {
                        C460370Hui.LJI(outputStream, it2.next().intValue());
                        C460370Hui.LJI(outputStream, 0);
                    }
                    for (int i10 : c1274370j9s4.LJII) {
                        C460370Hui.LJI(outputStream, i10);
                    }
                }
                return true;
            }
            byte[] bArr6 = C1274340j9p.LIZJ;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrLIZ4 = LIZ(c1274370j9sArr, bArr6);
                C460370Hui.LJFF(outputStream, c1274370j9sArr.length, 1);
                C460370Hui.LJFF(outputStream, bArrLIZ4.length, 4);
                byte[] bArrLIZ5 = C460370Hui.LIZ(bArrLIZ4);
                C460370Hui.LJFF(outputStream, bArrLIZ5.length, 4);
                outputStream.write(bArrLIZ5);
                return true;
            }
            byte[] bArr7 = C1274340j9p.LJ;
            if (Arrays.equals(bArr, bArr7)) {
                C460370Hui.LJI(outputStream, c1274370j9sArr.length);
                for (C1274370j9s c1274370j9s5 : c1274370j9sArr) {
                    String strLIZIZ3 = LIZIZ(c1274370j9s5.LIZ, c1274370j9s5.LIZIZ, bArr7);
                    C460370Hui.LJI(outputStream, strLIZIZ3.getBytes(StandardCharsets.UTF_8).length);
                    C460370Hui.LJI(outputStream, c1274370j9s5.LJIIIIZZ.size());
                    C460370Hui.LJI(outputStream, c1274370j9s5.LJII.length);
                    C460370Hui.LJFF(outputStream, c1274370j9s5.LIZJ, 4);
                    outputStream.write(strLIZIZ3.getBytes(StandardCharsets.UTF_8));
                    Iterator<Integer> it3 = c1274370j9s5.LJIIIIZZ.keySet().iterator();
                    while (it3.hasNext()) {
                        C460370Hui.LJI(outputStream, it3.next().intValue());
                    }
                    for (int i11 : c1274370j9s5.LJII) {
                        C460370Hui.LJI(outputStream, i11);
                    }
                }
                return true;
            }
            return false;
        }
    }

    public static C1274370j9s[] LJ(InputStream inputStream, byte[] bArr, byte[] bArr2, C1274370j9s[] c1274370j9sArr) throws IOException {
        byte[] bArr3 = C1274340j9p.LJFF;
        if (Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(C1274340j9p.LIZ, bArr2)) {
                if (Arrays.equals(bArr, bArr3)) {
                    int iLIZLLL = (int) C460370Hui.LIZLLL(1, inputStream);
                    byte[] bArrLIZJ = C460370Hui.LIZJ(inputStream, (int) C460370Hui.LIZLLL(4, inputStream), (int) C460370Hui.LIZLLL(4, inputStream));
                    if (inputStream.read() <= 0) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrLIZJ);
                        try {
                            C1274370j9s[] c1274370j9sArrLJFF = LJFF(byteArrayInputStream, iLIZLLL, c1274370j9sArr);
                            byteArrayInputStream.close();
                            return c1274370j9sArrLJFF;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "readMetadata001", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                byteArrayInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "readMetadata001", "java/lang/Throwable", ProfileManager.VERSION);
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    }
                    throw new IllegalStateException("Content found after the end of file");
                }
                throw new IllegalStateException("Unsupported meta version");
            }
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (Arrays.equals(bArr, C1274340j9p.LJI)) {
            int iLJ = C460370Hui.LJ(inputStream);
            byte[] bArrLIZJ2 = C460370Hui.LIZJ(inputStream, (int) C460370Hui.LIZLLL(4, inputStream), (int) C460370Hui.LIZLLL(4, inputStream));
            if (inputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrLIZJ2);
                try {
                    C1274370j9s[] c1274370j9sArrLJI = LJI(byteArrayInputStream2, bArr2, iLJ, c1274370j9sArr);
                    byteArrayInputStream2.close();
                    return c1274370j9sArrLJI;
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "readMetadataV002", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        byteArrayInputStream2.close();
                        throw th3;
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.op.profileinstall.pr.ProfileTranscoder", "readMetadataV002", "java/lang/Throwable", ProfileManager.VERSION);
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        }
        throw new IllegalStateException("Unsupported meta version");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        r2 = r11[r5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if (r2 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        r2.LIZLLL = r0;
        r1 = LIZLLL(r3, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        if (java.util.Arrays.equals(r9, X.C1274340j9p.LJ) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        r2.LJ = r3;
        r2.LJII = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        r4 = r4 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1274370j9s[] LJI(java.io.InputStream r8, byte[] r9, int r10, X.C1274370j9s[] r11) throws java.io.IOException {
        /*
            int r1 = r8.available()
            r0 = 0
            if (r1 != 0) goto La
            X.0j9s[] r0 = new X.C1274370j9s[r0]
            return r0
        La:
            int r0 = r11.length
            if (r10 != r0) goto L87
            r4 = 0
        Le:
            if (r4 >= r10) goto L86
            X.C460370Hui.LJ(r8)
            int r0 = X.C460370Hui.LJ(r8)
            java.lang.String r7 = new java.lang.String
            byte[] r1 = X.C460370Hui.LIZIZ(r0, r8)
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            r7.<init>(r1, r0)
            r0 = 4
            long r0 = X.C460370Hui.LIZLLL(r0, r8)
            int r3 = X.C460370Hui.LJ(r8)
            int r2 = r11.length
            if (r2 <= 0) goto L70
            java.lang.String r2 = "!"
            int r2 = r7.indexOf(r2)
            if (r2 >= 0) goto L3c
            java.lang.String r2 = ":"
            int r2 = r7.indexOf(r2)
        L3c:
            if (r2 <= 0) goto L6e
            int r2 = r2 + 1
            java.lang.String r6 = r7.substring(r2)
        L44:
            r5 = 0
        L45:
            int r2 = r11.length
            if (r5 >= r2) goto L70
            r2 = r11[r5]
            java.lang.String r2 = r2.LIZIZ
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L6b
            r2 = r11[r5]
            if (r2 == 0) goto L70
            r2.LIZLLL = r0
            int[] r1 = LIZLLL(r3, r8)
            byte[] r0 = X.C1274340j9p.LJ
            boolean r0 = java.util.Arrays.equals(r9, r0)
            if (r0 == 0) goto L68
            r2.LJ = r3
            r2.LJII = r1
        L68:
            int r4 = r4 + 1
            goto Le
        L6b:
            int r5 = r5 + 1
            goto L45
        L6e:
            r6 = r7
            goto L44
        L70:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Missing profile key: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
        L86:
            return r11
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Mismatched number of dex files found in metadata"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1274360j9r.LJI(java.io.InputStream, byte[], int, X.0j9s[]):X.0j9s[]");
    }
}
