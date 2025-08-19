package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ldI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1369490ldI implements InterfaceC1368480lbf {
    public final InterfaceC1368570lbo LIZ;
    public InterfaceC1369510ldK LIZIZ;

    @Override // X.InterfaceC1368570lbo
    public final String LIZIZ(int i) {
        return this.LIZ.LIZIZ(i);
    }

    @Override // X.InterfaceC1368570lbo
    public final String LIZLLL(int i) {
        return this.LIZ.LIZLLL(i);
    }

    @Override // X.InterfaceC1368480lbf
    public final void LJ(InterfaceC1369510ldK observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZIZ = observer;
    }

    @Override // X.InterfaceC1368570lbo
    public final String LJFF(int i) {
        return this.LIZ.LJFF(i);
    }

    public C1369490ldI(C1368460lbd filterFileLayout) {
        Intrinsics.checkNotNullParameter(filterFileLayout, "filterFileLayout");
        this.LIZ = filterFileLayout;
    }

    @Override // X.InterfaceC1368480lbf
    public boolean LJI(C1368780lc9 filterMeta) {
        Intrinsics.checkNotNullParameter(filterMeta, "filterMeta");
        return LJII(filterMeta.LIZ);
    }

    @Override // X.InterfaceC1368480lbf
    public final boolean LIZ(int i) {
        if (LJII(i)) {
            return true;
        }
        String strLIZIZ = LIZIZ(i);
        File file = new File(strLIZIZ);
        File file2 = new File(LJFF(i), LIZLLL(i));
        try {
            try {
                FileUtils.LJII(strLIZIZ, false);
                FileUtils.LJIIZILJ(file);
                C0HQ2.LIZLLL(file2, file);
                InterfaceC1369510ldK interfaceC1369510ldK = this.LIZIZ;
                if (interfaceC1369510ldK != null) {
                    interfaceC1369510ldK.LIZ(file2);
                }
                return true;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.rep.in.mai.def26", "unzfil", "java/io/IOException", ProfileManager.VERSION);
                InterfaceC1369510ldK interfaceC1369510ldK2 = this.LIZIZ;
                if (interfaceC1369510ldK2 != null) {
                    interfaceC1369510ldK2.LIZIZ(i, file2, e);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                return false;
            }
        } finally {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
    }

    @Override // X.InterfaceC1368480lbf
    public final C1368280lbL LIZJ(int i) {
        File[] fileArrListFiles;
        String filterDir = LIZIZ(i);
        Intrinsics.checkNotNullParameter(filterDir, "filterDir");
        File file = new File(filterDir);
        String absolutePath = "";
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2 != null && file2.isDirectory()) {
                    String name = file2.getName();
                    File[] fileArrListFiles2 = file2.listFiles();
                    if (fileArrListFiles2 != null) {
                        int length = fileArrListFiles2.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                break;
                            }
                            File file3 = fileArrListFiles2[i2];
                            if (file3 != null) {
                                if (file3.isFile()) {
                                    String name2 = file3.getName();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(name);
                                    sb.append(".png");
                                    if (Intrinsics.areEqual(name2, StringBuilderCache.release(sb))) {
                                        absolutePath = file3.getAbsolutePath();
                                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                        break;
                                    }
                                }
                                if (file3.isDirectory()) {
                                    name = file3.getName();
                                    File[] fileArrListFiles3 = file3.listFiles();
                                    if (fileArrListFiles3 != null) {
                                        int length2 = fileArrListFiles3.length;
                                        int i3 = 0;
                                        while (true) {
                                            if (i3 >= length2) {
                                                break;
                                            }
                                            File file4 = fileArrListFiles3[i3];
                                            if (file4 != null && file4.isFile()) {
                                                String name3 = file4.getName();
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append(name);
                                                sb2.append(".png");
                                                if (Intrinsics.areEqual(name3, StringBuilderCache.release(sb2))) {
                                                    absolutePath = file4.getAbsolutePath();
                                                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                                    break;
                                                }
                                            }
                                            i3++;
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                }
            }
        }
        return new C1368280lbL(absolutePath, filterDir);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJII(int r11) {
        /*
            r10 = this;
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r10.LIZIZ(r11)
            r1.<init>(r0)
            boolean r0 = r1.exists()
            r5 = 0
            if (r0 == 0) goto La4
            boolean r0 = r1.isDirectory()
            if (r0 == 0) goto La4
            java.io.File[] r4 = r1.listFiles()
            if (r4 != 0) goto L1d
            return r5
        L1d:
            int r3 = r4.length
            r9 = 0
        L1f:
            if (r5 >= r3) goto La3
            r8 = r4[r5]
            boolean r0 = r8.isDirectory()
            if (r0 == 0) goto L9f
            java.lang.String r7 = r8.getName()
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r8.getAbsolutePath()
            r1.append(r0)
            java.lang.String r6 = java.io.File.separator
            r1.append(r6)
            r1.append(r7)
            java.lang.String r0 = ".png"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            boolean r0 = r2.exists()
            if (r0 != 0) goto L9e
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r8.getAbsolutePath()
            r1.append(r0)
            r1.append(r6)
            r1.append(r7)
            java.lang.String r0 = ".jpg"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            boolean r0 = r2.exists()
            if (r0 != 0) goto L9e
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r8.getAbsolutePath()
            r1.append(r0)
            r1.append(r6)
            r1.append(r7)
            java.lang.String r0 = ".JPG"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            boolean r0 = r2.exists()
            if (r0 == 0) goto L9f
        L9e:
            r9 = 1
        L9f:
            int r5 = r5 + 1
            goto L1f
        La3:
            return r9
        La4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1369490ldI.LJII(int):boolean");
    }
}
