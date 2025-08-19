package X;

import O.O;
import android.os.SystemClock;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.InvalidParameterException;

/* renamed from: X.1A2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177211A2q {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(String str) throws Throwable {
        FileInputStream fileInputStream;
        long j;
        FileInputStream fileInputStream2;
        if (str != null && new File(str).exists()) {
            SystemClock.elapsedRealtime();
            C2177251A2u.LIZIZ();
            byte[] bArr = C21742419wJ.LIZ;
            FileInputStream fileInputStream3 = null;
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    C2375811Hse c2375811HseLIZ = C21742419wJ.LIZ(fileInputStream);
                    if (c2375811HseLIZ == null) {
                        C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
                        c2375811HseLIZ = new C2375811Hse();
                    }
                    C21742619wL.LIZ(fileInputStream);
                    try {
                        if (c2375811HseLIZ.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "MotionPhoto") == null && c2375811HseLIZ.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "MicroVideo") == null) {
                            boolean z = C21742519wK.LIZ;
                            return;
                        }
                        c2375811HseLIZ.LJJJI("http://ns.google.com/photos/1.0/camera/", "MotionPhoto");
                        c2375811HseLIZ.LJJJI("http://ns.google.com/photos/1.0/camera/", "MicroVideo");
                        c2375811HseLIZ.LJJJI("http://ns.google.com/photos/1.0/camera/", "MotionPhotoVersion");
                        c2375811HseLIZ.LJJJI("http://ns.google.com/photos/1.0/camera/", "MicroVideoVersion");
                        c2375811HseLIZ.LJJJI("http://ns.google.com/photos/1.0/camera/", "MotionPhotoPresentationTimestampUs");
                        c2375811HseLIZ.LJJJI("http://ns.google.com/photos/1.0/camera/", "MicroVideoPresentationTimestampUs");
                        C1A35 c1a35LJJIJIIJI = c2375811HseLIZ.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "MicroVideoOffset");
                        if (c1a35LJJIJIIJI != null) {
                            j = Long.parseLong(c1a35LJJIJIIJI.LIZIZ());
                        } else {
                            j = 0;
                        }
                        c2375811HseLIZ.LJJJI("http://ns.google.com/photos/1.0/camera/", "MicroVideoOffset");
                        c2375811HseLIZ.LJJJI("http://ns.vivo.com/photos/1.0/camera/", "VMotionPhotoVersion");
                        c2375811HseLIZ.LJJJI("http://ns.vivo.com/photos/1.0/camera/", "VMotionPhotoSource");
                        c2375811HseLIZ.LJJJI("http://ns.vivo.com/photos/1.0/camera/", "VMediaKitVersion");
                        int iLJJIFFI = c2375811HseLIZ.LJJIFFI("http://ns.google.com/photos/1.0/container/", "Directory");
                        boolean z2 = C21742519wK.LIZ;
                        if (iLJJIFFI > 0) {
                            for (int i = 1; i < iLJJIFFI + 1; i++) {
                                String strLIZ = C2375821Hsf.LIZ(i, "Directory");
                                new StringBuilder();
                                String strC = O.C(strLIZ, C2375821Hsf.LIZIZ("http://ns.google.com/photos/1.0/container/", "Item"));
                                C1A35 c1a35LJIIL = c2375811HseLIZ.LJIIL(strC, "Semantic");
                                c1a35LJIIL.LIZIZ();
                                c1a35LJIIL.LIZ().LJ();
                                boolean z3 = C21742519wK.LIZ;
                                if ("MotionPhoto".equals(c1a35LJIIL.LIZIZ())) {
                                    j = Long.parseLong(c2375811HseLIZ.LJIIL(strC, "Length").LIZIZ());
                                    c2375811HseLIZ.LJIJI(i, "http://ns.google.com/photos/1.0/container/", "Directory");
                                    if (C21742519wK.LIZ) {
                                        C21742419wJ.LIZJ(c2375811HseLIZ);
                                    }
                                }
                            }
                        }
                        long length = new File(str).length();
                        if (j > 0 && length - 8 > j) {
                            long j2 = length - j;
                            try {
                                RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
                                try {
                                    randomAccessFile.seek(j2 + 4);
                                    int i2 = randomAccessFile.readInt();
                                    boolean z4 = C21742519wK.LIZ;
                                    if (i2 != 1718909296) {
                                        C21742619wL.LIZ(randomAccessFile);
                                    } else {
                                        new StringBuilder();
                                        throw new InvalidParameterException(O.C(str, " is a motion photo, can't remove motion photo info."));
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    fileInputStream3 = randomAccessFile;
                                    C21742619wL.LIZ(fileInputStream3);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        try {
                            try {
                                fileInputStream2 = new FileInputStream(str);
                            } catch (IOException unused) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream2 = fileInputStream3;
                        }
                        try {
                            C21742419wJ.LJI(fileInputStream2, str, c2375811HseLIZ);
                            C21742619wL.LIZ(fileInputStream2);
                        } catch (IOException unused2) {
                            fileInputStream3 = fileInputStream2;
                            boolean z5 = C21742519wK.LIZ;
                            C21742619wL.LIZ(fileInputStream3);
                            SystemClock.elapsedRealtime();
                            boolean z6 = C21742519wK.LIZ;
                        } catch (Throwable th4) {
                            th = th4;
                            C21742619wL.LIZ(fileInputStream2);
                            throw th;
                        }
                        SystemClock.elapsedRealtime();
                        boolean z62 = C21742519wK.LIZ;
                    } catch (Exception e) {
                        if (!(e instanceof InvalidParameterException)) {
                            e.toString();
                            boolean z7 = C21742519wK.LIZ;
                            return;
                        }
                        throw new InvalidParameterException(e.getMessage());
                    }
                } catch (FileNotFoundException e2) {
                    e = e2;
                    try {
                        e.toString();
                        boolean z8 = C21742519wK.LIZ;
                        C21742619wL.LIZ(fileInputStream);
                    } catch (Throwable th5) {
                        th = th5;
                        fileInputStream3 = fileInputStream;
                        fileInputStream = fileInputStream3;
                        C21742619wL.LIZ(fileInputStream);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    C21742619wL.LIZ(fileInputStream);
                    throw th;
                }
            } catch (FileNotFoundException e3) {
                e = e3;
                fileInputStream = null;
            } catch (Throwable th7) {
                th = th7;
                fileInputStream = fileInputStream3;
                C21742619wL.LIZ(fileInputStream);
                throw th;
            }
        } else {
            throw new InvalidParameterException(O.C("removeMotionPhotoXmpInfo file not found, path:", str));
        }
    }
}
