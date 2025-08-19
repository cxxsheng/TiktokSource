package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Imy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481050Imy {
    public static final Map<String, AbstractC481060Imz> LIZ = new LinkedHashMap();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"arm64-v8a-libcommon.zip", "armeabi-v7a-libcommon.zip", "v7_lib", "v8_lib"});

    public static String LJIIIIZZ() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(HostAppInfoUtil.getHostApplication());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir);
        sb.append("/StarkContainer/_uclib");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIJ() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(HostAppInfoUtil.getHostApplication());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir);
        sb.append("/StarkContainer/_ucshared");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIJJI() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(HostAppInfoUtil.getHostApplication());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir);
        sb.append("/StarkContainer/_userdata");
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL() {
        if (Build.VERSION.SDK_INT >= 24) {
            String path = HostAppInfoUtil.getHostApplication().getDataDir().getPath();
            Intrinsics.checkNotNullExpressionValue(path, "{\n            HostAppInf…().dataDir.path\n        }");
            return path;
        }
        String parent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(HostAppInfoUtil.getHostApplication()).getParent();
        Intrinsics.checkNotNullExpressionValue(parent, "{\n            HostAppInf…filesDir.parent\n        }");
        return parent;
    }

    public static String LIZJ(String[] paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        if (paths.length == 1) {
            return paths[0];
        }
        StringBuilder sb = new StringBuilder(paths[0]);
        int length = paths.length;
        for (int i = 1; i < length; i++) {
            sb.append(File.pathSeparator);
            sb.append(paths[i]);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public static String[] LJ(String libs) {
        Intrinsics.checkNotNullParameter(libs, "libs");
        String pathSeparator = File.pathSeparator;
        Intrinsics.checkNotNullExpressionValue(pathSeparator, "pathSeparator");
        return (String[]) StringsKt__StringsKt.split$default((CharSequence) libs, new String[]{pathSeparator}, false, 0, 6, (Object) null).toArray(new String[0]);
    }

    public static String LIZ(GameEngineVersion gameEngineVersion, String appId, String version, String versionType) {
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        return LJIIIZ(gameEngineVersion, appId, version, versionType).LIZ(appId, versionType);
    }

    public static String LJFF(GameEngineVersion gameEngineVersion, String appId, String version, String versionType) {
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        return LJIIIZ(gameEngineVersion, appId, version, versionType).LIZJ(appId, versionType);
    }

    public static String LJII(GameEngineVersion gameEngineVersion, String appId, String version, String versionType) {
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        return LJIIIZ(gameEngineVersion, appId, version, versionType).LJ(appId, versionType);
    }

    public static String[] LJIIL(GameEngineVersion gameEngineVersion, String appId, String version, String versionType) {
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        return LJIIIZ(gameEngineVersion, appId, version, versionType).LJIIJJI(appId, versionType, version);
    }

    public static String LJIILIIL(GameEngineVersion gameEngineVersion, String appId, String version, String versionType) {
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        return LJIIIZ(gameEngineVersion, appId, version, versionType).LJIIL(appId, version, versionType);
    }

    public static String LJIILJJIL(GameEngineVersion gameEngineVersion, String appId, String version, String versionType) {
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        return LJIIIZ(gameEngineVersion, appId, version, versionType).LJIILJJIL(appId, versionType);
    }

    public static String LJI(GameEngineVersion gameEngineVersion, String appId, String version, String versionType) {
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        String str = LJIIIZ(gameEngineVersion, appId, version, versionType).LIZIZ;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        throw new AssertionError("ucExternalFilePath accessed before generateAllPaths() being called");
    }

    public static AbstractC481060Imz LJIIIZ(GameEngineVersion engineVersion, String appId, String version, String versionType) {
        Intrinsics.checkNotNullParameter(engineVersion, "engineVersion");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Map<String, AbstractC481060Imz> map = LIZ;
        synchronized (map) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(engineVersion.getEngineCode());
            sb.append('_');
            sb.append(appId);
            sb.append('_');
            sb.append(versionType);
            String strRelease = StringBuilderCache.release(sb);
            if (map.containsKey(strRelease)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unitynative paths key: ");
                sb2.append(strRelease);
                sb2.append(" use cache");
                BdpLogger.i("StarkPathHelper", StringBuilderCache.release(sb2));
                Object obj = ((LinkedHashMap) map).get(strRelease);
                Intrinsics.checkNotNull(obj);
                return (AbstractC481060Imz) obj;
            }
            AbstractC481060Imz abstractC481060Imz = new AbstractC481060Imz() { // from class: X.0In1
                public final String LJIIIZ = "Unity";
                public final String LJIIJ = "UnityCache";

                @Override // X.AbstractC481060Imz
                public final boolean LJIIIZ() {
                    return false;
                }

                @Override // X.AbstractC481060Imz
                public final String LIZ(String appId2, String versionType2) {
                    Intrinsics.checkNotNullParameter(appId2, "appId");
                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                    return AbstractC481060Imz.LIZIZ(C480980Imr.LIZLLL(this.LIZ), this.LJIIIZ, appId2, versionType2);
                }

                @Override // X.AbstractC481060Imz
                public final String LIZJ(String appId2, String versionType2) {
                    Intrinsics.checkNotNullParameter(appId2, "appId");
                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                    return AbstractC481060Imz.LIZIZ(LJI(), this.LJIIIZ, appId2, versionType2);
                }

                @Override // X.AbstractC481060Imz
                public final String LIZLLL(String appId2, String versionType2) {
                    Intrinsics.checkNotNullParameter(appId2, "appId");
                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                    return AbstractC481060Imz.LIZIZ(LJII(), this.LJIIIZ, appId2, versionType2);
                }

                @Override // X.AbstractC481060Imz
                public final String LJ(String appId2, String versionType2) {
                    Intrinsics.checkNotNullParameter(appId2, "appId");
                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                    return AbstractC481060Imz.LIZIZ(C480980Imr.LJI(this.LIZ), this.LJIIIZ, appId2, versionType2);
                }

                @Override // X.AbstractC481060Imz
                public final String LJIIIIZZ(String appId2, String versionType2) {
                    Intrinsics.checkNotNullParameter(appId2, "appId");
                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                    return AbstractC481060Imz.LIZIZ(LJII(), this.LJIIIZ, appId2, versionType2, this.LJIIJ);
                }

                @Override // X.AbstractC481060Imz
                public final String LJIILJJIL(String appId2, String versionType2) {
                    Intrinsics.checkNotNullParameter(appId2, "appId");
                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                    return AbstractC481060Imz.LIZIZ(C481050Imy.LJIIJJI(), this.LJIIIZ, appId2, versionType2);
                }

                @Override // X.AbstractC481060Imz
                public final String[] LJIIJJI(String appId2, String versionType2, String version2) {
                    Intrinsics.checkNotNullParameter(appId2, "appId");
                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                    Intrinsics.checkNotNullParameter(version2, "version");
                    return new String[]{AbstractC481060Imz.LIZIZ(C481050Imy.LJIIIIZZ(), this.LJIIIZ, appId2, versionType2, version2)};
                }

                @Override // X.AbstractC481060Imz
                public final String LJIIL(String appId2, String version2, String versionType2) {
                    Intrinsics.checkNotNullParameter(appId2, "appId");
                    Intrinsics.checkNotNullParameter(version2, "version");
                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                    if (Intrinsics.areEqual(versionType2, "local")) {
                        return AbstractC481060Imz.LIZIZ(LJII(), versionType2);
                    }
                    return AbstractC481060Imz.LIZIZ(LJ(appId2, versionType2), version2);
                }

                @Override // X.AbstractC481060Imz
                public final void LJIILIIL(String appId2, String versionType2, String version2) {
                    Intrinsics.checkNotNullParameter(appId2, "appId");
                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                    Intrinsics.checkNotNullParameter(version2, "version");
                    C480980Imr.LJIIL(this.LIZ);
                    File file = new File(AbstractC481060Imz.LIZIZ(LJII(), versionType2, appId2));
                    File file2 = new File(LIZLLL(appId2, versionType2));
                    File file3 = new File(AbstractC481060Imz.LIZIZ(LJI(), versionType2, appId2));
                    File file4 = new File(LIZJ(appId2, versionType2));
                    File file5 = new File(AbstractC481060Imz.LIZIZ(C480980Imr.LJI(this.LIZ), versionType2, appId2));
                    File file6 = new File(LJ(appId2, versionType2));
                    File file7 = new File(AbstractC481060Imz.LIZIZ(C480980Imr.LIZLLL(this.LIZ), versionType2, appId2));
                    File file8 = new File(LIZ(appId2, versionType2));
                    File file9 = new File(AbstractC481060Imz.LIZIZ(C481050Imy.LJIIIIZZ(), versionType2, appId2));
                    File file10 = new File(LJIIJJI(appId2, versionType2, version2)[0]);
                    File file11 = new File(AbstractC481060Imz.LIZIZ(C481050Imy.LJIIJJI(), versionType2, appId2));
                    File file12 = new File(LJIILJJIL(appId2, versionType2));
                    if (file.exists() && !file2.exists()) {
                        C480980Imr.LJIIJJI(file, file2);
                    }
                    if (file3.exists() && !file4.exists()) {
                        C480980Imr.LJIIJJI(file3, file4);
                    }
                    if (file5.exists() && !file6.exists()) {
                        C480980Imr.LJIIJJI(file5, file6);
                    }
                    if (file7.exists() && !file8.exists()) {
                        C480980Imr.LJIIJJI(file7, file8);
                    }
                    if (file9.exists() && !file10.exists()) {
                        C480980Imr.LJIIJJI(file9, file10);
                    }
                    if (file11.exists() && !file12.exists()) {
                        C480980Imr.LJIIJJI(file11, file12);
                    }
                    File parentFile = file.getParentFile();
                    if (C480980Imr.LIZ(parentFile)) {
                        Intrinsics.checkNotNull(parentFile);
                        C480980Imr.LIZJ(parentFile);
                    }
                    File parentFile2 = file3.getParentFile();
                    if (C480980Imr.LIZ(parentFile2)) {
                        Intrinsics.checkNotNull(parentFile2);
                        C480980Imr.LIZJ(parentFile2);
                    }
                    File parentFile3 = file5.getParentFile();
                    if (C480980Imr.LIZ(parentFile3)) {
                        Intrinsics.checkNotNull(parentFile3);
                        C480980Imr.LIZJ(parentFile3);
                    }
                    File parentFile4 = file7.getParentFile();
                    if (C480980Imr.LIZ(parentFile4)) {
                        Intrinsics.checkNotNull(parentFile4);
                        C480980Imr.LIZJ(parentFile4);
                    }
                    File parentFile5 = file9.getParentFile();
                    if (C480980Imr.LIZ(parentFile5)) {
                        Intrinsics.checkNotNull(parentFile5);
                        C480980Imr.LIZJ(parentFile5);
                    }
                    File parentFile6 = file11.getParentFile();
                    if (C480980Imr.LIZ(parentFile6)) {
                        Intrinsics.checkNotNull(parentFile6);
                        C480980Imr.LIZJ(parentFile6);
                    }
                }

                @Override // X.AbstractC481060Imz
                public final boolean LJFF(String appid, String version2, String versionType2, boolean z) {
                    Intrinsics.checkNotNullParameter(appid, "appid");
                    Intrinsics.checkNotNullParameter(version2, "version");
                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                    boolean zLJFF = super.LJFF(appid, version2, versionType2, z);
                    C472260IXd.LIZLLL(AbstractC481060Imz.LIZIZ(C481050Imy.LJIIIIZZ(), this.LJIIIZ, appid, versionType2), appid, versionType2, version2, z);
                    return zLJFF;
                }
            };
            int i = C472310IXi.LIZ[engineVersion.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("engineVersion: ");
                            sb3.append(engineVersion);
                            sb3.append(" has combine path use ");
                            BdpLogger.e("StarkPathHelper", StringBuilderCache.release(sb3));
                        } else {
                            abstractC481060Imz = new AbstractC481060Imz() { // from class: X.0In1
                                public final String LJIIIZ = "Unity";
                                public final String LJIIJ = "UnityCache";

                                @Override // X.AbstractC481060Imz
                                public final boolean LJIIIZ() {
                                    return false;
                                }

                                @Override // X.AbstractC481060Imz
                                public final String LIZ(String appId2, String versionType2) {
                                    Intrinsics.checkNotNullParameter(appId2, "appId");
                                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                    return AbstractC481060Imz.LIZIZ(C480980Imr.LIZLLL(this.LIZ), this.LJIIIZ, appId2, versionType2);
                                }

                                @Override // X.AbstractC481060Imz
                                public final String LIZJ(String appId2, String versionType2) {
                                    Intrinsics.checkNotNullParameter(appId2, "appId");
                                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                    return AbstractC481060Imz.LIZIZ(LJI(), this.LJIIIZ, appId2, versionType2);
                                }

                                @Override // X.AbstractC481060Imz
                                public final String LIZLLL(String appId2, String versionType2) {
                                    Intrinsics.checkNotNullParameter(appId2, "appId");
                                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                    return AbstractC481060Imz.LIZIZ(LJII(), this.LJIIIZ, appId2, versionType2);
                                }

                                @Override // X.AbstractC481060Imz
                                public final String LJ(String appId2, String versionType2) {
                                    Intrinsics.checkNotNullParameter(appId2, "appId");
                                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                    return AbstractC481060Imz.LIZIZ(C480980Imr.LJI(this.LIZ), this.LJIIIZ, appId2, versionType2);
                                }

                                @Override // X.AbstractC481060Imz
                                public final String LJIIIIZZ(String appId2, String versionType2) {
                                    Intrinsics.checkNotNullParameter(appId2, "appId");
                                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                    return AbstractC481060Imz.LIZIZ(LJII(), this.LJIIIZ, appId2, versionType2, this.LJIIJ);
                                }

                                @Override // X.AbstractC481060Imz
                                public final String LJIILJJIL(String appId2, String versionType2) {
                                    Intrinsics.checkNotNullParameter(appId2, "appId");
                                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                    return AbstractC481060Imz.LIZIZ(C481050Imy.LJIIJJI(), this.LJIIIZ, appId2, versionType2);
                                }

                                @Override // X.AbstractC481060Imz
                                public final String[] LJIIJJI(String appId2, String versionType2, String version2) {
                                    Intrinsics.checkNotNullParameter(appId2, "appId");
                                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                    Intrinsics.checkNotNullParameter(version2, "version");
                                    return new String[]{AbstractC481060Imz.LIZIZ(C481050Imy.LJIIIIZZ(), this.LJIIIZ, appId2, versionType2, version2)};
                                }

                                @Override // X.AbstractC481060Imz
                                public final String LJIIL(String appId2, String version2, String versionType2) {
                                    Intrinsics.checkNotNullParameter(appId2, "appId");
                                    Intrinsics.checkNotNullParameter(version2, "version");
                                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                    if (Intrinsics.areEqual(versionType2, "local")) {
                                        return AbstractC481060Imz.LIZIZ(LJII(), versionType2);
                                    }
                                    return AbstractC481060Imz.LIZIZ(LJ(appId2, versionType2), version2);
                                }

                                @Override // X.AbstractC481060Imz
                                public final void LJIILIIL(String appId2, String versionType2, String version2) {
                                    Intrinsics.checkNotNullParameter(appId2, "appId");
                                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                    Intrinsics.checkNotNullParameter(version2, "version");
                                    C480980Imr.LJIIL(this.LIZ);
                                    File file = new File(AbstractC481060Imz.LIZIZ(LJII(), versionType2, appId2));
                                    File file2 = new File(LIZLLL(appId2, versionType2));
                                    File file3 = new File(AbstractC481060Imz.LIZIZ(LJI(), versionType2, appId2));
                                    File file4 = new File(LIZJ(appId2, versionType2));
                                    File file5 = new File(AbstractC481060Imz.LIZIZ(C480980Imr.LJI(this.LIZ), versionType2, appId2));
                                    File file6 = new File(LJ(appId2, versionType2));
                                    File file7 = new File(AbstractC481060Imz.LIZIZ(C480980Imr.LIZLLL(this.LIZ), versionType2, appId2));
                                    File file8 = new File(LIZ(appId2, versionType2));
                                    File file9 = new File(AbstractC481060Imz.LIZIZ(C481050Imy.LJIIIIZZ(), versionType2, appId2));
                                    File file10 = new File(LJIIJJI(appId2, versionType2, version2)[0]);
                                    File file11 = new File(AbstractC481060Imz.LIZIZ(C481050Imy.LJIIJJI(), versionType2, appId2));
                                    File file12 = new File(LJIILJJIL(appId2, versionType2));
                                    if (file.exists() && !file2.exists()) {
                                        C480980Imr.LJIIJJI(file, file2);
                                    }
                                    if (file3.exists() && !file4.exists()) {
                                        C480980Imr.LJIIJJI(file3, file4);
                                    }
                                    if (file5.exists() && !file6.exists()) {
                                        C480980Imr.LJIIJJI(file5, file6);
                                    }
                                    if (file7.exists() && !file8.exists()) {
                                        C480980Imr.LJIIJJI(file7, file8);
                                    }
                                    if (file9.exists() && !file10.exists()) {
                                        C480980Imr.LJIIJJI(file9, file10);
                                    }
                                    if (file11.exists() && !file12.exists()) {
                                        C480980Imr.LJIIJJI(file11, file12);
                                    }
                                    File parentFile = file.getParentFile();
                                    if (C480980Imr.LIZ(parentFile)) {
                                        Intrinsics.checkNotNull(parentFile);
                                        C480980Imr.LIZJ(parentFile);
                                    }
                                    File parentFile2 = file3.getParentFile();
                                    if (C480980Imr.LIZ(parentFile2)) {
                                        Intrinsics.checkNotNull(parentFile2);
                                        C480980Imr.LIZJ(parentFile2);
                                    }
                                    File parentFile3 = file5.getParentFile();
                                    if (C480980Imr.LIZ(parentFile3)) {
                                        Intrinsics.checkNotNull(parentFile3);
                                        C480980Imr.LIZJ(parentFile3);
                                    }
                                    File parentFile4 = file7.getParentFile();
                                    if (C480980Imr.LIZ(parentFile4)) {
                                        Intrinsics.checkNotNull(parentFile4);
                                        C480980Imr.LIZJ(parentFile4);
                                    }
                                    File parentFile5 = file9.getParentFile();
                                    if (C480980Imr.LIZ(parentFile5)) {
                                        Intrinsics.checkNotNull(parentFile5);
                                        C480980Imr.LIZJ(parentFile5);
                                    }
                                    File parentFile6 = file11.getParentFile();
                                    if (C480980Imr.LIZ(parentFile6)) {
                                        Intrinsics.checkNotNull(parentFile6);
                                        C480980Imr.LIZJ(parentFile6);
                                    }
                                }

                                @Override // X.AbstractC481060Imz
                                public final boolean LJFF(String appid, String version2, String versionType2, boolean z) {
                                    Intrinsics.checkNotNullParameter(appid, "appid");
                                    Intrinsics.checkNotNullParameter(version2, "version");
                                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                    boolean zLJFF = super.LJFF(appid, version2, versionType2, z);
                                    C472260IXd.LIZLLL(AbstractC481060Imz.LIZIZ(C481050Imy.LJIIIIZZ(), this.LJIIIZ, appid, versionType2), appid, versionType2, version2, z);
                                    return zLJFF;
                                }
                            };
                        }
                    } else {
                        abstractC481060Imz = new AbstractC481060Imz() { // from class: X.0In2
                            public final String LJIIIZ = "InstantGame";
                            public final String LJIIJ = "UnityGames";
                            public final String LJIIJJI = "UnityPlayers";
                            public final String LJIIL = "UnityCache";

                            @Override // X.AbstractC481060Imz
                            public final boolean LJIIIZ() {
                                return true;
                            }

                            @Override // X.AbstractC481060Imz
                            public final String LIZ(String appId2, String versionType2) {
                                Intrinsics.checkNotNullParameter(appId2, "appId");
                                Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                return AbstractC481060Imz.LIZIZ(C480980Imr.LIZLLL(this.LIZ), this.LJIIIZ, appId2, versionType2);
                            }

                            @Override // X.AbstractC481060Imz
                            public final String LIZJ(String appId2, String versionType2) {
                                Intrinsics.checkNotNullParameter(appId2, "appId");
                                Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                return AbstractC481060Imz.LIZIZ(LJI(), this.LJIIIZ, appId2, versionType2);
                            }

                            @Override // X.AbstractC481060Imz
                            public final String LIZLLL(String appId2, String versionType2) {
                                Intrinsics.checkNotNullParameter(appId2, "appId");
                                Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                return AbstractC481060Imz.LIZIZ(LJII(), this.LJIIIZ, appId2, versionType2);
                            }

                            @Override // X.AbstractC481060Imz
                            public final String LJ(String appId2, String versionType2) {
                                Intrinsics.checkNotNullParameter(appId2, "appId");
                                Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                return AbstractC481060Imz.LIZIZ(C480980Imr.LJI(this.LIZ), this.LJIIIZ, appId2, versionType2);
                            }

                            @Override // X.AbstractC481060Imz
                            public final String LJIIIIZZ(String appId2, String versionType2) {
                                Intrinsics.checkNotNullParameter(appId2, "appId");
                                Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                return AbstractC481060Imz.LIZIZ(LJII(), this.LJIIIZ, appId2, versionType2, this.LJIIL);
                            }

                            @Override // X.AbstractC481060Imz
                            public final String LJIILJJIL(String appId2, String versionType2) {
                                Intrinsics.checkNotNullParameter(appId2, "appId");
                                Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                return AbstractC481060Imz.LIZIZ(C481050Imy.LJIIJJI(), this.LJIIIZ, appId2, versionType2);
                            }

                            @Override // X.AbstractC481060Imz
                            public final String[] LJIIJJI(String appId2, String versionType2, String version2) {
                                Intrinsics.checkNotNullParameter(appId2, "appId");
                                Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                Intrinsics.checkNotNullParameter(version2, "version");
                                return new String[]{AbstractC481060Imz.LIZIZ(LJ(appId2, versionType2), version2, this.LJIIJJI), AbstractC481060Imz.LIZIZ(LJIIL(appId2, version2, versionType2), "sos")};
                            }

                            @Override // X.AbstractC481060Imz
                            public final String LJIIL(String appId2, String version2, String versionType2) {
                                Intrinsics.checkNotNullParameter(appId2, "appId");
                                Intrinsics.checkNotNullParameter(version2, "version");
                                Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                if (Intrinsics.areEqual(versionType2, "local")) {
                                    return AbstractC481060Imz.LIZIZ(LJII(), versionType2);
                                }
                                return AbstractC481060Imz.LIZIZ(LJ(appId2, versionType2), version2, this.LJIIJ, appId2);
                            }

                            @Override // X.AbstractC481060Imz
                            public final void LJIILIIL(String appId2, String versionType2, String version2) {
                                Intrinsics.checkNotNullParameter(appId2, "appId");
                                Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                Intrinsics.checkNotNullParameter(version2, "version");
                                C480980Imr.LJIIL(this.LIZ);
                                File file = new File(AbstractC481060Imz.LIZIZ(C480980Imr.LJI(this.LIZ), this.LJIIIZ, versionType2));
                                File file2 = new File(LJ(appId2, versionType2));
                                File file3 = new File(AbstractC481060Imz.LIZIZ(C480980Imr.LIZLLL(this.LIZ), this.LJIIIZ, versionType2));
                                File file4 = new File(LIZ(appId2, versionType2));
                                File file5 = new File(AbstractC481060Imz.LIZIZ(LJII(), this.LJIIIZ, versionType2));
                                File file6 = new File(LIZLLL(appId2, versionType2));
                                File file7 = new File(AbstractC481060Imz.LIZIZ(LJI(), this.LJIIIZ, versionType2));
                                File file8 = new File(LIZJ(appId2, versionType2));
                                File file9 = new File(LJIILJJIL(versionType2, appId2));
                                File file10 = new File(LJIILJJIL(appId2, versionType2));
                                if (file.exists()) {
                                    C480980Imr.LJIIJJI(file, file2);
                                }
                                if (file3.exists()) {
                                    C480980Imr.LJIIJJI(file3, file4);
                                }
                                if (file5.exists()) {
                                    C480980Imr.LJIIJJI(file5, file6);
                                }
                                if (file7.exists()) {
                                    C480980Imr.LJIIJJI(file7, file8);
                                }
                                if (file9.exists()) {
                                    C480980Imr.LJIIJJI(file9, file10);
                                }
                            }

                            @Override // X.AbstractC481060Imz
                            public final boolean LJFF(String appid, String version2, String versionType2, boolean z) {
                                Intrinsics.checkNotNullParameter(appid, "appid");
                                Intrinsics.checkNotNullParameter(version2, "version");
                                Intrinsics.checkNotNullParameter(versionType2, "versionType");
                                boolean zLJFF = super.LJFF(appid, version2, versionType2, z);
                                C472260IXd.LIZLLL(LJ(appid, versionType2), appid, versionType2, version2, z);
                                return zLJFF;
                            }
                        };
                    }
                } else {
                    abstractC481060Imz = new AbstractC481060Imz() { // from class: X.0In1
                        public final String LJIIIZ = "Unity";
                        public final String LJIIJ = "UnityCache";

                        @Override // X.AbstractC481060Imz
                        public final boolean LJIIIZ() {
                            return false;
                        }

                        @Override // X.AbstractC481060Imz
                        public final String LIZ(String appId2, String versionType2) {
                            Intrinsics.checkNotNullParameter(appId2, "appId");
                            Intrinsics.checkNotNullParameter(versionType2, "versionType");
                            return AbstractC481060Imz.LIZIZ(C480980Imr.LIZLLL(this.LIZ), this.LJIIIZ, appId2, versionType2);
                        }

                        @Override // X.AbstractC481060Imz
                        public final String LIZJ(String appId2, String versionType2) {
                            Intrinsics.checkNotNullParameter(appId2, "appId");
                            Intrinsics.checkNotNullParameter(versionType2, "versionType");
                            return AbstractC481060Imz.LIZIZ(LJI(), this.LJIIIZ, appId2, versionType2);
                        }

                        @Override // X.AbstractC481060Imz
                        public final String LIZLLL(String appId2, String versionType2) {
                            Intrinsics.checkNotNullParameter(appId2, "appId");
                            Intrinsics.checkNotNullParameter(versionType2, "versionType");
                            return AbstractC481060Imz.LIZIZ(LJII(), this.LJIIIZ, appId2, versionType2);
                        }

                        @Override // X.AbstractC481060Imz
                        public final String LJ(String appId2, String versionType2) {
                            Intrinsics.checkNotNullParameter(appId2, "appId");
                            Intrinsics.checkNotNullParameter(versionType2, "versionType");
                            return AbstractC481060Imz.LIZIZ(C480980Imr.LJI(this.LIZ), this.LJIIIZ, appId2, versionType2);
                        }

                        @Override // X.AbstractC481060Imz
                        public final String LJIIIIZZ(String appId2, String versionType2) {
                            Intrinsics.checkNotNullParameter(appId2, "appId");
                            Intrinsics.checkNotNullParameter(versionType2, "versionType");
                            return AbstractC481060Imz.LIZIZ(LJII(), this.LJIIIZ, appId2, versionType2, this.LJIIJ);
                        }

                        @Override // X.AbstractC481060Imz
                        public final String LJIILJJIL(String appId2, String versionType2) {
                            Intrinsics.checkNotNullParameter(appId2, "appId");
                            Intrinsics.checkNotNullParameter(versionType2, "versionType");
                            return AbstractC481060Imz.LIZIZ(C481050Imy.LJIIJJI(), this.LJIIIZ, appId2, versionType2);
                        }

                        @Override // X.AbstractC481060Imz
                        public final String[] LJIIJJI(String appId2, String versionType2, String version2) {
                            Intrinsics.checkNotNullParameter(appId2, "appId");
                            Intrinsics.checkNotNullParameter(versionType2, "versionType");
                            Intrinsics.checkNotNullParameter(version2, "version");
                            return new String[]{AbstractC481060Imz.LIZIZ(C481050Imy.LJIIIIZZ(), this.LJIIIZ, appId2, versionType2, version2)};
                        }

                        @Override // X.AbstractC481060Imz
                        public final String LJIIL(String appId2, String version2, String versionType2) {
                            Intrinsics.checkNotNullParameter(appId2, "appId");
                            Intrinsics.checkNotNullParameter(version2, "version");
                            Intrinsics.checkNotNullParameter(versionType2, "versionType");
                            if (Intrinsics.areEqual(versionType2, "local")) {
                                return AbstractC481060Imz.LIZIZ(LJII(), versionType2);
                            }
                            return AbstractC481060Imz.LIZIZ(LJ(appId2, versionType2), version2);
                        }

                        @Override // X.AbstractC481060Imz
                        public final void LJIILIIL(String appId2, String versionType2, String version2) {
                            Intrinsics.checkNotNullParameter(appId2, "appId");
                            Intrinsics.checkNotNullParameter(versionType2, "versionType");
                            Intrinsics.checkNotNullParameter(version2, "version");
                            C480980Imr.LJIIL(this.LIZ);
                            File file = new File(AbstractC481060Imz.LIZIZ(LJII(), versionType2, appId2));
                            File file2 = new File(LIZLLL(appId2, versionType2));
                            File file3 = new File(AbstractC481060Imz.LIZIZ(LJI(), versionType2, appId2));
                            File file4 = new File(LIZJ(appId2, versionType2));
                            File file5 = new File(AbstractC481060Imz.LIZIZ(C480980Imr.LJI(this.LIZ), versionType2, appId2));
                            File file6 = new File(LJ(appId2, versionType2));
                            File file7 = new File(AbstractC481060Imz.LIZIZ(C480980Imr.LIZLLL(this.LIZ), versionType2, appId2));
                            File file8 = new File(LIZ(appId2, versionType2));
                            File file9 = new File(AbstractC481060Imz.LIZIZ(C481050Imy.LJIIIIZZ(), versionType2, appId2));
                            File file10 = new File(LJIIJJI(appId2, versionType2, version2)[0]);
                            File file11 = new File(AbstractC481060Imz.LIZIZ(C481050Imy.LJIIJJI(), versionType2, appId2));
                            File file12 = new File(LJIILJJIL(appId2, versionType2));
                            if (file.exists() && !file2.exists()) {
                                C480980Imr.LJIIJJI(file, file2);
                            }
                            if (file3.exists() && !file4.exists()) {
                                C480980Imr.LJIIJJI(file3, file4);
                            }
                            if (file5.exists() && !file6.exists()) {
                                C480980Imr.LJIIJJI(file5, file6);
                            }
                            if (file7.exists() && !file8.exists()) {
                                C480980Imr.LJIIJJI(file7, file8);
                            }
                            if (file9.exists() && !file10.exists()) {
                                C480980Imr.LJIIJJI(file9, file10);
                            }
                            if (file11.exists() && !file12.exists()) {
                                C480980Imr.LJIIJJI(file11, file12);
                            }
                            File parentFile = file.getParentFile();
                            if (C480980Imr.LIZ(parentFile)) {
                                Intrinsics.checkNotNull(parentFile);
                                C480980Imr.LIZJ(parentFile);
                            }
                            File parentFile2 = file3.getParentFile();
                            if (C480980Imr.LIZ(parentFile2)) {
                                Intrinsics.checkNotNull(parentFile2);
                                C480980Imr.LIZJ(parentFile2);
                            }
                            File parentFile3 = file5.getParentFile();
                            if (C480980Imr.LIZ(parentFile3)) {
                                Intrinsics.checkNotNull(parentFile3);
                                C480980Imr.LIZJ(parentFile3);
                            }
                            File parentFile4 = file7.getParentFile();
                            if (C480980Imr.LIZ(parentFile4)) {
                                Intrinsics.checkNotNull(parentFile4);
                                C480980Imr.LIZJ(parentFile4);
                            }
                            File parentFile5 = file9.getParentFile();
                            if (C480980Imr.LIZ(parentFile5)) {
                                Intrinsics.checkNotNull(parentFile5);
                                C480980Imr.LIZJ(parentFile5);
                            }
                            File parentFile6 = file11.getParentFile();
                            if (C480980Imr.LIZ(parentFile6)) {
                                Intrinsics.checkNotNull(parentFile6);
                                C480980Imr.LIZJ(parentFile6);
                            }
                        }

                        @Override // X.AbstractC481060Imz
                        public final boolean LJFF(String appid, String version2, String versionType2, boolean z) {
                            Intrinsics.checkNotNullParameter(appid, "appid");
                            Intrinsics.checkNotNullParameter(version2, "version");
                            Intrinsics.checkNotNullParameter(versionType2, "versionType");
                            boolean zLJFF = super.LJFF(appid, version2, versionType2, z);
                            C472260IXd.LIZLLL(AbstractC481060Imz.LIZIZ(C481050Imy.LJIIIIZZ(), this.LJIIIZ, appid, versionType2), appid, versionType2, version2, z);
                            return zLJFF;
                        }
                    };
                }
            } else {
                abstractC481060Imz = new AbstractC481060Imz() { // from class: X.0In0
                    public final String LJIIIZ = "Unity";
                    public final String LJIIJ = "UnityCache";

                    @Override // X.AbstractC481060Imz
                    public final boolean LJIIIZ() {
                        return true;
                    }

                    @Override // X.AbstractC481060Imz
                    public final String LIZ(String appId2, String versionType2) {
                        Intrinsics.checkNotNullParameter(appId2, "appId");
                        Intrinsics.checkNotNullParameter(versionType2, "versionType");
                        return AbstractC481060Imz.LIZIZ(C480980Imr.LIZLLL(this.LIZ), this.LJIIIZ, appId2, versionType2);
                    }

                    @Override // X.AbstractC481060Imz
                    public final String LIZJ(String appId2, String versionType2) {
                        Intrinsics.checkNotNullParameter(appId2, "appId");
                        Intrinsics.checkNotNullParameter(versionType2, "versionType");
                        return AbstractC481060Imz.LIZIZ(LJI(), this.LJIIIZ, appId2, versionType2);
                    }

                    @Override // X.AbstractC481060Imz
                    public final String LIZLLL(String appId2, String versionType2) {
                        Intrinsics.checkNotNullParameter(appId2, "appId");
                        Intrinsics.checkNotNullParameter(versionType2, "versionType");
                        return AbstractC481060Imz.LIZIZ(LJII(), this.LJIIIZ, appId2, versionType2);
                    }

                    @Override // X.AbstractC481060Imz
                    public final String LJ(String appId2, String versionType2) {
                        Intrinsics.checkNotNullParameter(appId2, "appId");
                        Intrinsics.checkNotNullParameter(versionType2, "versionType");
                        return AbstractC481060Imz.LIZIZ(C480980Imr.LJI(this.LIZ), this.LJIIIZ, appId2, versionType2);
                    }

                    @Override // X.AbstractC481060Imz
                    public final String LJIIIIZZ(String appId2, String versionType2) {
                        Intrinsics.checkNotNullParameter(appId2, "appId");
                        Intrinsics.checkNotNullParameter(versionType2, "versionType");
                        return AbstractC481060Imz.LIZIZ(LJII(), this.LJIIIZ, appId2, versionType2, this.LJIIJ);
                    }

                    @Override // X.AbstractC481060Imz
                    public final String LJIILJJIL(String appId2, String versionType2) {
                        Intrinsics.checkNotNullParameter(appId2, "appId");
                        Intrinsics.checkNotNullParameter(versionType2, "versionType");
                        return AbstractC481060Imz.LIZIZ(C481050Imy.LJIIJJI(), this.LJIIIZ, appId2, versionType2);
                    }

                    @Override // X.AbstractC481060Imz
                    public final String[] LJIIJJI(String appId2, String versionType2, String version2) {
                        Intrinsics.checkNotNullParameter(appId2, "appId");
                        Intrinsics.checkNotNullParameter(versionType2, "versionType");
                        Intrinsics.checkNotNullParameter(version2, "version");
                        return new String[]{AbstractC481060Imz.LIZIZ(C481050Imy.LJIIIIZZ(), this.LJIIIZ, appId2, versionType2, version2)};
                    }

                    @Override // X.AbstractC481060Imz
                    public final String LJIIL(String appId2, String version2, String versionType2) {
                        Intrinsics.checkNotNullParameter(appId2, "appId");
                        Intrinsics.checkNotNullParameter(version2, "version");
                        Intrinsics.checkNotNullParameter(versionType2, "versionType");
                        if (Intrinsics.areEqual(versionType2, "local")) {
                            return AbstractC481060Imz.LIZIZ(LJII(), versionType2);
                        }
                        return AbstractC481060Imz.LIZIZ(LJ(appId2, versionType2), version2);
                    }

                    @Override // X.AbstractC481060Imz
                    public final void LJIILIIL(String appId2, String versionType2, String version2) {
                        Intrinsics.checkNotNullParameter(appId2, "appId");
                        Intrinsics.checkNotNullParameter(versionType2, "versionType");
                        Intrinsics.checkNotNullParameter(version2, "version");
                        C480980Imr.LJIIL(this.LIZ);
                        File file = new File(LIZLLL(versionType2, appId2));
                        File file2 = new File(LIZLLL(appId2, versionType2));
                        File file3 = new File(LIZJ(versionType2, appId2));
                        File file4 = new File(LIZJ(appId2, versionType2));
                        File file5 = new File(LJ(versionType2, appId2));
                        File file6 = new File(LJ(appId2, versionType2));
                        File file7 = new File(LIZ(versionType2, appId2));
                        File file8 = new File(LIZ(appId2, versionType2));
                        File file9 = new File(LJIIJJI(versionType2, appId2, version2)[0]);
                        File file10 = new File(LJIIJJI(appId2, versionType2, version2)[0]);
                        File file11 = new File(LJIILJJIL(versionType2, appId2));
                        File file12 = new File(LJIILJJIL(appId2, versionType2));
                        if (file.exists() && !file2.exists()) {
                            C480980Imr.LJIIJJI(file, file2);
                        }
                        if (file3.exists() && !file4.exists()) {
                            C480980Imr.LJIIJJI(file3, file4);
                        }
                        if (file5.exists() && !file6.exists()) {
                            C480980Imr.LJIIJJI(file5, file6);
                        }
                        if (file7.exists() && !file8.exists()) {
                            C480980Imr.LJIIJJI(file7, file8);
                        }
                        if (file9.exists() && !file10.exists()) {
                            C480980Imr.LJIIJJI(file9, file10);
                        }
                        if (file11.exists() && !file12.exists()) {
                            C480980Imr.LJIIJJI(file11, file12);
                        }
                        File parentFile = file.getParentFile();
                        if (C480980Imr.LIZ(parentFile)) {
                            Intrinsics.checkNotNull(parentFile);
                            C480980Imr.LIZJ(parentFile);
                        }
                        File parentFile2 = file3.getParentFile();
                        if (C480980Imr.LIZ(parentFile2)) {
                            Intrinsics.checkNotNull(parentFile2);
                            C480980Imr.LIZJ(parentFile2);
                        }
                        File parentFile3 = file5.getParentFile();
                        if (C480980Imr.LIZ(parentFile3)) {
                            Intrinsics.checkNotNull(parentFile3);
                            C480980Imr.LIZJ(parentFile3);
                        }
                        File parentFile4 = file7.getParentFile();
                        if (C480980Imr.LIZ(parentFile4)) {
                            Intrinsics.checkNotNull(parentFile4);
                            C480980Imr.LIZJ(parentFile4);
                        }
                        File parentFile5 = file9.getParentFile();
                        if (C480980Imr.LIZ(parentFile5)) {
                            Intrinsics.checkNotNull(parentFile5);
                            C480980Imr.LIZJ(parentFile5);
                        }
                        File parentFile6 = file11.getParentFile();
                        if (C480980Imr.LIZ(parentFile6)) {
                            Intrinsics.checkNotNull(parentFile6);
                            C480980Imr.LIZJ(parentFile6);
                        }
                    }

                    @Override // X.AbstractC481060Imz
                    public final boolean LJFF(String appid, String version2, String versionType2, boolean z) {
                        Intrinsics.checkNotNullParameter(appid, "appid");
                        Intrinsics.checkNotNullParameter(version2, "version");
                        Intrinsics.checkNotNullParameter(versionType2, "versionType");
                        boolean zLJFF = super.LJFF(appid, version2, versionType2, z);
                        C472260IXd.LIZLLL(AbstractC481060Imz.LIZIZ(C481050Imy.LJIIIIZZ(), this.LJIIIZ, appid, versionType2), appid, versionType2, version2, z);
                        return zLJFF;
                    }
                };
            }
            abstractC481060Imz.LJFF(appId, version, versionType, false);
            map.put(strRelease, abstractC481060Imz);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("unitynative paths key: ");
            sb4.append(strRelease);
            sb4.append(" new instance");
            BdpLogger.i("StarkPathHelper", StringBuilderCache.release(sb4));
            return abstractC481060Imz;
        }
    }

    public static String LIZIZ(GameEngineVersion gameEngineVersion, String appId, String version, String versionType, String parentDir, String subDir) {
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(parentDir, "parentDir");
        Intrinsics.checkNotNullParameter(subDir, "subDir");
        AbstractC481060Imz abstractC481060ImzLJIIIZ = LJIIIZ(gameEngineVersion, appId, version, versionType);
        String[] strArr = {subDir};
        abstractC481060ImzLJIIIZ.getClass();
        return AbstractC481060Imz.LIZIZ(parentDir, strArr);
    }
}
