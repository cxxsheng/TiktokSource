package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.diff.core.SoLoadException;
import com.bytedance.diff.core.algorithms.WPPatchAlgorithm;
import com.bytedance.diff.core.exception.DiffFileParseException;
import com.bytedance.diff.core.exception.MagicNotMatchException;
import com.bytedance.diff.core.exception.PackageSignatureException;
import com.bytedance.diff.core.exception.PackageVerifyException;
import com.bytedance.diff.core.exception.UnknownAlgorithmException;
import com.bytedance.diff.core.exception.VersionNotSupportException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.12Hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19773212Hv {
    public File LIZ;
    public final C19773312Hw LIZIZ;
    public final File LIZJ;
    public final C12I5 LIZLLL;
    public File LJFF;
    public C12I1 LJ = C12I1.LIZ;
    public final Set<File> LJI = new HashSet();
    public final C1756980viH LJII = new C1756980viH();

    public final void LIZJ() throws NoSuchAlgorithmException, IOException {
        C0HGE c0hge = this.LIZIZ.LIZLLL;
        C0HGE c0hgeLIZ = C0HGD.LIZ(c0hge.LIZJ).LIZ(this.LIZJ);
        if (c0hge.equals(c0hgeLIZ)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify new package failed \ncontrol value: ");
        sb.append(c0hge);
        sb.append("\ncalculated value: ");
        sb.append(c0hgeLIZ);
        throw new PackageVerifyException(1005, StringBuilderCache.release(sb));
    }

    public final void LIZLLL() throws NoSuchAlgorithmException, IOException {
        C0HGE c0hgeLIZ;
        C0HGE c0hge = this.LIZIZ.LIZJ;
        C0HGC c0hgcLIZ = C0HGD.LIZ(c0hge.LIZJ);
        C12I4 c12i4 = this.LIZLLL.LIZ;
        if (c12i4.LIZ) {
            byte[] bArr = c12i4.LIZIZ;
            if (bArr != null) {
                String strLIZ = C0HGB.LIZ(bArr);
                c0hgeLIZ = new C0HGE(strLIZ.length(), 1, bArr.length, strLIZ);
            } else {
                throw new IllegalStateException("Failed to generate old pkg verify info, set clear signature option, but cleared signature bytes is null");
            }
        } else {
            c0hgeLIZ = c0hgcLIZ.LIZ(this.LIZ);
        }
        if (c0hge.equals(c0hgeLIZ)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify old package failed \ncontrol value: ");
        sb.append(c0hge);
        sb.append("\ncalculated value: ");
        sb.append(c0hgeLIZ);
        throw new PackageVerifyException(1003, StringBuilderCache.release(sb));
    }

    public final void LIZIZ() throws IOException {
        File fileCreateTempFile;
        C12I4 c12i4 = this.LIZLLL.LIZ;
        if (c12i4.LIZ) {
            this.LJII.LIZ("step_before");
            File file = this.LIZ;
            try {
                File file2 = this.LJFF;
                if (file2 == null) {
                    fileCreateTempFile = File.createTempFile("sign-delete", "");
                } else {
                    C0LY3.LIZIZ(file2);
                    fileCreateTempFile = File.createTempFile("sign-delete", "", file2);
                }
                try {
                    C12I9 c12i9 = new C12I9(file);
                    try {
                        c12i4.LIZIZ = c12i9.LIZ(fileCreateTempFile);
                        this.LJ.i(String.format("redirect old file to %s after deleting signature", fileCreateTempFile));
                        ((HashSet) this.LJI).add(fileCreateTempFile);
                        this.LIZ = fileCreateTempFile;
                        this.LJII.LIZ("step_after");
                    } catch (Throwable th) {
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.diff.co.DiffFilePatcher", "deleteOldPkgSignature", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.diff.co.DiffFilePatcher", "deleteOldPkgSignature", "java/lang/Throwable", ProfileManager.VERSION);
                                    th.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } finally {
                            c12i9.close();
                        }
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.diff.co.DiffFilePatcher", "deleteOldPkgSignature", "java/io/IOException", ProfileManager.VERSION);
                    throw new PackageSignatureException("Failed to delete old pkg signature", e);
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.diff.co.DiffFilePatcher", "deleteOldPkgSignature", "java/io/IOException", ProfileManager.VERSION);
                throw new PackageSignatureException("Failed to create temp file for deleting old pkg signature", e2);
            }
        }
    }

    public final void LIZ(C19773012Ht c19773012Ht) {
        try {
            LIZIZ();
            LIZLLL();
            int i = this.LIZIZ.LJ;
            c19773012Ht.getClass();
            if (i >= 65536 && i <= 65536) {
                new WPPatchAlgorithm() { // from class: X.12Hz
                    static {
                        if (C12I3.LIZIZ == null) {
                            synchronized (C12I3.class) {
                                if (C12I3.LIZIZ == null) {
                                    C12I3.LIZIZ = new C12I3();
                                }
                            }
                        }
                        C12I3 c12i3 = C12I3.LIZIZ;
                        if (!c12i3.LIZ.containsKey("wppatch")) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("wppatch");
                                c12i3.LIZ.put("wppatch", Boolean.TRUE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.diff.co.SoLoader", "loint1", "java/lang/Throwable", ProfileManager.VERSION);
                                throw new SoLoadException("Failed to load wppatch", th);
                            }
                        }
                    }
                }.LIZ(this.LIZ, this.LIZIZ, this.LIZJ);
                LIZJ();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown algorithm ");
                sb.append(Integer.toHexString(i));
                throw new UnknownAlgorithmException(StringBuilderCache.release(sb));
            }
        } finally {
            Iterator it = ((HashSet) this.LJI).iterator();
            while (it.hasNext()) {
                C0LY3.LIZ((File) it.next());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.12Hx] */
    public C19773212Hv(File file, final File file2, File file3) {
        if (file.exists()) {
            if (file2.exists()) {
                this.LIZ = file;
                ?? r3 = new Closeable(file2) { // from class: X.12Hx
                    public final C19773512Hy a;
                    public final int b;
                    public final int c;
                    public final int d;
                    public C778590UZi e;
                    public final File f;

                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        this.a.close();
                    }

                    public final C19773312Hw LIZ() throws IOException {
                        C0HGE c0hgeLIZIZ = LIZIZ(this.a.LIZIZ(20L));
                        C0HGE c0hgeLIZIZ2 = LIZIZ(this.a.LIZIZ(24L));
                        this.a.position(this.a.LIZIZ(28L));
                        this.a.LIZ();
                        int i = this.a.a.readInt();
                        C19773512Hy c19773512Hy = this.a;
                        c19773512Hy.getClass();
                        byte[] bArr = new byte[i];
                        c19773512Hy.a.readFully(bArr, 0, i);
                        JSONObject jSONObject = new JSONObject(new String(bArr, StandardCharsets.UTF_8));
                        this.a.position(this.a.LIZIZ(60L));
                        this.a.LIZ();
                        this.e = new C778590UZi(this.a.a.readLong(), (int) this.a.a.getFilePointer());
                        C19773312Hw c19773312Hw = new C19773312Hw();
                        c19773312Hw.LIZ = this.b;
                        c19773312Hw.LIZIZ = this.c;
                        c19773312Hw.LJ = this.d;
                        c19773312Hw.LIZJ = c0hgeLIZIZ;
                        c19773312Hw.LIZLLL = c0hgeLIZIZ2;
                        c19773312Hw.LJFF = jSONObject;
                        c19773312Hw.LJI = this.e;
                        c19773312Hw.LJII = this.f;
                        return c19773312Hw;
                    }

                    public final C0HGE LIZIZ(int i) throws IOException {
                        this.a.position(i);
                        this.a.LIZ();
                        int i2 = this.a.a.readInt();
                        int i3 = this.a.a.readInt();
                        long j = this.a.a.readLong();
                        C19773512Hy c19773512Hy = this.a;
                        c19773512Hy.getClass();
                        byte[] bArr = new byte[i3];
                        c19773512Hy.a.readFully(bArr, 0, i3);
                        return new C0HGE(i3, i2, j, new String(bArr, StandardCharsets.UTF_8));
                    }

                    {
                        this.f = file2;
                        C19773512Hy c19773512Hy = new C19773512Hy(file2);
                        this.a = c19773512Hy;
                        try {
                            c19773512Hy.a.readByte();
                            c19773512Hy.position(0L);
                            char[] cArr = new char[4];
                            int i = 0;
                            int i2 = 0;
                            do {
                                cArr[i2] = (char) this.a.a.readByte();
                                i2++;
                            } while (i2 < 4);
                            byte[] bArr = C12I7.LIZ;
                            int i3 = 0;
                            do {
                                int i4 = i3 + 1;
                                if (cArr[i3] == bArr[i]) {
                                    i++;
                                    i3 = i4;
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("the magic does not match, the read is ");
                                    sb.append(new String(cArr));
                                    throw new MagicNotMatchException(StringBuilderCache.release(sb));
                                }
                            } while (i < 4);
                            this.b = this.a.LIZIZ(4L);
                            this.a.position(8L);
                            int i5 = this.a.a.readInt();
                            if (i5 <= 1) {
                                this.c = i5;
                                this.d = this.a.LIZIZ(16L);
                                return;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("the supported minSdkVersion is ");
                            sb2.append(i5);
                            sb2.append(", but sdk version is ");
                            sb2.append(1);
                            throw new VersionNotSupportException(StringBuilderCache.release(sb2));
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.diff.co.DiffFileParser", "parseMagic", "java/io/IOException", ProfileManager.VERSION);
                            throw new DiffFileParseException("Failed to parse magic, diff file is empty", e);
                        }
                    }
                };
                try {
                    C19773312Hw c19773312HwLIZ = r3.LIZ();
                    this.LIZIZ = c19773312HwLIZ;
                    r3.close();
                    this.LIZJ = file3;
                    JSONObject jSONObject = c19773312HwLIZ.LJFF;
                    C12I5 c12i5 = new C12I5(new C12I4());
                    C12I4 c12i4 = c12i5.LIZ;
                    c12i4.getClass();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("oldPkgOption");
                    if (jSONObjectOptJSONObject != null) {
                        c12i4.LIZ = jSONObjectOptJSONObject.optBoolean("isClearSignature", false);
                    }
                    this.LIZLLL = c12i5;
                    return;
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.diff.co.DiffFilePatcher", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.diff.co.DiffFilePatcher", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                                th.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } finally {
                        r3.close();
                    }
                }
            }
            throw new IllegalArgumentException("diff file not exists " + file2);
        }
        throw new IllegalArgumentException("old file not exists " + file);
    }
}
