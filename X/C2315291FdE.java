package X;

import bytekn.foundation.io.file.FileManager;
import bytekn.foundation.io.file.IOException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.1FdE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315291FdE {
    public static String LIZJ(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        char[] cArr = new char[fileName.length()];
        int length = fileName.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = fileName.charAt(i);
            cArr[i] = cCharAt;
            if (cCharAt != '_' && cCharAt != '-' && ((Intrinsics.compare((int) cCharAt, 97) < 0 || Intrinsics.compare((int) cCharAt, 122) > 0) && (Intrinsics.compare((int) cCharAt, 48) < 0 || Intrinsics.compare((int) cCharAt, 57) > 0))) {
                cArr[i] = '_';
            }
            i = i2;
        }
        return new String(cArr);
    }

    public static void LIZIZ(C2315371FdM c2315371FdM, C2315371FdM c2315371FdM2, boolean z) throws IOException {
        if (z) {
            FileManager.LIZ.getClass();
            if (FileManager.LIZJ(c2315371FdM2) && !FileManager.LJIILIIL(c2315371FdM2)) {
                throw new IOException(Intrinsics.stringPlus("delete file exception occur,file = ", c2315371FdM2));
            }
        }
        FileManager.LIZ.getClass();
        if (FileManager.LJIILL(c2315371FdM, c2315371FdM2)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rename file exception occur, from = ");
        sb.append(c2315371FdM);
        sb.append(",to = ");
        sb.append(c2315371FdM2);
        throw new IOException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [V, java.lang.Boolean] */
    public static C2315251FdA LIZ(String directory, int i, int i2, long j, InterfaceC2316331Feu interfaceC2316331Feu, boolean z, boolean z2, boolean z3) throws IOException {
        C2315741Fdx c2315741Fdx;
        C2315371FdM c2315371FdMLIZ;
        Intrinsics.checkNotNullParameter(directory, "directory");
        if (j > 0) {
            if (i2 > 0) {
                FileManager.LIZ.getClass();
                if (!FileManager.LIZLLL(directory)) {
                    FileManager.LJIIIIZZ(directory);
                    if (!FileManager.LIZLLL(directory)) {
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String strStringPlus = Intrinsics.stringPlus("Cache directory error", directory);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("DiskLruCache", strStringPlus, null);
                    }
                }
                C2315371FdM c2315371FdMLIZ2 = new C2315371FdM(directory).LIZ("journal.bkp");
                if (c2315371FdMLIZ2 != null && FileManager.LIZJ(c2315371FdMLIZ2) && (c2315371FdMLIZ = new C2315371FdM(directory).LIZ("journal")) != null && FileManager.LIZJ(c2315371FdMLIZ)) {
                    if (FileManager.LIZJ(c2315371FdMLIZ)) {
                        FileManager.LJIILIIL(c2315371FdMLIZ2);
                    } else {
                        Regex regex = C2315251FdA.LJIJJLI;
                        LIZIZ(c2315371FdMLIZ2, c2315371FdMLIZ, false);
                    }
                }
                C2315251FdA c2315251FdA = new C2315251FdA(directory, i, i2, j, interfaceC2316331Feu, z, z2, z3);
                if (FileManager.LIZJ(c2315251FdA.LJIIIIZZ)) {
                    try {
                        if (C2315251FdA.LJJI) {
                            c2315741Fdx = c2315251FdA.LJIILJJIL;
                            c2315741Fdx.LIZ();
                            try {
                                c2315251FdA.LJIILL();
                                c2315741Fdx.LIZIZ();
                            } finally {
                            }
                        } else {
                            c2315251FdA.LJIILL();
                        }
                        if (C2315251FdA.LJJI) {
                            c2315741Fdx = c2315251FdA.LJIILJJIL;
                            c2315741Fdx.LIZ();
                            try {
                                c2315251FdA.LJIILIIL();
                                c2315741Fdx.LIZIZ();
                            } finally {
                            }
                        } else {
                            c2315251FdA.LJIILIIL();
                        }
                        c2315251FdA.LJIILL.LIZ = Boolean.TRUE;
                        return c2315251FdA;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.dis3.DiskLruCache$Companion", "op", "java/lang/Exception", ProfileManager.VERSION);
                        C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                        String str = "DiskLruCache " + directory + " is corrupt: " + ((Object) e.getMessage()) + ", removing";
                        c2318031Fhe2.getClass();
                        C2318031Fhe.LIZIZ("DiskLruCache", str, null);
                        c2315251FdA.LJ();
                    }
                }
                FileManager.LIZ.getClass();
                FileManager.LJIIIIZZ(directory);
                C2315251FdA c2315251FdA2 = new C2315251FdA(directory, i, i2, j, interfaceC2316331Feu, z, z2, z3);
                c2315251FdA2.LJIIZILJ();
                return c2315251FdA2;
            }
            throw new IllegalArgumentException("valueCount <= 0");
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }
}
