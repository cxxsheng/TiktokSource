package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttapkdiffpatch.applier.DiffType;
import com.ss.android.ttapkdiffpatch.applier.decoder.TTPatchParseException;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.19wT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21743419wT {
    public static DiffType LIZJ(String str) {
        if ("ad".equalsIgnoreCase(str)) {
            return DiffType.ApkDiffPatch;
        }
        if ("hd".equalsIgnoreCase(str)) {
            return DiffType.HDiffPatch;
        }
        if ("ap".equalsIgnoreCase(str)) {
            return DiffType.ArchivePatcher;
        }
        return null;
    }

    public static C21743619wV LIZLLL(String str) {
        DataInputStream dataInputStream;
        C21743319wS c21743319wS;
        String str2;
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            Charset charsetForName = Charset.forName("US-ASCII");
            try {
                try {
                    c21743319wS = new C21743319wS(fileInputStream);
                    dataInputStream = new DataInputStream(c21743319wS);
                } finally {
                    th = th;
                    if (dataInputStream == null) {
                    }
                    C1791980wcj.LIZ(dataInputStream);
                    throw th;
                }
                try {
                    try {
                        try {
                            byte[] bytes = "APKD".getBytes("ASCII");
                            byte[] bArr = new byte[bytes.length];
                            dataInputStream.readFully(bArr);
                            try {
                                if (Arrays.equals(bytes, bArr)) {
                                    int i = dataInputStream.readInt();
                                    int i2 = dataInputStream.readInt();
                                    List<Integer> list = C01AJ.LIZ;
                                    if (((ArrayList) list).contains(Integer.valueOf(i))) {
                                        long j = dataInputStream.readInt();
                                        LIZIZ(j, "Extended Info length < 0");
                                        int i3 = (int) j;
                                        if (i3 <= 209715200) {
                                            if (i3 > 0) {
                                                dataInputStream.readFully(new byte[i3]);
                                            }
                                            byte[] bArr2 = new byte[4];
                                            dataInputStream.readFully(bArr2);
                                            String strTrim = new String(bArr2, charsetForName).trim();
                                            DiffType diffTypeLIZJ = LIZJ(strTrim);
                                            if (diffTypeLIZJ != null) {
                                                long j2 = dataInputStream.readInt();
                                                LIZIZ(j2, "oldApkMd5 length must not be negative");
                                                int i4 = (int) j2;
                                                String str3 = "";
                                                if (i4 <= 0) {
                                                    str2 = "";
                                                } else {
                                                    byte[] bArr3 = new byte[i4];
                                                    dataInputStream.readFully(bArr3);
                                                    str2 = new String(bArr3, charsetForName);
                                                }
                                                long j3 = dataInputStream.readInt();
                                                LIZIZ(j3, "newApkMd5 length must not be negative");
                                                int i5 = (int) j3;
                                                if (i5 > 0) {
                                                    byte[] bArr4 = new byte[i5];
                                                    dataInputStream.readFully(bArr4);
                                                    str3 = new String(bArr4, charsetForName);
                                                }
                                                long j4 = dataInputStream.readLong();
                                                long j5 = dataInputStream.readLong();
                                                long j6 = c21743319wS.b;
                                                if (j5 > j6) {
                                                    long j7 = j5 - j6;
                                                    try {
                                                    } catch (UnsupportedEncodingException e) {
                                                        e = e;
                                                        CatcherTrace.reportThrowable(e, "c.s.a.ttapkdiffpatch.applier.dec.TTPatchParser", "tryParse", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                                                        throw new TTPatchParseException(1006, e);
                                                    }
                                                    try {
                                                        LIZ(j7, dataInputStream.skip(j7), "cannot skip to diff data count ");
                                                    } catch (UnsupportedEncodingException e2) {
                                                        e = e2;
                                                        CatcherTrace.reportThrowable(e, "c.s.a.ttapkdiffpatch.applier.dec.TTPatchParser", "tryParse", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                                                        throw new TTPatchParseException(1006, e);
                                                    } catch (IOException e3) {
                                                        e = e3;
                                                        CatcherTrace.reportThrowable(e, "c.s.a.ttapkdiffpatch.applier.dec.TTPatchParser", "tryParse", "java/io/IOException", ProfileManager.VERSION);
                                                        if (C19586811dP.LIZ(e)) {
                                                            throw new TTPatchParseException(1012, e);
                                                        }
                                                        throw new TTPatchParseException(1007, e);
                                                    }
                                                }
                                                LIZ(j4, dataInputStream.skip(j4), "skip diff data error ");
                                                long j8 = dataInputStream.readLong();
                                                C21743219wR c21743219wR = new C21743219wR(str, j6, j4, j8);
                                                C21743519wU c21743519wU = new C21743519wU();
                                                c21743519wU.LIZ = i;
                                                c21743519wU.LJIIIIZZ = i2;
                                                c21743519wU.LIZLLL = str2;
                                                c21743519wU.LJ = str3;
                                                c21743519wU.LIZJ = diffTypeLIZJ;
                                                c21743519wU.LJFF = j4;
                                                c21743519wU.LJI = c21743219wR;
                                                c21743519wU.LJII = j8;
                                                c21743519wU.LIZIZ = i3;
                                                C21743619wV c21743619wVLIZ = c21743519wU.LIZ();
                                                C1791980wcj.LIZ(dataInputStream);
                                                return c21743619wVLIZ;
                                            }
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("diffType is null or invalid :");
                                            sb.append(strTrim);
                                            throw new TTPatchParseException(1010, StringBuilderCache.release(sb));
                                        }
                                        throw new TTPatchParseException(1011, "extended info length > 200MB!");
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("support ");
                                    sb2.append(list.toString());
                                    sb2.append(" but receive ");
                                    sb2.append(i);
                                    throw new TTPatchParseException(1002, StringBuilderCache.release(sb2));
                                }
                                throw new TTPatchParseException(1001, "Bad identifier, not a TTPatch File");
                            } catch (UnsupportedEncodingException e4) {
                                e = e4;
                            } catch (IOException e5) {
                                e = e5;
                            }
                        } catch (UnsupportedEncodingException e6) {
                            e = e6;
                        }
                    } catch (IOException e7) {
                        e = e7;
                    }
                } catch (Throwable th) {
                    th = th;
                    C1791980wcj.LIZ(dataInputStream);
                    throw th;
                }
            } catch (UnsupportedEncodingException e8) {
                e = e8;
            } catch (IOException e9) {
                e = e9;
            }
        } catch (FileNotFoundException e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.ttapkdiffpatch.applier.dec.TTPatchParser", "tryParse", "java/io/FileNotFoundException", ProfileManager.VERSION);
            throw new TTPatchParseException(1005, e10);
        }
    }

    public static void LIZIZ(long j, String str) throws TTPatchParseException {
        if (j >= 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bad value for ");
        sb.append(str);
        sb.append(": ");
        sb.append(j);
        throw new TTPatchParseException(1008, StringBuilderCache.release(sb));
    }

    public static void LIZ(long j, long j2, String str) throws TTPatchParseException {
        if (j == j2) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" except: ");
        sb.append(j);
        sb.append(" actual: ");
        sb.append(j2);
        throw new TTPatchParseException(1003, StringBuilderCache.release(sb));
    }
}
