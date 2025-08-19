package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttapkdiffpatch.SoLoadUtils;
import com.ss.android.ttapkdiffpatch.hdiffpatch.HPatch;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.19wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21744819wh implements InterfaceC21744119wa, InterfaceC21745019wj {
    public static boolean LIZLLL;
    public final SoLoadUtils LIZ;
    public final long LIZIZ = 67108864;
    public final long LIZJ;

    public C21744819wh(SoLoadUtils soLoadUtils, long j) {
        this.LIZ = soLoadUtils;
        this.LIZJ = j;
    }

    public static void LJ(File file, List list) throws IOException {
        InputStream inputStreamLIZJ;
        InputStream inputStream = null;
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC21746619wz abstractC21746619wz = (AbstractC21746619wz) it.next();
                if (abstractC21746619wz != null) {
                    try {
                        inputStreamLIZJ = abstractC21746619wz.LIZJ();
                        try {
                            AbstractC21747619x9.LIZ(inputStreamLIZJ, bufferedOutputStream);
                        } catch (Throwable th) {
                            th = th;
                            inputStream = inputStreamLIZJ;
                            C21744919wi.LIZ(inputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    inputStreamLIZJ = null;
                }
                C21744919wi.LIZ(inputStreamLIZJ);
            }
        } finally {
            bufferedOutputStream.flush();
            C21744919wi.LIZ(bufferedOutputStream);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.File LIZLLL(java.util.List<X.AbstractC21746619wz> r11, java.io.InputStream r12) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "hpatch"
            java.lang.String r5 = "c.s.a.ttapkdiffpatch.diffapplier.HDiffPatchApplier"
            com.ss.android.ttapkdiffpatch.SoLoadUtils r1 = r10.LIZ     // Catch: com.ss.android.ttapkdiffpatch.applier.ApplyPatchFailException -> Le
            com.ss.android.ttapkdiffpatch.SoLoadUtils$SharedObject r0 = com.ss.android.ttapkdiffpatch.SoLoadUtils.SharedObject.hpatchz     // Catch: com.ss.android.ttapkdiffpatch.applier.ApplyPatchFailException -> Le
            r1.LIZ(r0)     // Catch: com.ss.android.ttapkdiffpatch.applier.ApplyPatchFailException -> Le
            goto L17
        Le:
            r1 = move-exception
            java.lang.String r0 = "com/ss/android/ttapkdiffpatch/applier/ApplyPatchFailException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L17:
            X.19xK r4 = X.C21748719xK.LIZIZ()
            r9 = 0
            java.lang.String r0 = "hdiffPatchFile"
            java.io.File r3 = X.C21744619wf.LIZ(r0)     // Catch: java.lang.Throwable -> L73
            java.io.BufferedOutputStream r8 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L66
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L66
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L66
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L66
            r0 = 32768(0x8000, float:4.5918E-41)
            byte[] r2 = new byte[r0]     // Catch: java.lang.Throwable -> L63
        L31:
            int r1 = r12.read(r2)     // Catch: java.lang.Throwable -> L63
            r0 = -1
            if (r1 == r0) goto L3d
            r0 = 0
            r8.write(r2, r0, r1)     // Catch: java.lang.Throwable -> L63
            goto L31
        L3d:
            r8.flush()     // Catch: java.lang.Throwable -> L70
            X.C1791980wcj.LIZ(r8)     // Catch: java.lang.Throwable -> L70
            java.io.File r9 = r10.LIZJ(r11, r3, r4)     // Catch: java.lang.Throwable -> L48
            goto L51
        L48:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)     // Catch: java.lang.Throwable -> L70
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L70
        L51:
            if (r9 == 0) goto L59
            boolean r0 = r9.exists()     // Catch: java.lang.Throwable -> L70
            if (r0 != 0) goto L5d
        L59:
            java.io.File r9 = r10.LIZIZ(r11, r3, r4)     // Catch: java.lang.Throwable -> L70
        L5d:
            if (r3 == 0) goto L62
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r3)
        L62:
            return r9
        L63:
            r0 = move-exception
            r9 = r8
            goto L67
        L66:
            r0 = move-exception
        L67:
            if (r9 == 0) goto L6f
            r9.flush()     // Catch: java.lang.Throwable -> L70
            X.C1791980wcj.LIZ(r9)     // Catch: java.lang.Throwable -> L70
        L6f:
            throw r0     // Catch: java.lang.Throwable -> L70
        L70:
            r0 = move-exception
            r9 = r3
            goto L74
        L73:
            r0 = move-exception
        L74:
            if (r9 == 0) goto L79
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r9)
        L79:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21744819wh.LIZLLL(java.util.List, java.io.InputStream):java.io.File");
    }

    public final File LIZIZ(List<AbstractC21746619wz> list, File file, C21748719xK c21748719xK) {
        File fileLIZ = null;
        try {
            fileLIZ = C21744619wf.LIZ("hdiffOldFile");
            File fileLIZ2 = C21744619wf.LIZ("hdiffNewFile");
            LJ(fileLIZ, list);
            int iHpatch = HPatch.hpatch(fileLIZ.getPath(), file.getPath(), fileLIZ2.getPath(), this.LIZIZ);
            if (iHpatch == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return fileLIZ2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hpatch return non zero ");
            sb.append(iHpatch);
            throw new RuntimeException(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            if (fileLIZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
            }
            if (file != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final File LIZJ(List<AbstractC21746619wz> list, File file, C21748719xK c21748719xK) throws Throwable {
        long jLIZIZ = 0;
        MappedByteBuffer[] mappedByteBufferArr = null;
        if (this.LIZJ > 0) {
            for (AbstractC21746619wz abstractC21746619wz : list) {
                if (abstractC21746619wz != null) {
                    jLIZIZ += abstractC21746619wz.LIZIZ();
                }
            }
            if (this.LIZJ < jLIZIZ) {
                return null;
            }
        }
        File fileLIZ = C21744619wf.LIZ("hdiffNewFile");
        int i = 0;
        try {
            int size = list.size();
            ByteBuffer[] byteBufferArr = new ByteBuffer[size];
            try {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ByteBuffer byteBufferLIZ = list.get(i2).LIZ();
                    if (byteBufferLIZ != null) {
                        byteBufferArr[i2] = byteBufferLIZ;
                    } else {
                        if (C21744719wg.LIZ) {
                            while (i < size) {
                                Object[] objArr = byteBufferArr[i];
                                if ((objArr instanceof MappedByteBuffer) && C21744719wg.LIZ()) {
                                    try {
                                        C21744719wg.LIZIZ((MappedByteBuffer) objArr);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.ttapkdiffpatch.diffapplier.HDiffPatchApplier", "hdiffpatchByMMAP", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                                i++;
                            }
                        }
                        return null;
                    }
                }
                int iHpatch = HPatch.hpatch(byteBufferArr, file.getPath(), fileLIZ.getPath(), this.LIZIZ);
                if (iHpatch == 0) {
                    if (C21744719wg.LIZ) {
                        while (i < size) {
                            Object[] objArr2 = byteBufferArr[i];
                            if ((objArr2 instanceof MappedByteBuffer) && C21744719wg.LIZ()) {
                                try {
                                    C21744719wg.LIZIZ((MappedByteBuffer) objArr2);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.ttapkdiffpatch.diffapplier.HDiffPatchApplier", "hdiffpatchByMMAP", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            i++;
                        }
                    }
                    return fileLIZ;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hpatch return non zero");
                sb.append(iHpatch);
                throw new RuntimeException(StringBuilderCache.release(sb));
            } catch (Throwable th3) {
                th = th3;
                mappedByteBufferArr = byteBufferArr;
                if (C21744719wg.LIZ && mappedByteBufferArr != null) {
                    int length = mappedByteBufferArr.length;
                    while (i < length) {
                        MappedByteBuffer mappedByteBuffer = mappedByteBufferArr[i];
                        if ((mappedByteBuffer instanceof MappedByteBuffer) && C21744719wg.LIZ()) {
                            try {
                                C21744719wg.LIZIZ(mappedByteBuffer);
                            } catch (Throwable th4) {
                                CatcherTrace.reportThrowable(th4, "c.s.a.ttapkdiffpatch.diffapplier.HDiffPatchApplier", "hdiffpatchByMMAP", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        i++;
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    @Override // X.InterfaceC21744119wa
    public final int LIZ(String str, String str2, String str3, C21743819wX c21743819wX) {
        if (!LIZLLL) {
            this.LIZ.LIZ(SoLoadUtils.SharedObject.hpatchz);
            LIZLLL = true;
        }
        c21743819wX.getClass();
        return HPatch.hpatch(str, str2, str3, this.LIZIZ);
    }
}
