package X;

import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qdp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562020qdp implements InterfaceC1562220qe9 {
    public IResourceService LIZIZ;
    public File LIZJ;
    public final C1355260lGL LIZ = new C1355260lGL();
    public final C1562080qdv LIZLLL = C1562080qdv.LIZ;

    @Override // X.InterfaceC1562220qe9
    public final void getSdkVersion() {
    }

    @Override // X.InterfaceC1562910qfG
    public final void LIZ(IResourceService iResourceService) {
        this.LIZIZ = iResourceService;
    }

    public final File LJ(String str, boolean z) {
        if (!z) {
            return new File(str);
        }
        if (this.LIZJ == null) {
            Application application = C1562300qeH.LIZ.LIZJ;
            if (application == null) {
                Intrinsics.throwNpe();
            }
            this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application);
        }
        try {
            File file = new File(this.LIZJ, str);
            if (!file.exists()) {
                file.mkdirs();
                return file;
            }
            return file;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.polyfill.gec5.gec1", "ggecxoffroodirfiwitacc2k", "java/lang/Exception", ProfileManager.VERSION);
            return new File(str);
        }
    }

    @Override // X.InterfaceC1562910qfG
    public final Map<String, String> getPreloadConfigs(String str, String str2) {
        File[] fileArrListFiles;
        File fileLJ = LJ(str, C1562170qe4.LIZJ(C1562300qeH.LIZ.LIZ(this.LIZIZ), str2).isRelativePath());
        File file = new File(fileLJ, str2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (file.isDirectory() && file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File _singleChannelFile : fileArrListFiles) {
                Intrinsics.checkExpressionValueIsNotNull(_singleChannelFile, "_singleChannelFile");
                if (_singleChannelFile.isDirectory()) {
                    String absolutePath = fileLJ.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "rootDir.absolutePath");
                    String name = _singleChannelFile.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "_singleChannelFile.name");
                    Long lLJFF = LJFF(absolutePath, str2, name);
                    if (lLJFF != null && lLJFF.longValue() > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(_singleChannelFile.getAbsolutePath());
                        String str3 = File.separator;
                        sb.append(str3);
                        sb.append(lLJFF);
                        sb.append(str3);
                        sb.append("res");
                        sb.append(str3);
                        sb.append("preload.json");
                        File file2 = new File(StringBuilderCache.release(sb));
                        if (file2.exists() && file2.canRead()) {
                            String name2 = _singleChannelFile.getName();
                            Intrinsics.checkExpressionValueIsNotNull(name2, "_singleChannelFile.name");
                            String absolutePath2 = file2.getAbsolutePath();
                            Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "preloadJsonFile.absolutePath");
                            linkedHashMap.put(name2, absolutePath2);
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x024a A[PHI: r2
      0x024a: PHI (r2v6 com.bytedance.geckox.settings.model.GlobalConfigSettings$CDNFallBackConfig) = 
      (r2v4 com.bytedance.geckox.settings.model.GlobalConfigSettings$CDNFallBackConfig)
      (r2v5 com.bytedance.geckox.settings.model.GlobalConfigSettings$CDNFallBackConfig)
      (r2v7 com.bytedance.geckox.settings.model.GlobalConfigSettings$CDNFallBackConfig)
     binds: [B:121:0x027a, B:118:0x0270, B:110:0x0248] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01dc A[PHI: r8
      0x01dc: PHI (r8v5 java.util.List<com.bytedance.geckox.settings.model.GlobalConfigSettings$PipelineStep>) = 
      (r8v4 java.util.List<com.bytedance.geckox.settings.model.GlobalConfigSettings$PipelineStep>)
      (r8v8 java.util.List<com.bytedance.geckox.settings.model.GlobalConfigSettings$PipelineStep>)
     binds: [B:80:0x01d1, B:82:0x01da] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1562220qe9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1562040qdr LIZJ(android.net.Uri r20, com.bytedance.lynx.hybrid.resource.config.TaskConfig r21) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1562020qdp.LIZJ(android.net.Uri, com.bytedance.lynx.hybrid.resource.config.TaskConfig):X.0qdr");
    }

    @Override // X.InterfaceC1562910qfG
    public final boolean checkIsExists(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && LIZLLL(LJ(str, C1562170qe4.LIZJ(C1562300qeH.LIZ.LIZ(this.LIZIZ), str2).isRelativePath()), str2, str3) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1562220qe9
    public final long getChannelVersion(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            String absolutePath = LJ(str, C1562170qe4.LIZJ(C1562300qeH.LIZ.LIZ(this.LIZIZ), str2).isRelativePath()).getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "getGeckoXOfflineRootDirF…th\n        ).absolutePath");
            Long lLJFF = LJFF(absolutePath, str2, str3);
            if (lLJFF != null) {
                return lLJFF.longValue();
            }
            return 0L;
        }
        return 0L;
    }

    public static String LIZLLL(File file, String str, String str2) {
        boolean z;
        boolean z2;
        String strSubstring = str2;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (strSubstring != null && strSubstring.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                if (StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, "/", 0, false, 6, (Object) null) == 0) {
                    if (strSubstring != null) {
                        strSubstring = strSubstring.substring(1);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                }
                if (StringsKt__StringsKt.lastIndexOf$default((CharSequence) strSubstring, "/", 0, false, 6, (Object) null) == strSubstring.length() - 1) {
                    strSubstring = strSubstring.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) strSubstring, "/", 0, false, 6, (Object) null));
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                try {
                    File file2 = new File(file, str);
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "file.absolutePath");
                    File file3 = new File(absolutePath, strSubstring);
                    if (!file3.exists()) {
                        file3.mkdirs();
                    }
                    String channelPath = ResLoadUtils.getChannelPath(file, str, strSubstring);
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getChannelPath:");
                    sb.append(channelPath);
                    C595820NIj.LIZ(LogLevel.D, StringBuilderCache.release(sb), "GeckoXDepender");
                    return channelPath;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.polyfill.gec5.gec1", "gcha2pat", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static Long LJFF(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            LogLevel logLevel = LogLevel.D;
            C595820NIj.LIZ(logLevel, "getLatestChannelVersion:rootdir:" + str + ",accessKey:" + str2 + ",channel:" + str3, "GeckoXDepender");
            try {
                File file = new File(str, str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "file.absolutePath");
                File file2 = new File(absolutePath, str3);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                Long lLIZ = C1540780q5Z.LIZ(file2);
                C595820NIj.LIZ(logLevel, "getLatestChannelVersion:" + lLIZ, "GeckoXDepender");
                return lLIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.polyfill.gec5.gec1", "glatcha2ve", "java/lang/Throwable", ProfileManager.VERSION);
                InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
                C595820NIj.LIZ(LogLevel.D, "getLatestChannelVersion:error", "GeckoXDepender");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    @Override // X.InterfaceC1562910qfG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final com.bytedance.lynx.hybrid.resource.config.TaskConfig r13, final java.util.List<java.lang.String> r14, final X.InterfaceC1562110qdy r15) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1562020qdp.LIZIZ(com.bytedance.lynx.hybrid.resource.config.TaskConfig, java.util.List, X.0qdy):void");
    }

    @Override // X.InterfaceC1562910qfG
    public final String getGeckoOfflineDir(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (str3.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (StringsKt__StringsKt.indexOf$default((CharSequence) str3, "/", 0, false, 6, (Object) null) != 0) {
                    return LIZLLL(LJ(str, C1562170qe4.LIZJ(C1562300qeH.LIZ.LIZ(this.LIZIZ), str2).isRelativePath()), str2, str3);
                }
                StringBuilder sb = new StringBuilder();
                Object[] array = new Regex("/").split(str3, 0).toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    if (strArr.length > 1) {
                        String str4 = strArr[1];
                        int length = strArr.length;
                        for (int i = 2; i < length; i++) {
                            sb.append(File.separator);
                            sb.append(strArr[i]);
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            try {
                                File file = new File(LJ(str, C1562170qe4.LIZJ(C1562300qeH.LIZ.LIZ(this.LIZIZ), str2).isRelativePath()), str2);
                                if (!file.exists()) {
                                    file.mkdirs();
                                }
                                String absolutePath = file.getAbsolutePath();
                                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "file.absolutePath");
                                File file2 = new File(absolutePath, str4);
                                if (!file2.exists()) {
                                    file2.mkdirs();
                                }
                                String channelPath = ResLoadUtils.getChannelPath(file.getParentFile(), str2, str4);
                                if (sb.length() > 0) {
                                    z3 = true;
                                }
                                if (z3) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(channelPath);
                                    sb2.append(sb.toString());
                                    channelPath = StringBuilderCache.release(sb2);
                                }
                                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("getRnResPath:");
                                sb3.append(channelPath);
                                C595820NIj.LIZ(LogLevel.D, StringBuilderCache.release(sb3), "GeckoXDepender");
                                return channelPath;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.polyfill.gec5.gec1", "ggecoffdir", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    }
                    return null;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }
        return null;
    }
}
