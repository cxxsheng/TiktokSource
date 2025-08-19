package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.GameInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Imp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480960Imp {
    public static final Map<GameInfo, AbstractC481130In6> LIZ = new LinkedHashMap();

    public static AbstractC481130In6 LIZ(GameInfo gameInfo) {
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        C472300IXh c472300IXh = C472290IXg.LIZ;
        C472300IXh c472300IXhLIZ = C472290IXg.LIZ(gameInfo.getEngine());
        Map<GameInfo, AbstractC481130In6> map = LIZ;
        if (map.containsKey(gameInfo)) {
            Object obj = ((LinkedHashMap) map).get(gameInfo);
            Intrinsics.checkNotNull(obj);
            return (AbstractC481130In6) obj;
        }
        GameEngineVersion gameEngineVersion = c472300IXhLIZ.LIZJ;
        if (gameEngineVersion == GameEngineVersion.Unity2019_4_4_LTS_Multipack) {
            final String appid = gameInfo.getAppid();
            final String versionType = gameInfo.getVersionType();
            final String version = gameInfo.getVersion();
            C481160In9 c481160In9 = new C481160In9(appid, versionType, version) { // from class: X.0Imu
                @Override // X.C481160In9, X.AbstractC481130In6
                public final List<C481020Imv> LJIIZILJ() {
                    this.LJIJJ = new ArrayList<>();
                    if (LJIILJJIL().length != 0) {
                        C481020Imv c481020Imv = new C481020Imv();
                        c481020Imv.LIZ = LJIILJJIL()[0];
                        ArrayList<C481020Imv> arrayList = this.LJIJJ;
                        if (arrayList != null) {
                            arrayList.add(c481020Imv);
                        }
                    }
                    ArrayList<C481020Imv> arrayList2 = this.LJIJJ;
                    Intrinsics.checkNotNull(arrayList2);
                    return arrayList2;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(GameEngineVersion.Unity2019_4_4_LTS_Multipack, appid, versionType, version);
                    Intrinsics.checkNotNullParameter(appid, "appid");
                    Intrinsics.checkNotNullParameter(versionType, "versionType");
                    Intrinsics.checkNotNullParameter(version, "version");
                }
            };
            map.put(gameInfo, c481160In9);
            return c481160In9;
        }
        if (gameEngineVersion == GameEngineVersion.UnityInstantGame_0_1_5a) {
            final String appid2 = gameInfo.getAppid();
            final String versionType2 = gameInfo.getVersionType();
            final String version2 = gameInfo.getVersion();
            AbstractC481130In6 abstractC481130In6 = new AbstractC481130In6(appid2, versionType2, version2) { // from class: X.0In7
                public final String LJIILL;
                public List<C481020Imv> LJIILLIIL;
                public ArrayList<C481020Imv> LJIIZILJ;
                public List<C481020Imv> LJIJ;
                public List<C481020Imv> LJIJI;
                public ArrayList<C481020Imv> LJIJJ;
                public ArrayList<C481020Imv> LJIJJLI;

                @Override // X.AbstractC481130In6
                public final void LIZJ() {
                    LJIIJ();
                }

                @Override // X.AbstractC481130In6
                public final void LJII() {
                    LJIIJ();
                    LJIIIZ();
                    LJIIIIZZ();
                    LIZIZ(GeckoXAdapter.INVALID_BUCKET_ID);
                }

                @Override // X.AbstractC481130In6
                public final void LJIJI() {
                    LJIIJ();
                    LJIIIZ();
                    LJIIIIZZ();
                }

                @Override // X.AbstractC481130In6
                public final List<C481020Imv> LJIILL() {
                    ArrayList<C481020Imv> arrayList = this.LJIJJLI;
                    if (arrayList == null) {
                        C481020Imv c481020Imv = new C481020Imv();
                        c481020Imv.LIZ = this.LJIIJ;
                        ArrayList<C481020Imv> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv);
                        this.LJIJJLI = arrayListArrayListOf;
                        Intrinsics.checkNotNull(arrayListArrayListOf);
                        return arrayListArrayListOf;
                    }
                    Intrinsics.checkNotNull(arrayList);
                    return arrayList;
                }

                @Override // X.AbstractC481130In6
                public final List<C481020Imv> LJIIZILJ() {
                    this.LJIJJ = new ArrayList<>();
                    int length = LJIILJJIL().length;
                    for (int i = 0; i < length; i++) {
                        C481020Imv c481020Imv = new C481020Imv();
                        c481020Imv.LIZ = LJIILJJIL()[i];
                        ArrayList<C481020Imv> arrayList = this.LJIJJ;
                        if (arrayList != null) {
                            arrayList.add(c481020Imv);
                        }
                    }
                    ArrayList<C481020Imv> arrayList2 = this.LJIJJ;
                    Intrinsics.checkNotNull(arrayList2);
                    return arrayList2;
                }

                @Override // X.AbstractC481130In6
                public final List<C481020Imv> LJIJ() {
                    List<C481020Imv> list = this.LJIILLIIL;
                    if (list == null) {
                        C481020Imv c481020Imv = new C481020Imv();
                        File file = this.LJII;
                        if (file == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPackageDirV2");
                            file = null;
                        }
                        c481020Imv.LIZ = file;
                        c481020Imv.LIZIZ = new String[]{"sos"};
                        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv);
                        this.LJIILLIIL = arrayListArrayListOf;
                        Intrinsics.checkNotNull(arrayListArrayListOf);
                        return arrayListArrayListOf;
                    }
                    Intrinsics.checkNotNull(list);
                    return list;
                }

                @Override // X.AbstractC481130In6
                public final List<C481020Imv> LJIJJ() {
                    List<C481020Imv> list = this.LJIJI;
                    if (list == null) {
                        C481020Imv c481020Imv = new C481020Imv();
                        File file = this.LJFF;
                        if (file == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mExternalCacheDir");
                            file = null;
                        }
                        c481020Imv.LIZ = file;
                        c481020Imv.LIZIZ = new String[]{"UnityShaderCache"};
                        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv);
                        this.LJIJI = arrayListArrayListOf;
                        Intrinsics.checkNotNull(arrayListArrayListOf);
                        return arrayListArrayListOf;
                    }
                    Intrinsics.checkNotNull(list);
                    return list;
                }

                @Override // X.AbstractC481130In6
                public final List<C481020Imv> LJIL() {
                    List<C481020Imv> list = this.LJIJ;
                    if (list == null) {
                        C481020Imv c481020Imv = new C481020Imv();
                        File file = this.LJIIIZ;
                        if (file == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mUserdataDir");
                            file = null;
                        }
                        c481020Imv.LIZ = file;
                        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv);
                        this.LJIJ = arrayListArrayListOf;
                        Intrinsics.checkNotNull(arrayListArrayListOf);
                        return arrayListArrayListOf;
                    }
                    Intrinsics.checkNotNull(list);
                    return list;
                }

                @Override // X.AbstractC481130In6
                public final List<C481020Imv> LIZ() {
                    ArrayList<C481020Imv> arrayList = this.LJIIZILJ;
                    if (arrayList == null) {
                        C481020Imv c481020Imv = new C481020Imv();
                        File file = this.LJ;
                        File file2 = null;
                        if (file == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mExternalFilesDir");
                            file = null;
                        }
                        c481020Imv.LIZ = file;
                        c481020Imv.LIZIZ = new String[]{"UnityCache"};
                        C481020Imv c481020Imv2 = new C481020Imv();
                        File file3 = this.LJFF;
                        if (file3 != null) {
                            file2 = file3;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("mExternalCacheDir");
                        }
                        c481020Imv2.LIZ = new File(file2, "UnityShaderCache");
                        ArrayList<C481020Imv> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv, c481020Imv2);
                        this.LJIIZILJ = arrayListArrayListOf;
                        Intrinsics.checkNotNull(arrayListArrayListOf);
                        return arrayListArrayListOf;
                    }
                    Intrinsics.checkNotNull(arrayList);
                    return arrayList;
                }

                @Override // X.AbstractC481130In6
                public final long LJIJJLI() {
                    long jLJIIL;
                    long jLJIILIIL = AbstractC481130In6.LJIILIIL(LIZ());
                    long jLJIILIIL2 = AbstractC481130In6.LJIILIIL(LJIJJ());
                    long jLJIILIIL3 = AbstractC481130In6.LJIILIIL(LJIIZILJ());
                    long jLJIILIIL4 = AbstractC481130In6.LJIILIIL(LJIJ());
                    long jLJIILIIL5 = AbstractC481130In6.LJIILIIL(LJIL());
                    long jLJIILIIL6 = AbstractC481130In6.LJIILIIL(LJIILL());
                    File file = this.LJIIIIZZ;
                    if (file != null) {
                        jLJIIL = AbstractC481130In6.LJIIL(file);
                    } else {
                        jLJIIL = 0;
                    }
                    long j = jLJIILIIL + jLJIILIIL2 + jLJIILIIL3 + jLJIILIIL4 + jLJIILIIL5 + jLJIILIIL6 + jLJIIL;
                    BdpLogger.i(this.LJIILL, "totalDiskSize [" + this.LJIIJJI + ", " + this.LJIILIIL + ", " + this.LJIIL + "]: " + (j * 9.536743E-7f) + "M (cache:" + (jLJIILIIL * 9.536743E-7f) + "M temp:" + (jLJIILIIL2 * 9.536743E-7f) + "M lib:" + (jLJIILIIL3 * 9.536743E-7f) + "M package:" + (jLJIILIIL4 * 9.536743E-7f) + "M userdata:" + (jLJIILIIL5 * 9.536743E-7f) + "M hdRes: " + (jLJIILIIL6 * 9.536743E-7f) + "M ucshared: " + (jLJIIL * 9.536743E-7f) + "M)");
                    return j;
                }

                @Override // X.AbstractC481130In6
                public final void LIZIZ(String latestVersion) {
                    Intrinsics.checkNotNullParameter(latestVersion, "latestVersion");
                    File file = this.LIZJ;
                    if (file == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFilesDir");
                        file = null;
                    }
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "mFilesDir.absolutePath");
                    C473770IbE.LIZ(latestVersion, absolutePath);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(GameEngineVersion.UnityInstantGame_0_1_5a, appid2, versionType2, version2);
                    Intrinsics.checkNotNullParameter(appid2, "appid");
                    Intrinsics.checkNotNullParameter(versionType2, "versionType");
                    Intrinsics.checkNotNullParameter(version2, "version");
                    this.LJIILL = "StarkClean-IGCleaner";
                }

                @Override // X.AbstractC481130In6
                public final void LJIILLIIL(GameEngineVersion engineVersion, String appid3, String versionType3, String version3) {
                    Intrinsics.checkNotNullParameter(engineVersion, "engineVersion");
                    Intrinsics.checkNotNullParameter(appid3, "appid");
                    Intrinsics.checkNotNullParameter(versionType3, "versionType");
                    Intrinsics.checkNotNullParameter(version3, "version");
                    AbstractC481060Imz abstractC481060ImzLJIIIZ = C481050Imy.LJIIIZ(engineVersion, appid3, version3, versionType3);
                    this.LIZJ = new File(abstractC481060ImzLJIIIZ.LJ(appid3, versionType3), appid3);
                    this.LIZLLL = new File(abstractC481060ImzLJIIIZ.LIZ(appid3, versionType3), appid3);
                    this.LJ = new File(abstractC481060ImzLJIIIZ.LIZLLL(appid3, versionType3), appid3);
                    this.LJFF = new File(abstractC481060ImzLJIIIZ.LIZJ(appid3, versionType3), appid3);
                    String[] strArrLJIIJJI = abstractC481060ImzLJIIIZ.LJIIJJI(appid3, versionType3, version3);
                    int length = strArrLJIIJJI.length;
                    File[] fileArr = new File[length];
                    for (int i = 0; i < length; i++) {
                        fileArr[i] = new File(strArrLJIIJJI[i]);
                    }
                    this.LJI = fileArr;
                    this.LJII = new File(abstractC481060ImzLJIIIZ.LJIIL(appid3, version3, versionType3));
                    this.LJIIIZ = new File(abstractC481060ImzLJIIIZ.LJIILJJIL(appid3, versionType3));
                    this.LJIIJ = new File(abstractC481060ImzLJIIIZ.LJIIIIZZ(appid3, versionType3));
                }
            };
            map.put(gameInfo, abstractC481130In6);
            return abstractC481130In6;
        }
        if (gameEngineVersion != GameEngineVersion.UnityWebGL_Unity2019_4_4_LTS && gameEngineVersion != GameEngineVersion.GodotWebGL_3_x) {
            C481160In9 c481160In92 = new C481160In9(GameEngineVersion.Unity2019_4_4_LTS, gameInfo.getAppid(), gameInfo.getVersionType(), gameInfo.getVersion());
            map.put(gameInfo, c481160In92);
            return c481160In92;
        }
        final String appid3 = gameInfo.getAppid();
        final String versionType3 = gameInfo.getVersionType();
        final String version3 = gameInfo.getVersion();
        AbstractC481130In6 abstractC481130In62 = new AbstractC481130In6(appid3, versionType3, version3) { // from class: X.0In8
            public final String LJIILL;
            public List<C481020Imv> LJIILLIIL;
            public ArrayList<C481020Imv> LJIIZILJ;
            public List<C481020Imv> LJIJ;
            public List<C481020Imv> LJIJI;
            public ArrayList<C481020Imv> LJIJJ;

            @Override // X.AbstractC481130In6
            public final void LIZJ() {
                LJIIJ();
            }

            @Override // X.AbstractC481130In6
            public final List<C481020Imv> LJIILL() {
                return new ArrayList();
            }

            @Override // X.AbstractC481130In6
            public final void LJIJI() {
                LJIIIIZZ();
                LJIIJ();
            }

            @Override // X.AbstractC481130In6
            public final void LJII() {
                LIZIZ(GeckoXAdapter.INVALID_BUCKET_ID);
                LJIIJJI();
                LJIIIIZZ();
                LJIIJ();
            }

            @Override // X.AbstractC481130In6
            public final List<C481020Imv> LIZ() {
                ArrayList<C481020Imv> arrayList = this.LJIIZILJ;
                if (arrayList == null) {
                    C481020Imv c481020Imv = new C481020Imv();
                    File file = this.LIZLLL;
                    if (file == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCacheDir");
                        file = null;
                    }
                    c481020Imv.LIZ = file;
                    ArrayList<C481020Imv> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv);
                    this.LJIIZILJ = arrayListArrayListOf;
                    Intrinsics.checkNotNull(arrayListArrayListOf);
                    return arrayListArrayListOf;
                }
                Intrinsics.checkNotNull(arrayList);
                return arrayList;
            }

            @Override // X.AbstractC481130In6
            public final List<C481020Imv> LJIIZILJ() {
                this.LJIJJ = new ArrayList<>();
                for (File file : LJIILJJIL()) {
                    C481020Imv c481020Imv = new C481020Imv();
                    c481020Imv.LIZ = file;
                    ArrayList<C481020Imv> arrayList = this.LJIJJ;
                    if (arrayList != null) {
                        arrayList.add(c481020Imv);
                    }
                }
                ArrayList<C481020Imv> arrayList2 = this.LJIJJ;
                Intrinsics.checkNotNull(arrayList2);
                return arrayList2;
            }

            @Override // X.AbstractC481130In6
            public final List<C481020Imv> LJIJ() {
                List<C481020Imv> list = this.LJIILLIIL;
                if (list == null) {
                    C481020Imv c481020Imv = new C481020Imv();
                    File file = this.LJII;
                    if (file == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPackageDirV2");
                        file = null;
                    }
                    c481020Imv.LIZ = file;
                    ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv);
                    this.LJIILLIIL = arrayListArrayListOf;
                    Intrinsics.checkNotNull(arrayListArrayListOf);
                    return arrayListArrayListOf;
                }
                Intrinsics.checkNotNull(list);
                return list;
            }

            @Override // X.AbstractC481130In6
            public final List<C481020Imv> LJIJJ() {
                List<C481020Imv> list = this.LJIJI;
                if (list == null) {
                    C481020Imv c481020Imv = new C481020Imv();
                    c481020Imv.LIZ = new File(((IBdpWebGLService) BdpManager.getInst().getService(IBdpWebGLService.class)).getTempDir(this.LIZ, this.LIZIZ));
                    ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv);
                    this.LJIJI = arrayListArrayListOf;
                    Intrinsics.checkNotNull(arrayListArrayListOf);
                    return arrayListArrayListOf;
                }
                Intrinsics.checkNotNull(list);
                return list;
            }

            @Override // X.AbstractC481130In6
            public final List<C481020Imv> LJIL() {
                List<C481020Imv> list = this.LJIJ;
                if (list == null) {
                    C481020Imv c481020Imv = new C481020Imv();
                    File file = this.LJIIIZ;
                    if (file == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mUserdataDir");
                        file = null;
                    }
                    c481020Imv.LIZ = file;
                    ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv);
                    this.LJIJ = arrayListArrayListOf;
                    Intrinsics.checkNotNull(arrayListArrayListOf);
                    return arrayListArrayListOf;
                }
                Intrinsics.checkNotNull(list);
                return list;
            }

            @Override // X.AbstractC481130In6
            public final long LJIJJLI() {
                long jLJIILIIL = AbstractC481130In6.LJIILIIL(LIZ());
                long jLJIILIIL2 = AbstractC481130In6.LJIILIIL(LJIJJ());
                long jLJIILIIL3 = AbstractC481130In6.LJIILIIL(LJIIZILJ());
                long jLJIILIIL4 = AbstractC481130In6.LJIILIIL(LJIJ());
                long jLJIILIIL5 = AbstractC481130In6.LJIILIIL(LJIL());
                long j = jLJIILIIL + jLJIILIIL2 + jLJIILIIL3 + jLJIILIIL4 + jLJIILIIL5;
                String str = this.LJIILL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("totalDiskSize [");
                sb.append(this.LJIIJJI);
                sb.append(", ");
                sb.append(this.LJIILIIL);
                sb.append(", ");
                sb.append(this.LJIIL);
                sb.append("]: ");
                sb.append(j * 9.536743E-7f);
                sb.append("M (cache:");
                sb.append(jLJIILIIL * 9.536743E-7f);
                sb.append("M temp:");
                sb.append(jLJIILIIL2 * 9.536743E-7f);
                sb.append("M lib:");
                sb.append(jLJIILIIL3 * 9.536743E-7f);
                sb.append("M package:");
                sb.append(jLJIILIIL4 * 9.536743E-7f);
                sb.append("M userdata:");
                sb.append(jLJIILIIL5 * 9.536743E-7f);
                sb.append("M)");
                BdpLogger.i(str, StringBuilderCache.release(sb));
                return j;
            }

            @Override // X.AbstractC481130In6
            public final void LIZIZ(String latestVersion) {
                Intrinsics.checkNotNullParameter(latestVersion, "latestVersion");
                File file = this.LIZJ;
                if (file == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFilesDir");
                    file = null;
                }
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "mFilesDir.absolutePath");
                C473770IbE.LIZ(latestVersion, C480980Imr.LIZIZ(absolutePath, "package"));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GameEngineVersion.UnityWebGL_Unity2019_4_4_LTS, appid3, versionType3, version3);
                Intrinsics.checkNotNullParameter(appid3, "appId");
                Intrinsics.checkNotNullParameter(versionType3, "versionType");
                Intrinsics.checkNotNullParameter(version3, "version");
                this.LJIILL = "StarkClean-WebGLGameCleaner";
            }

            @Override // X.AbstractC481130In6
            public final void LJIILLIIL(GameEngineVersion engineVersion, String appid4, String versionType4, String version4) {
                Intrinsics.checkNotNullParameter(engineVersion, "engineVersion");
                Intrinsics.checkNotNullParameter(appid4, "appid");
                Intrinsics.checkNotNullParameter(versionType4, "versionType");
                Intrinsics.checkNotNullParameter(version4, "version");
                ((IBdpWebGLService) BdpManager.getInst().getService(IBdpWebGLService.class)).initWebGLPath(appid4, versionType4, version4);
                IBdpWebGLService iBdpWebGLService = (IBdpWebGLService) BdpManager.getInst().getService(IBdpWebGLService.class);
                this.LIZLLL = new File(iBdpWebGLService.getCacheDir(appid4, versionType4));
                this.LJ = new File(iBdpWebGLService.getExternalFileDir(appid4, versionType4));
                this.LJFF = new File(iBdpWebGLService.getCacheDir(appid4, versionType4));
                this.LJI = new File[]{new File(iBdpWebGLService.getLibraryDir())};
                this.LJII = new File(iBdpWebGLService.getPackageDir(appid4, versionType4, version4));
                this.LJIIIZ = new File(iBdpWebGLService.getUserDir(appid4, versionType4));
                this.LIZJ = new File(iBdpWebGLService.getFilesDir(appid4, versionType4));
            }
        };
        map.put(gameInfo, abstractC481130In62);
        return abstractC481130In62;
    }
}
