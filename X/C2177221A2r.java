package X;

import O.O;
import android.os.SystemClock;
import com.vivo.media.common.ErrorCode;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;

/* renamed from: X.1A2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177221A2r {
    public String LIZ;
    public long LIZJ;
    public String LJFF;
    public String LJI;
    public boolean LJII;
    public long LJIIIIZZ;
    public FileInputStream LJIIJJI;
    public FileInputStream LJIIL;
    public String LJ = "image/jpeg";
    public String LIZLLL = "video/mp4";
    public boolean LIZIZ = true;
    public int LJIIIZ = 1;
    public int LJIIJ = -1;

    public C2177221A2r() {
        boolean z = C21742519wK.LIZ;
    }

    public final ErrorCode LIZ() throws Throwable {
        boolean z;
        FileOutputStream fileOutputStream;
        boolean z2 = C21742519wK.LIZ;
        if (this.LJIIIIZZ <= 0) {
            return ErrorCode.PARAM_INVALID;
        }
        if (this.LIZJ < 0) {
            return ErrorCode.PARAM_INVALID;
        }
        SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new C2177261A2v(this.LJ, "Primary", 0L, 0L));
        arrayList.add(new C2177261A2v(this.LIZLLL, "MotionPhoto", this.LJIIIIZZ, 0L));
        if (this.LJIIL == null) {
            if (this.LJI == null) {
                return ErrorCode.PARAM_INVALID;
            }
            this.LJIIL = new FileInputStream(this.LJI);
        }
        if (this.LJIIJJI == null) {
            if (this.LJFF == null) {
                return ErrorCode.PARAM_INVALID;
            }
            this.LJIIJJI = new FileInputStream(this.LJFF);
        }
        if (this.LIZ == null) {
            return ErrorCode.PARAM_INVALID;
        }
        File file = new File(this.LIZ);
        if (!file.exists()) {
            file.createNewFile();
        }
        if (this.LJII && !this.LIZ.equalsIgnoreCase(this.LJFF)) {
            return ErrorCode.PARAM_INVALID;
        }
        long j = this.LIZJ;
        boolean z3 = this.LIZIZ;
        int i = this.LJIIIZ;
        int i2 = this.LJIIJ;
        C2177231A2s c2177231A2s = new C2177231A2s(i, null, i2, arrayList, j, z3);
        FileInputStream fileInputStream = this.LJIIJJI;
        String str = this.LIZ;
        if (arrayList.size() == 2) {
            SystemClock.elapsedRealtime();
            C2177251A2u.LIZIZ();
            C2375811Hse c2375811HseLIZ = C21742419wJ.LIZ(fileInputStream);
            if (c2375811HseLIZ == null) {
                C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
                c2375811HseLIZ = new C2375811Hse();
            }
            try {
                c2375811HseLIZ.LJJIII("http://ns.google.com/photos/1.0/camera/", "MotionPhoto", Integer.valueOf(z3 ? 1 : 0), null);
                c2375811HseLIZ.LJJIII("http://ns.google.com/photos/1.0/camera/", "MotionPhotoVersion", 1, null);
                c2375811HseLIZ.LJJIII("http://ns.google.com/photos/1.0/camera/", "MotionPhotoPresentationTimestampUs", Long.valueOf(Math.max(j, 0L)), null);
                if (i > 0) {
                    c2375811HseLIZ.LJJIII("http://ns.vivo.com/photos/1.0/camera/", "VMotionPhotoVersion", Integer.valueOf(i), null);
                }
                if (i2 > 0) {
                    c2375811HseLIZ.LJJIII("http://ns.vivo.com/photos/1.0/camera/", "VMotionPhotoSource", Integer.valueOf(i2), null);
                }
                c2375811HseLIZ.LJJIII("http://ns.vivo.com/photos/1.0/camera/", "VMediaKitVersion", "1.0.0.0-portrait_live-0213", null);
                int iLJJIFFI = c2375811HseLIZ.LJJIFFI("http://ns.google.com/photos/1.0/container/", "Directory");
                if (iLJJIFFI > 0) {
                    z = false;
                    for (int i3 = 1; i3 < iLJJIFFI + 1; i3++) {
                        String strLIZ = C2375821Hsf.LIZ(i3, "Directory");
                        new StringBuilder();
                        C1A35 c1a35LJIIL = c2375811HseLIZ.LJIIL(O.C(strLIZ, C2375821Hsf.LIZIZ("http://ns.google.com/photos/1.0/container/", "Item")), "Semantic");
                        c1a35LJIIL.LIZIZ();
                        c1a35LJIIL.LIZ().LJ();
                        boolean z4 = C21742519wK.LIZ;
                        if (!"Primary".equals(c1a35LJIIL.LIZIZ())) {
                            if ("MotionPhoto".equals(c1a35LJIIL.LIZIZ())) {
                                c2375811HseLIZ.LJIJI(i3, "http://ns.google.com/photos/1.0/container/", "Directory");
                                if (C21742519wK.LIZIZ) {
                                    C21742419wJ.LIZJ(c2375811HseLIZ);
                                }
                            }
                        } else {
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                for (C2177261A2v c2177261A2v : c2177231A2s.LJFF) {
                    if (!z || !"Primary".equals(c2177261A2v.LIZIZ)) {
                        C2375991Hsw c2375991Hsw = new C2375991Hsw();
                        c2375991Hsw.LJI(512, true);
                        c2375991Hsw.LJI(1024, true);
                        C2375991Hsw c2375991Hsw2 = new C2375991Hsw();
                        c2375991Hsw2.LJI(256, true);
                        c2375811HseLIZ.LJJIIJZLJL("Directory", c2375991Hsw, c2375991Hsw2);
                        String strLIZ2 = C2375821Hsf.LIZ(-1, "Directory");
                        new StringBuilder();
                        String strC = O.C(strLIZ2, C2375821Hsf.LIZIZ("http://ns.google.com/photos/1.0/container/", "Item"));
                        c2375811HseLIZ.LJJJZ(strC, "Mime", c2177261A2v.LIZ);
                        c2375811HseLIZ.LJJJZ(strC, "Semantic", c2177261A2v.LIZIZ);
                        c2375811HseLIZ.LJJJZ(strC, "Length", String.valueOf(c2177261A2v.LIZJ));
                        c2375811HseLIZ.LJJJZ(strC, "Padding", String.valueOf(c2177261A2v.LIZLLL));
                    }
                }
                if (C21742519wK.LIZIZ) {
                    C21742419wJ.LIZJ(c2375811HseLIZ);
                }
                fileInputStream.getChannel().position(0L);
                boolean zLJI = C21742419wJ.LJI(fileInputStream, str, c2375811HseLIZ);
                SystemClock.elapsedRealtime();
                c2177231A2s.toString();
                if (zLJI) {
                    FileInputStream fileInputStream2 = this.LJIIL;
                    String str2 = this.LIZ;
                    int i4 = C21742619wL.LIZ;
                    if (fileInputStream2 != null && str2 != null) {
                        try {
                            fileOutputStream = new FileOutputStream(str2, true);
                        } catch (IOException e) {
                            e = e;
                            fileOutputStream = null;
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = null;
                        }
                        try {
                            long jLIZIZ = C21742619wL.LIZIZ(fileInputStream2, fileOutputStream);
                            C21742619wL.LIZ(fileOutputStream);
                            if (jLIZIZ > 0) {
                                SystemClock.elapsedRealtime();
                                return ErrorCode.OK;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            try {
                                e.toString();
                                boolean z5 = C21742519wK.LIZ;
                                C21742619wL.LIZ(fileOutputStream);
                                return ErrorCode.FILE_IO;
                            } catch (Throwable th2) {
                                th = th2;
                                C21742619wL.LIZ(fileOutputStream);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            C21742619wL.LIZ(fileOutputStream);
                            throw th;
                        }
                    }
                    return ErrorCode.FILE_IO;
                }
            } catch (Exception e3) {
                e3.toString();
                boolean z6 = C21742519wK.LIZ;
            }
        }
        return ErrorCode.META_MODIFY_FAIL;
    }

    public final void LIZJ(FileInputStream fileInputStream) throws IOException {
        fileInputStream.getChannel().position();
        fileInputStream.available();
        boolean z = C21742519wK.LIZ;
        this.LJIIL = fileInputStream;
    }

    public final void LIZIZ(FileInputStream fileInputStream) throws IOException {
        if (fileInputStream != null) {
            fileInputStream.getChannel().position();
            fileInputStream.available();
            boolean z = C21742519wK.LIZ;
            this.LJIIJJI = fileInputStream;
            return;
        }
        throw new InvalidParameterException("photoInputStream is null");
    }
}
