package X;

import Y.AComparatorS95S0000000_45;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.refcache.FileLocker;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICacheService;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.music_legacy.MusicProviderConfig;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.1CGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2231721CGh {
    public static volatile boolean LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static File LIZLLL;
    public static File LJ;
    public static File LJFF;

    public static File LJI() {
        File file = LIZLLL;
        if (file != null) {
            return file;
        }
        AppContextManager.INSTANCE.getApplicationContext();
        File fileLJIIJ = FileHelper.LJIIJ();
        LIZLLL = fileLJIIJ;
        return fileLJIIJ;
    }

    public static File LJII() {
        File file = LIZLLL;
        if (file != null) {
            return file;
        }
        String string = Keva.getRepo("picture_cache_repo").getString("dir_path", "");
        if (string != null && !string.equals("")) {
            File file2 = new File(string);
            LIZLLL = file2;
            if (!file2.exists()) {
                LIZLLL.mkdirs();
            }
            return LIZLLL;
        }
        return LJI();
    }

    public static File LJIIIIZZ() {
        File file = LJ;
        if (file != null) {
            return file;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(appContextManager.getApplicationContext());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir == null) {
            appContextManager.getApplicationContext();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated();
            File fileLJIIJ = FileHelper.LJIIJ();
            LJ = fileLJIIJ;
            return fileLJIIJ;
        }
        File file2 = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "picture");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FileCacheCleaner private picture cache path:");
        sb.append(file2.getAbsolutePath());
        StringBuilderCache.release(sb);
        LJ = file2;
        return file2;
    }

    public static Set<String> LJFF() {
        ICacheService iCacheServiceCacheConfig;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        try {
            iCacheServiceCacheConfig = IExternalService.Companion.getOrDefault().configService().cacheConfig();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.fil4", "gawtoo1whise", "java/lang/Exception", ProfileManager.VERSION);
            iCacheServiceCacheConfig = null;
        }
        if (iCacheServiceCacheConfig != null) {
            if (C479601n5.LIZ()) {
                hashSet2.addAll(iCacheServiceCacheConfig.whiteList());
            } else {
                hashSet2.addAll(iCacheServiceCacheConfig.draftWhiteList());
            }
            hashSet2.addAll(iCacheServiceCacheConfig.tempVideoFile());
            hashSet2.addAll(iCacheServiceCacheConfig.originSoundFile());
            hashSet2.add(iCacheServiceCacheConfig.mvRootDir());
        }
        hashSet.addAll(hashSet2);
        if (LIZIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
            sb.append("/DCIM/Camera/");
            LIZIZ = StringBuilderCache.release(sb);
        }
        hashSet.add(new File(LIZIZ).getAbsolutePath());
        StringBuilder sb2 = StringBuilderCache.get();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(appContextManager.getApplicationContext(), null));
        sb2.append("/splashad");
        hashSet.add(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(FileHelper.LJIIL(appContextManager.getApplicationContext()).getPath());
        sb3.append("/LiveWallpaper");
        hashSet.add(StringBuilderCache.release(sb3));
        C212691185e c212691185e = new C212691185e(hashSet, new Function<String, String>() { // from class: X.1CGj
            @Override // com.google.common.base.Function
            public final String apply(String str) {
                return str.replaceFirst("/data/data/", "/data/user/0/");
            }
        });
        C212691185e c212691185e2 = new C212691185e(hashSet, new Function<String, String>() { // from class: X.1CGk
            @Override // com.google.common.base.Function
            public final String apply(String str) {
                return str.replaceFirst("/data/user/0/", "/data/data/");
            }
        });
        HashSet hashSet3 = new HashSet();
        hashSet3.addAll(hashSet);
        hashSet3.addAll(c212691185e);
        hashSet3.addAll(c212691185e2);
        return hashSet3;
    }

    public static void LIZ(File file) {
        File[] fileArrListFiles;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getAbsolutePath());
        sb.append(File.separator);
        sb.append("cache");
        File file2 = new File(StringBuilderCache.release(sb));
        if (file2.exists() && (fileArrListFiles = file2.listFiles(new FileFilter() { // from class: X.1CGi
            @Override // java.io.FileFilter
            public final boolean accept(File file3) {
                if (file3 != null && file3.getName().endsWith("-concat-v")) {
                    return true;
                }
                return false;
            }
        })) != null && fileArrListFiles.length > 0) {
            LIZJ(LJIIL(2, fileArrListFiles));
        }
    }

    public static String LJIIIZ(Context context) {
        if (context == null) {
            return "";
        }
        String str = LIZJ;
        if (str != null && !str.isEmpty()) {
            return LIZJ;
        }
        String storageDir = UGFileUtilsKt.getStorageDir("", true);
        if ("".equals(storageDir)) {
            storageDir = UGFileUtilsKt.getStorageDir("", false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(storageDir);
        sb.append("share/");
        String strRelease = StringBuilderCache.release(sb);
        LIZJ = strRelease;
        return strRelease;
    }

    public static void LIZIZ(List<File> list) {
        if (list != null && list.size() > 0) {
            for (File file : list) {
                if (file != null && file.exists()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("del:");
                    sb.append(file.getAbsolutePath());
                    StringBuilderCache.release(sb);
                    if (FileLocker.getStatus(file.getAbsolutePath()) >= 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(file.getAbsolutePath());
                        sb2.append(" in use");
                        StringBuilderCache.release(sb2);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
            }
        }
    }

    public static void LIZJ(List<File> list) {
        if (list != null && list.size() > 0) {
            Set<String> setLJFF = LJFF();
            for (File file : list) {
                if (file != null && file.exists()) {
                    if (!((HashSet) setLJFF).contains(file.getAbsolutePath())) {
                        if (FileLocker.getStatus(file.getAbsolutePath()) >= 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(file.getAbsolutePath());
                            sb.append(" in use");
                            StringBuilderCache.release(sb);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.io.File LIZLLL(android.content.Context r6) {
        /*
            java.io.File r0 = X.C2231721CGh.LJFF
            if (r0 == 0) goto L5
            return r0
        L5:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated()
            r5 = 0
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated()     // Catch: java.lang.Exception -> L5d
            java.lang.String r3 = "logs"
            if (r0 == 0) goto L36
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r6)     // Catch: java.lang.Exception -> L5d
            if (r0 != 0) goto L18
            goto L22
        L18:
            java.io.File r2 = new java.io.File     // Catch: java.lang.Exception -> L5d
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r6)     // Catch: java.lang.Exception -> L5d
            r2.<init>(r0, r3)     // Catch: java.lang.Exception -> L5d
            goto L23
        L22:
            r2 = r5
        L23:
            if (r2 != 0) goto L6d
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(r6, r5)     // Catch: java.lang.Exception -> L5a
            if (r0 == 0) goto L6c
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L5a
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(r6, r5)     // Catch: java.lang.Exception -> L5a
            r1.<init>(r0, r3)     // Catch: java.lang.Exception -> L5a
            r5 = r1
            goto L6c
        L36:
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(r6, r5)     // Catch: java.lang.Exception -> L5d
            if (r0 != 0) goto L3d
            goto L47
        L3d:
            java.io.File r2 = new java.io.File     // Catch: java.lang.Exception -> L5d
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(r6, r5)     // Catch: java.lang.Exception -> L5d
            r2.<init>(r0, r3)     // Catch: java.lang.Exception -> L5d
            goto L48
        L47:
            r2 = r5
        L48:
            if (r2 != 0) goto L6d
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r6)     // Catch: java.lang.Exception -> L5a
            if (r0 == 0) goto L6c
            java.io.File r5 = new java.io.File     // Catch: java.lang.Exception -> L5a
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r6)     // Catch: java.lang.Exception -> L5a
            r5.<init>(r0, r3)     // Catch: java.lang.Exception -> L5a
            goto L6c
        L5a:
            r4 = move-exception
            r5 = r2
            goto L5e
        L5d:
            r4 = move-exception
        L5e:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.uti.fil4"
            java.lang.String r0 = "galdir"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L6c:
            r2 = r5
        L6d:
            boolean r0 = r2.exists()
            if (r0 != 0) goto L79
            r2.mkdirs()
            r2.getAbsolutePath()
        L79:
            X.C2231721CGh.LJFF = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2231721CGh.LIZLLL(android.content.Context):java.io.File");
    }

    public static void LJIILIIL(File file) {
        File[] fileArrListFiles;
        if (file != null) {
            try {
                if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                    return;
                }
                if (fileArrListFiles.length == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    return;
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        LJIILIIL(file2);
                    } else if (file2.toString().contains(".hot")) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.fil4", "remalinn", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJIILJJIL(File file) {
        File[] fileArrListFiles;
        try {
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            if (fileArrListFiles.length == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LJIILJJIL(file2);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.fil4", "remdir", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static List LJIIJ(File file) {
        ICacheService iCacheServiceCacheConfig;
        File[] fileArrRawVideoFile;
        File[] fileArrVoiceFile;
        File[] fileArrOutputFile;
        List listLJIIL;
        if (file.exists()) {
            ArrayList arrayList = new ArrayList();
            File[] fileArrSynthesisFile = null;
            try {
                iCacheServiceCacheConfig = IExternalService.Companion.getOrDefault().configService().cacheConfig();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.uti.fil4", "gsho4fil3", "java/lang/Throwable", ProfileManager.VERSION);
                iCacheServiceCacheConfig = null;
            }
            if (iCacheServiceCacheConfig == null) {
                return Collections.EMPTY_LIST;
            }
            try {
                fileArrRawVideoFile = iCacheServiceCacheConfig.rawVideoFile();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.fil4", "gsho4fil3", "java/lang/Exception", ProfileManager.VERSION);
                fileArrRawVideoFile = null;
            }
            if (fileArrRawVideoFile != null && (listLJIIL = LJIIL(4, fileArrRawVideoFile)) != null) {
                arrayList.addAll(listLJIIL);
            }
            try {
                fileArrVoiceFile = iCacheServiceCacheConfig.voiceFile();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.uti.fil4", "gsho4fil3", "java/lang/Exception", ProfileManager.VERSION);
                fileArrVoiceFile = null;
            }
            List listLJIIL2 = LJIIL(2, fileArrVoiceFile);
            if (listLJIIL2 != null) {
                arrayList.addAll(listLJIIL2);
            }
            try {
                fileArrOutputFile = iCacheServiceCacheConfig.outputFile();
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.uti.fil4", "gsho4fil3", "java/lang/Exception", ProfileManager.VERSION);
                fileArrOutputFile = null;
            }
            List listLJIIL3 = LJIIL(2, fileArrOutputFile);
            if (listLJIIL3 != null) {
                arrayList.addAll(listLJIIL3);
            }
            try {
                fileArrSynthesisFile = iCacheServiceCacheConfig.synthesisFile();
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.uti.fil4", "gsho4fil3", "java/lang/Exception", ProfileManager.VERSION);
            }
            List listLJIIL4 = LJIIL(2, fileArrSynthesisFile);
            if (listLJIIL4 != null) {
                arrayList.addAll(listLJIIL4);
            }
            MusicProviderConfig.getInstance().getClass();
            File file2 = new File(MusicProviderConfig.LIZ());
            if (file2.exists() && LJIIJJI(4, file2) != null) {
                arrayList.addAll(listLJIIL4);
            }
            return arrayList;
        }
        return Collections.EMPTY_LIST;
    }

    public static void LJ(File file, List<File> list) {
        if (file == null) {
            return;
        }
        if (file.isFile()) {
            ((ArrayList) list).add(file);
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            LJ(file2, list);
        }
    }

    public static List LJIIJJI(int i, File file) {
        File[] fileArrListFiles;
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            List listAsList = Arrays.asList(fileArrListFiles);
            Collections.sort(listAsList, new AComparatorS95S0000000_45(3));
            if (listAsList.size() > i) {
                return listAsList.subList(0, listAsList.size() - i);
            }
        }
        return Collections.EMPTY_LIST;
    }

    public static List LJIIL(int i, File[] fileArr) {
        if (fileArr != null && fileArr.length > 0) {
            List listAsList = Arrays.asList(fileArr);
            Collections.sort(listAsList, new AComparatorS95S0000000_45(2));
            if (listAsList.size() > i) {
                return listAsList.subList(0, listAsList.size() - i);
            }
        }
        return Collections.EMPTY_LIST;
    }

    public static void LJIILL(int i, File file) {
        LIZIZ(LJIIJJI(i, new File(file, "out")));
        LIZIZ(LJIIJJI(i, new File(file, "tmp")));
        LIZIZ(LJIIJJI(i, new File(file, "pic")));
    }

    public static void LJIILLIIL(File[] fileArr, Set<String> set) {
        if (fileArr != null && fileArr.length != 0) {
            for (File file : fileArr) {
                if (!LIZ) {
                    return;
                }
                if (file != null && file.exists()) {
                    String absolutePath = file.getAbsolutePath();
                    if (TextUtils.isEmpty(absolutePath)) {
                        return;
                    }
                    if (file.isFile()) {
                        if (!((HashSet) set).contains(absolutePath) && (absolutePath.endsWith(".mp4") || absolutePath.endsWith(".mp3") || absolutePath.endsWith(".wav") || absolutePath.endsWith("-concat-v") || absolutePath.endsWith("-concat-a") || absolutePath.endsWith("_synthetise"))) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("FileCacheCleaner: rmFile: ");
                            sb.append(absolutePath);
                            StringBuilderCache.release(sb);
                            FileHelper.LJIJJ(absolutePath);
                        }
                    } else {
                        HashSet hashSet = (HashSet) set;
                        if (!hashSet.contains(file.getName()) && !hashSet.contains(file.getAbsolutePath())) {
                            LJIILLIIL(file.listFiles(), set);
                            if (file.length() == 0) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            }
                        }
                    }
                }
            }
        }
    }
}
