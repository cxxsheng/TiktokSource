package X;

import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.hotfix.common.event.Event;
import com.bytedance.hotfix.runtime.Options;
import com.bytedance.hotfix.runtime.PatchEventReporter;
import com.bytedance.hotfix.runtime.exception.PatchInstallException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.thanos.hdiff.HDifferHelper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.1G6V, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G6V {
    public static volatile C1G6V LJFF;
    public Application LIZ;
    public C0IH6 LIZIZ;
    public boolean LIZJ;
    public C2330991G6c LIZLLL;
    public final List<InterfaceC2330981G6b> LJ = new CopyOnWriteArrayList();

    public final void LIZ() {
        if (this.LIZJ) {
        } else {
            throw new IllegalStateException("has not initialized.");
        }
    }

    public static C1G6V LIZJ() {
        if (LJFF == null) {
            synchronized (C1G6V.class) {
                LJFF = new C1G6V();
            }
        }
        return LJFF;
    }

    public final int LIZIZ() throws IOException {
        int iLIZ;
        int i;
        LIZ();
        C0IH6 c0ih6 = this.LIZIZ;
        c0ih6.getClass();
        System.currentTimeMillis();
        if (!C459780Htl.LIZ) {
            int i2 = -1;
            if (c0ih6.LIZJ == -1) {
                try {
                    ZipFile zipFile = new ZipFile(new File(c0ih6.LIZ.getApplicationInfo().sourceDir));
                    Set<String> setLIZ = C0IH6.LIZ(zipFile);
                    zipFile.close();
                    HashSet hashSet = (HashSet) setLIZ;
                    if (!hashSet.contains("armeabi") && !hashSet.contains("armeabi-v7a") && !hashSet.contains("x86")) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    if (hashSet.contains("arm64-v8a") || hashSet.contains("x86_64")) {
                        i2 = i | 2;
                    } else {
                        i2 = i;
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.hot3.ru.par3.abi1", "parseHostApkAbiBits", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C2331081G6l.LIZJ("AbiHelper", "parse host abi failed. ", e);
                }
                c0ih6.LIZJ = i2;
            }
            iLIZ = c0ih6.LIZJ;
        } else {
            iLIZ = C459780Htl.LIZ(C459400Ht9.LJ());
        }
        System.currentTimeMillis();
        return iLIZ;
    }

    public final void LJFF(String str) {
        C2330991G6c c2330991G6c = this.LIZLLL;
        c2330991G6c.getClass();
        try {
            synchronized (c2330991G6c.LJIIIZ) {
                Iterator it = ((ArrayList) c2330991G6c.LJIIIZ).iterator();
                while (it.hasNext()) {
                    InterfaceC2330981G6b interfaceC2330981G6b = (InterfaceC2330981G6b) it.next();
                    if (interfaceC2330981G6b != null) {
                        interfaceC2330981G6b.LIZ();
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.hot3.ru.PatchManager", "onPatchInfoResponse", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.1FFH] */
    public final void LJI(C2331061G6j c2331061G6j) {
        String str;
        LIZ();
        C2330991G6c c2330991G6c = this.LIZLLL;
        if (c2330991G6c.LJIIJ) {
            c2331061G6j.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C2330971G6a.LIZ(c2331061G6j.LIZIZ));
            sb.append("_");
            sb.append(C2330971G6a.LIZ(c2331061G6j.LJ));
            sb.append("_");
            sb.append(C2330971G6a.LIZ(c2331061G6j.LIZLLL));
            sb.append("_");
            sb.append(C2330971G6a.LIZ(c2331061G6j.LIZJ));
            sb.append("_");
            boolean z = c2331061G6j.LJFF;
            String str2 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            sb.append(str);
            sb.append("_");
            if (!c2331061G6j.LJI) {
                str2 = "0";
            }
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            synchronized (C2330991G6c.LJIILIIL) {
                if (c2330991G6c.LJIIIIZZ.containsKey(strRelease)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("the patch update request already exist. ");
                    sb2.append(c2331061G6j.toString());
                    C2331081G6l.LIZLLL("PatchManager", StringBuilderCache.release(sb2));
                    return;
                }
                if (c2330991G6c.LIZIZ(c2331061G6j)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("the patch already updated.");
                    sb3.append(c2331061G6j.toString());
                    C2331081G6l.LIZLLL("PatchManager", StringBuilderCache.release(sb3));
                    return;
                }
                c2330991G6c.LJIIIIZZ.put(strRelease, c2331061G6j);
                long jCurrentTimeMillis = System.currentTimeMillis();
                C2331091G6m c2331091G6m = c2330991G6c.LIZ;
                c2331091G6m.getClass();
                if (c2331091G6m.LJ == null) {
                    c2331091G6m.LJ = new File(c2331091G6m.LIZIZ(), "install");
                }
                final File file = new File(c2331091G6m.LJ, c2331061G6j.LIZLLL);
                final Application application = c2330991G6c.LJ;
                final File file2 = c2331061G6j.LIZ;
                final Options options = c2330991G6c.LIZIZ;
                final C0IH6 c0ih6 = c2330991G6c.LJFF;
                final C2331091G6m c2331091G6m2 = c2330991G6c.LIZ;
                ?? r11 = new Object(application, file2, file, options, c0ih6, c2331091G6m2) { // from class: X.1FFH
                    public final File LIZ;
                    public final File LIZIZ;
                    public final C2331091G6m LIZJ;

                    public final void LIZ(C1FC7 c1fc7) {
                        C2331091G6m c2331091G6m3 = this.LIZJ;
                        File file3 = this.LIZIZ;
                        c2331091G6m3.getClass();
                        File file4 = new File(new File(file3, "c"), c1fc7.LIZJ);
                        try {
                            C444720HPf.LIZ(c1fc7.LIZLLL, file4);
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.hot3.ru.ins.PatchInstaller", "copySoLibrary", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            throw new PatchInstallException(String.format("copy so file %s to %s failed.", c1fc7.LIZJ, file4.getAbsolutePath()), e);
                        }
                    }

                    public final void LIZLLL(C1G6X c1g6x, PatchInstallException patchInstallException) {
                        C444720HPf.LIZIZ(this.LIZIZ);
                        c1g6x.LIZLLL.LJIIIIZZ.remove(c1g6x.LIZJ);
                        C2331051G6i c2331051G6iLIZIZ = c1g6x.LIZ.LIZIZ();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("install patch failed. ");
                        sb4.append(c2331051G6iLIZIZ.toString());
                        C2331081G6l.LIZJ("PatchManager", StringBuilderCache.release(sb4), patchInstallException);
                        long j = c1g6x.LIZIZ;
                        Event eventLIZ = PatchEventReporter.LIZ(c2331051G6iLIZIZ, 0);
                        eventLIZ.LIZLLL = j;
                        eventLIZ.LJII = patchInstallException;
                        eventLIZ.LJIIIIZZ();
                        long j2 = c1g6x.LIZIZ;
                        Event eventLIZLLL = PatchEventReporter.LIZLLL(c2331051G6iLIZIZ, 0);
                        eventLIZLLL.LIZLLL = j2;
                        eventLIZLLL.LJII = patchInstallException;
                        eventLIZLLL.LJIIIIZZ();
                    }

                    public final void LIZIZ(C1FC7 c1fc7, ZipFile zipFile, ZipEntry zipEntry) throws Throwable {
                        C2331091G6m c2331091G6m3 = this.LIZJ;
                        File file3 = this.LIZIZ;
                        String name = zipEntry.getName();
                        c2331091G6m3.getClass();
                        File file4 = new File(new File(file3, "source"), name);
                        try {
                            C444720HPf.LJFF(file4, zipFile.getInputStream(zipEntry));
                            C2331091G6m c2331091G6m4 = this.LIZJ;
                            File file5 = this.LIZIZ;
                            c2331091G6m4.getClass();
                            File file6 = new File(new File(file5, "c"), c1fc7.LIZJ);
                            C444720HPf.LIZIZ(file6);
                            C444720HPf.LIZLLL(file6);
                            if (HDifferHelper.LIZ(file4.getAbsolutePath(), c1fc7.LIZLLL.getAbsolutePath(), file6.getAbsolutePath()) == 0) {
                            } else {
                                throw new PatchInstallException(String.format("patch source so %s and diff so %s failed.", file4.getAbsolutePath(), c1fc7.LIZLLL.getAbsolutePath()));
                            }
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.hot3.ru.ins.PatchInstaller", "hPatchSoLibrary", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            throw new PatchInstallException(String.format("write source %s so file failed. ", zipEntry.getName()), e);
                        }
                    }

                    public final void LIZJ(Application application2, C1FEN c1fen, Options options2) throws Throwable {
                        C1FC7 c1fc7LIZ;
                        if (!options2.enableSoFix) {
                            C2331081G6l.LJ("PatchInstaller", "haven't enable so fix feature, install so libraries skipped.");
                            return;
                        }
                        if (!(!((HashMap) c1fen.LJI).isEmpty())) {
                            C2331081G6l.LIZLLL("PatchInstaller", String.format("patch %s don't have any so libraries, install so libraries skipped.", this.LIZ.getName()));
                            return;
                        }
                        C1FC4 c1fc4 = (C1FC4) ((HashMap) c1fen.LJI).get(c1fen.LIZJ.LIZIZ());
                        if (c1fc4 != null && ((ArrayList) c1fc4.LIZ).size() != 0) {
                            if (!C444720HPf.LJ(c1fen.LJ)) {
                                C2331081G6l.LJ("PatchInstaller", "so-info.txt not exit, install so libraries failed.");
                                return;
                            }
                            try {
                                ZipFile zipFile = new ZipFile(new File(application2.getApplicationInfo().sourceDir));
                                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                                while (enumerationEntries.hasMoreElements()) {
                                    final ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                                    if (!zipEntryNextElement.getName().contains("..") && zipEntryNextElement.getName().endsWith(".so") && (c1fc7LIZ = c1fc4.LIZ(new C1FC3<C1FC7>() { // from class: X.1FC6
                                        @Override // X.C1FC3
                                        public final boolean apply(C1FC7 c1fc7) {
                                            return TextUtils.equals(zipEntryNextElement.getName(), c1fc7.LIZJ);
                                        }
                                    })) != null) {
                                        if (c1fc7LIZ.LJ) {
                                            LIZIZ(c1fc7LIZ, zipFile, zipEntryNextElement);
                                        } else {
                                            LIZ(c1fc7LIZ);
                                        }
                                    }
                                }
                                zipFile.close();
                                return;
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.hot3.ru.ins.PatchInstaller", "maybeInstallSoLibraries", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                throw new PatchInstallException("install so libraries failed.", e);
                            }
                        }
                        C2331081G6l.LJ("PatchInstaller", String.format("target abi %s so list is empty, install so libraries failed.", c1fen.LIZJ.LIZIZ()));
                    }

                    {
                        this.LIZ = file2;
                        this.LIZIZ = file;
                        this.LIZJ = c2331091G6m2;
                    }
                };
                C1G6X c1g6x = new C1G6X(c2330991G6c, c2331061G6j, jCurrentTimeMillis, strRelease);
                try {
                    if (!C444720HPf.LJ(file2)) {
                        C2331081G6l.LJ("PatchInstaller", String.format("patch file %s not exists. install skipped.", file2.getAbsolutePath()));
                        r11.LIZLLL(c1g6x, new PatchInstallException(String.format("patch file %s not exists. install skipped.", file2.getAbsolutePath())));
                        return;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("start install ");
                    sb4.append(file2.getName());
                    C2331081G6l.LIZLLL("PatchInstaller", StringBuilderCache.release(sb4));
                    if (!C445630HSs.LIZ(application, file2)) {
                        r11.LIZLLL(c1g6x, new PatchInstallException("patch's signature is illegal.", 1));
                        return;
                    }
                    C444720HPf.LIZIZ(file);
                    C1FEN c1fen = new C1FEN(file2, c0ih6, file, options);
                    c1fen.LIZIZ();
                    r11.LIZJ(application, c1fen, options);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("install ");
                    sb5.append(file2.getName());
                    sb5.append(" success, cost %s milliseconds");
                    C2331081G6l.LIZLLL("PatchInstaller", String.format(StringBuilderCache.release(sb5), String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2)));
                    C1G6W c1g6w = new C1G6W();
                    c1g6w.LIZ = file;
                    if (C444720HPf.LJ(c1fen.LJFF)) {
                        c1g6w.LIZIZ = true;
                        c1g6w.LIZJ = c1fen.LJFF;
                    }
                    if (!((HashMap) c1fen.LJI).isEmpty()) {
                        c1g6w.LIZLLL = true;
                        c1g6w.LJ = c1fen.LJ;
                    }
                    c1g6x.LIZ(c1g6w);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.hot3.ru.ins.PatchInstaller", "ins2", "java/lang/Throwable", ProfileManager.VERSION);
                    C2331081G6l.LIZJ("PatchInstaller", "", th);
                    r11.LIZLLL(c1g6x, new PatchInstallException("install failed. ", th));
                }
            }
        }
    }

    public final void LJ(int i, String str) {
        C2330991G6c c2330991G6c = this.LIZLLL;
        c2330991G6c.getClass();
        try {
            synchronized (c2330991G6c.LJIIIZ) {
                Iterator it = ((ArrayList) c2330991G6c.LJIIIZ).iterator();
                while (it.hasNext()) {
                    InterfaceC2330981G6b interfaceC2330981G6b = (InterfaceC2330981G6b) it.next();
                    if (interfaceC2330981G6b != null) {
                        interfaceC2330981G6b.LIZIZ();
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.hot3.ru.PatchManager", "onPatchDownloadResult", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZLLL(Application application, Options options, String str, boolean z) {
        String str2;
        if (this.LIZJ) {
            return;
        }
        this.LIZ = application;
        this.LIZIZ = new C0IH6(application);
        this.LIZLLL = new C2330991G6c(this.LIZ, new C2331091G6m(application), options, this.LIZIZ, str, z);
        if (!((CopyOnWriteArrayList) this.LJ).isEmpty()) {
            Iterator it = ((CopyOnWriteArrayList) this.LJ).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C2330991G6c c2330991G6c = this.LIZLLL;
                synchronized (c2330991G6c.LJIIIZ) {
                    ((ArrayList) c2330991G6c.LJIIIZ).add(next);
                }
            }
            ((CopyOnWriteArrayList) this.LJ).clear();
        }
        C2330991G6c c2330991G6c2 = this.LIZLLL;
        String strLIZ = c2330991G6c2.LIZLLL.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init in ");
        if (c2330991G6c2.LJIIJ) {
            str2 = "main";
        } else {
            str2 = "sub";
        }
        sb.append(str2);
        sb.append(" process, current host app version is ");
        sb.append(c2330991G6c2.LJIIL);
        StringBuilderCache.release(sb);
        if (!TextUtils.isEmpty(strLIZ) && !TextUtils.equals(c2330991G6c2.LJIIL, strLIZ)) {
            c2330991G6c2.LIZLLL.LIZ = c2330991G6c2.LJIIL;
            c2330991G6c2.LIZ(false);
        } else {
            if (TextUtils.isEmpty(c2330991G6c2.LIZLLL.LIZ())) {
                c2330991G6c2.LIZLLL.LIZ = c2330991G6c2.LJIIL;
            }
            c2330991G6c2.LIZLLL(false);
        }
        this.LIZJ = true;
    }
}
