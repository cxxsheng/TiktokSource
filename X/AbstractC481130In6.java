package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0In6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC481130In6 {
    public final String LIZ;
    public final String LIZIZ;
    public File LIZJ;
    public File LIZLLL;
    public File LJ;
    public File LJFF;
    public File[] LJI;
    public File LJII;
    public File LJIIIIZZ;
    public File LJIIIZ;
    public File LJIIJ;
    public final String LJIIJJI;
    public final GameEngineVersion LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;

    public abstract List<C481020Imv> LIZ();

    public abstract void LIZIZ(String str);

    public abstract void LIZJ();

    public abstract void LJII();

    public abstract List<C481020Imv> LJIILL();

    public abstract List<C481020Imv> LJIIZILJ();

    public abstract List<C481020Imv> LJIJ();

    public abstract void LJIJI();

    public abstract List<C481020Imv> LJIJJ();

    public abstract long LJIJJLI();

    public abstract List<C481020Imv> LJIL();

    public final File[] LJIILJJIL() {
        File[] fileArr = this.LJI;
        if (fileArr != null) {
            return fileArr;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLibraryDir");
        return null;
    }

    public final void LJIIIIZZ() {
        BdpLogger.d(this.LJIILJJIL, "deleteCacheFolders");
        LJI(LIZ());
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            LJ((C481020Imv) it.next());
        }
    }

    public final void LJIIIZ() {
        BdpLogger.d(this.LJIILJJIL, "deleteHdResFolder");
        LJI(LJIILL());
        Iterator<T> it = LJIILL().iterator();
        while (it.hasNext()) {
            LJ((C481020Imv) it.next());
        }
    }

    public final void LJIIJ() {
        BdpLogger.d(this.LJIILJJIL, "deleteTempFolders");
        LJI(LJIJJ());
        Iterator<T> it = LJIJJ().iterator();
        while (it.hasNext()) {
            LJ((C481020Imv) it.next());
        }
    }

    public final void LJIIJJI() {
        BdpLogger.d(this.LJIILJJIL, "deleteUserdataFolders");
        LJI(LJIL());
        Iterator<T> it = LJIL().iterator();
        while (it.hasNext()) {
            LJ((C481020Imv) it.next());
        }
    }

    public static long LJIIL(File path) {
        long length;
        Intrinsics.checkNotNullParameter(path, "path");
        long j = 0;
        if (!path.exists()) {
            return 0L;
        }
        if (path.isDirectory()) {
            File[] fileArrListFiles = path.listFiles();
            if (fileArrListFiles == null) {
                return 0L;
            }
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    length = LJIIL(file);
                } else {
                    length = file.length();
                }
                j += length;
            }
            return j;
        }
        return path.length();
    }

    public final void LJ(C481020Imv folderInfo) {
        Intrinsics.checkNotNullParameter(folderInfo, "folderInfo");
        File file = folderInfo.LIZ;
        if (file == null || file.exists()) {
            return;
        }
        try {
            LIZLLL(file);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.gam65.iga", "del4emppar4fol2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.LJIILJJIL, e);
        }
    }

    public static void LIZLLL(File file) {
        String[] list;
        File[] fileArrListFiles;
        if (!file.exists()) {
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && parentFile != null && (list = parentFile.list()) != null && list.length != 0) {
            if (parentFile != null && (fileArrListFiles = parentFile.listFiles()) != null && fileArrListFiles.length != 0 && fileArrListFiles.length == 1) {
                String name = fileArrListFiles[0].getName();
                Intrinsics.checkNotNullExpressionValue(name, "listFiles[0].name");
                if (!StringsKt__StringsJVMKt.endsWith$default(name, "latest_version_code", false, 2, null)) {
                    return;
                }
            } else {
                return;
            }
        }
        File parentFile2 = parentFile.getParentFile();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(parentFile);
        if (parentFile2 != null) {
            LIZLLL(parentFile2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LJIILIIL(java.util.List r11) {
        /*
            java.lang.String r0 = "folderInfos"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.Iterator r11 = r11.iterator()
            r9 = 0
        Lb:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r8 = r11.next()
            X.0Imv r8 = (X.C481020Imv) r8
            java.lang.String r0 = "folderInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.io.File r1 = r8.LIZ
            if (r1 == 0) goto L56
            boolean r0 = r1.exists()
            if (r0 == 0) goto L56
            boolean r0 = r1.isDirectory()
            if (r0 == 0) goto L59
            java.io.File[] r7 = r1.listFiles()
            if (r7 == 0) goto L56
            int r4 = r7.length
            r5 = 0
            r3 = 0
        L36:
            if (r3 >= r4) goto L5d
            r2 = r7[r3]
            java.lang.String r1 = r2.getName()
            java.lang.String r0 = "file.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String[] r0 = r8.LIZIZ
            if (r0 == 0) goto L50
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r1)
            if (r0 == 0) goto L50
        L4d:
            int r3 = r3 + 1
            goto L36
        L50:
            long r0 = LJIIL(r2)
            long r5 = r5 + r0
            goto L4d
        L56:
            r5 = 0
            goto L5d
        L59:
            long r5 = r1.length()
        L5d:
            long r9 = r9 + r5
            goto Lb
        L5f:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC481130In6.LJIILIIL(java.util.List):long");
    }

    public final void LJI(List<C481020Imv> folderInfos) {
        Intrinsics.checkNotNullParameter(folderInfos, "folderInfos");
        for (C481020Imv folderInfo : folderInfos) {
            Intrinsics.checkNotNullParameter(folderInfo, "folderInfo");
            File file = folderInfo.LIZ;
            if (file != null) {
                if (file.isDirectory()) {
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                        for (File file2 : fileArrListFiles) {
                            String name = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "file.name");
                            String[] strArr = folderInfo.LIZIZ;
                            if (strArr == null || !ArraysKt___ArraysKt.contains(strArr, name)) {
                                LJFF(file2);
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                } else {
                    LJFF(file);
                }
            }
        }
    }

    public final void LJFF(File folder) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        if (folder.isDirectory()) {
            File[] fileArrListFiles = folder.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    LJFF(fileArrListFiles[i]);
                } else {
                    String str = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("del file ");
                    sb.append(fileArrListFiles[i].getPath());
                    BdpLogger.d(str, StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                }
            }
            String str2 = this.LJIILJJIL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("delFolder ");
            sb2.append(folder.getPath());
            BdpLogger.d(str2, StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(folder);
            return;
        }
        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(folder);
        String str3 = this.LJIILJJIL;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("delFile result =  ");
        sb3.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
        sb3.append(" , ");
        sb3.append(folder.getPath());
        BdpLogger.d(str3, StringBuilderCache.release(sb3));
    }

    public AbstractC481130In6(GameEngineVersion engineVersion, String appid, String versionType, String version) {
        Intrinsics.checkNotNullParameter(engineVersion, "engineVersion");
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = appid;
        this.LIZIZ = versionType;
        this.LJIIJJI = appid;
        this.LJIIL = engineVersion;
        this.LJIILIIL = versionType;
        this.LJIILJJIL = "StarkClean-ICleaner";
        LJIILLIIL(engineVersion, appid, versionType, version);
    }

    public void LJIILLIIL(GameEngineVersion engineVersion, String appid, String versionType, String version) {
        Intrinsics.checkNotNullParameter(engineVersion, "engineVersion");
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(version, "version");
        AbstractC481060Imz abstractC481060ImzLJIIIZ = C481050Imy.LJIIIZ(engineVersion, appid, version, versionType);
        this.LIZJ = new File(abstractC481060ImzLJIIIZ.LJ(appid, versionType));
        this.LIZLLL = new File(abstractC481060ImzLJIIIZ.LIZ(appid, versionType));
        this.LJ = new File(abstractC481060ImzLJIIIZ.LIZLLL(appid, versionType));
        this.LJFF = new File(abstractC481060ImzLJIIIZ.LIZJ(appid, versionType));
        String[] strArrLJIIJJI = abstractC481060ImzLJIIIZ.LJIIJJI(appid, versionType, version);
        int length = strArrLJIIJJI.length;
        File[] fileArr = new File[length];
        for (int i = 0; i < length; i++) {
            fileArr[i] = new File(strArrLJIIJJI[i]);
        }
        this.LJI = fileArr;
        this.LJII = new File(abstractC481060ImzLJIIIZ.LJIIL(appid, version, versionType));
        this.LJIIIIZZ = new File(C481050Imy.LJIIJ());
        this.LJIIIZ = new File(abstractC481060ImzLJIIIZ.LJIILJJIL(appid, versionType));
        this.LJIIJ = new File(abstractC481060ImzLJIIIZ.LJIIIIZZ(appid, versionType));
    }
}
