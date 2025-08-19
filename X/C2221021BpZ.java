package X;

import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.ies.security.deeplink.impl.DeeplinkPrefetchImpl;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.IFileCacheManagerService;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.setting.ab.PlatformDiskManagerExperiment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221021BpZ {
    public static boolean LJ;
    public static final IStorageManagerService LIZ = StorageManagerService.LIZ();
    public static final IFileCacheManagerService LIZIZ = FileCacheManagerServiceImpl.LJIIJ();
    public static final int LIZJ = 300000;
    public static final Map<String, Long> LIZLLL = new LinkedHashMap();
    public static String LJFF = "default";
    public static String LJI = "douyin";

    public static long LIZ(long j) {
        if (0 > j || j > 21474836480L) {
            return 427819008L;
        }
        return j;
    }

    public static void LJIIIZ() {
        LJ = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "cancelclean");
        eventMapBuilderNewBuilder.appendParam("enter_from", LJFF);
        eventMapBuilderNewBuilder.appendParam("package", LJI);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C437301gG.LIZ(mapBuilder);
    }

    public static void LJIIJ() {
        LJ = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "cancelscan");
        eventMapBuilderNewBuilder.appendParam("enter_from", LJFF);
        eventMapBuilderNewBuilder.appendParam("package", LJI);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C437301gG.LIZ(mapBuilder);
    }

    public static long LJ(int i) {
        if (i == 1) {
            return C2221031Bpa.LIZIZ().getLong("remote_scan_cache_size", 0L);
        }
        return C2221031Bpa.LIZIZ().getLong("remote_deep_scan_cache_size", 0L);
    }

    public static long LIZLLL(int i) {
        if (i == 1) {
            return C2221031Bpa.LIZ();
        }
        return C2221031Bpa.LIZ() + C2221031Bpa.LIZIZ().getLong("scan_offline_size", 0L) + C2221031Bpa.LIZIZ().getLong("scan_draft_size", 0L) + C2221031Bpa.LIZIZ().getLong("scan_im_size", 0L);
    }

    public static List LJI(int i) {
        String module;
        String module2;
        LIZIZ.registerStorage();
        List<InterfaceC2221041Bpb> storageList = LIZ.getStorageList();
        if (storageList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : storageList) {
            InterfaceC2221041Bpb interfaceC2221041Bpb = (InterfaceC2221041Bpb) obj;
            if (i == 1) {
                if (interfaceC2221041Bpb != null) {
                    module = interfaceC2221041Bpb.getModule();
                } else {
                    module = null;
                }
                if (!Intrinsics.areEqual("CACHE", module)) {
                    if (interfaceC2221041Bpb != null) {
                        module2 = interfaceC2221041Bpb.getModule();
                    } else {
                        module2 = null;
                    }
                    if (Intrinsics.areEqual("RESOURCE", module2)) {
                    }
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static boolean LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        LJFF = BRAND;
        LJI = String.valueOf(context.getPackageManager().getNameForUid(Binder.getCallingUid()));
        boolean z = DeeplinkPrefetchImpl.LIZJ().LIZIZ(new C1238980iEn(Uri.parse("snssdk1128://setting/diskManager?enter_from=vivo&cache_size=200&cache_size_clone=100"), Boolean.FALSE), "DEEPLINK").LJIIJ;
        boolean zBooleanValue = ((Boolean) PlatformDiskManagerExperiment.LIZ.getValue()).booleanValue();
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "checkEnable");
        eventMapBuilderNewBuilder.appendParam("enter_from", LJFF);
        eventMapBuilderNewBuilder.appendParam("platform_disk_manager_enable", Boolean.valueOf(zBooleanValue));
        eventMapBuilderNewBuilder.appendParam("is_login", Boolean.valueOf(zIsLogin));
        eventMapBuilderNewBuilder.appendParam("package", LJI);
        eventMapBuilderNewBuilder.appendParam("deeplink_allow", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("platform_disk_manager_enable", Boolean.valueOf(zBooleanValue));
        eventMapBuilderNewBuilder.appendParam("is_login", Boolean.valueOf(zIsLogin));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C437301gG.LIZ(mapBuilder);
        if (z && zBooleanValue && zIsLogin) {
            return true;
        }
        return false;
    }

    public static void LJIIJJI(int i, long j) {
        if (i == 1) {
            C2221031Bpa.LIZIZ().storeLong("remote_scan_cache_size", j);
            C2221031Bpa.LIZIZ().storeLong("remote_scan_time", System.currentTimeMillis());
        } else {
            C2221031Bpa.LIZIZ().storeLong("remote_deep_scan_cache_size", j);
            C2221031Bpa.LIZIZ().storeLong("remote_deep_scan_time", System.currentTimeMillis());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LJFF(int r19, X.InterfaceC2221051Bpc r20) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2221021BpZ.LJFF(int, X.1Bpc):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0117  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r18, X.InterfaceC2221061Bpd r19) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2221021BpZ.LIZIZ(java.lang.String, X.1Bpd):void");
    }

    public static long LIZJ(int i, InterfaceC2221051Bpc interfaceC2221051Bpc) {
        long j;
        long jLJFF;
        long jLJFF2;
        long jLJFF3;
        long jLJFF4;
        LJ = false;
        if (interfaceC2221051Bpc != null) {
            interfaceC2221051Bpc.LJ();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = C2221031Bpa.LIZIZ().getLong("clean_time", 0L);
        long j3 = C2221031Bpa.LIZIZ().getLong("remote_clean_time", 0L);
        long j4 = C2221031Bpa.LIZIZ().getLong("scan_time", 0L);
        if (i == 1) {
            j = C2221031Bpa.LIZIZ().getLong("remote_scan_time", 0L);
        } else {
            j = C2221031Bpa.LIZIZ().getLong("remote_deep_scan_time", 0L);
        }
        if (j > 0) {
            if (j2 > j) {
                if (jCurrentTimeMillis - j2 < LIZJ) {
                    if (i == 2) {
                        jLJFF4 = C2221031Bpa.LIZIZ().getLong("scan_offline_size", 0L) + C2221031Bpa.LIZIZ().getLong("scan_draft_size", 0L) + C2221031Bpa.LIZIZ().getLong("scan_im_size", 0L) + 0;
                    } else {
                        jLJFF4 = 0;
                    }
                    if (interfaceC2221051Bpc != null) {
                        interfaceC2221051Bpc.LJI(100, jLJFF4, "aweme");
                        interfaceC2221051Bpc.LJFF(LIZ(jLJFF4));
                    }
                } else {
                    jLJFF4 = LJFF(i, interfaceC2221051Bpc);
                    if (j4 > 0 && j2 < j4 && j3 < j4 && jLJFF4 < LIZLLL(i) && i == 2) {
                        jLJFF4 = LIZLLL(i);
                    }
                    if (interfaceC2221051Bpc != null) {
                        interfaceC2221051Bpc.LJFF(LIZ(jLJFF4));
                    }
                }
                LJIIJJI(i, jLJFF4);
                return jLJFF4;
            }
            if (j3 > j) {
                if (jCurrentTimeMillis - j3 < LIZJ) {
                    if (j4 > 0 && j2 < j4 && i == 2) {
                        jLJFF3 = LIZLLL(i) - C2221031Bpa.LIZIZ().getLong("remote_clean_size", 0L);
                        if (jLJFF3 < 0) {
                            jLJFF3 = 0;
                        }
                    } else {
                        jLJFF3 = 0;
                    }
                    if (interfaceC2221051Bpc != null) {
                        interfaceC2221051Bpc.LJI(100, jLJFF3, "aweme");
                        interfaceC2221051Bpc.LJFF(LIZ(jLJFF3));
                    }
                } else {
                    jLJFF3 = LJFF(i, interfaceC2221051Bpc);
                    if (j4 > 0 && j2 < j4 && j3 < j4 && jLJFF3 < LIZLLL(i) && i == 2) {
                        jLJFF3 = LIZLLL(i);
                    }
                    if (interfaceC2221051Bpc != null) {
                        interfaceC2221051Bpc.LJFF(LIZ(jLJFF3));
                    }
                }
                LJIIJJI(i, jLJFF3);
                return jLJFF3;
            }
            if (jCurrentTimeMillis - j < LIZJ) {
                long jLJ = LJ(i);
                if (j4 > 0 && j2 < j4 && j3 < j4 && jLJ < LIZLLL(i) && i == 2) {
                    jLJ = LIZLLL(i);
                }
                if (interfaceC2221051Bpc != null) {
                    interfaceC2221051Bpc.LJI(100, jLJ, "aweme");
                    interfaceC2221051Bpc.LJFF(LIZ(jLJ));
                }
                LJIIJJI(i, jLJ);
                return jLJ;
            }
            long jLJFF5 = LJFF(i, interfaceC2221051Bpc);
            if (j4 > 0 && j2 < j4 && j3 < j4 && jLJFF5 < LIZLLL(i) && i == 2) {
                jLJFF5 = LIZLLL(i);
            }
            if (interfaceC2221051Bpc != null) {
                interfaceC2221051Bpc.LJFF(LIZ(jLJFF5));
            }
            LJIIJJI(i, jLJFF5);
            return jLJFF5;
        }
        if (j4 > 0 && i == 2) {
            if (j2 > j4) {
                if (jCurrentTimeMillis - j2 < LIZJ) {
                    if (interfaceC2221051Bpc != null) {
                        interfaceC2221051Bpc.LJI(100, 0L, "aweme");
                        interfaceC2221051Bpc.LJFF(LIZ(0L));
                    }
                    jLJFF2 = 0;
                } else {
                    jLJFF2 = LJFF(i, interfaceC2221051Bpc);
                    if (interfaceC2221051Bpc != null) {
                        interfaceC2221051Bpc.LJFF(LIZ(jLJFF2));
                    }
                }
                LJIIJJI(i, jLJFF2);
                return jLJFF2;
            }
            if (j3 > j4) {
                if (jCurrentTimeMillis - j3 < LIZJ) {
                    jLJFF = LIZLLL(i) - C2221031Bpa.LIZIZ().getLong("remote_clean_size", 0L);
                    if (interfaceC2221051Bpc != null) {
                        interfaceC2221051Bpc.LJI(100, jLJFF, "aweme");
                        interfaceC2221051Bpc.LJFF(LIZ(jLJFF));
                    }
                } else {
                    jLJFF = LJFF(i, interfaceC2221051Bpc);
                    long jLIZLLL = LIZLLL(i) - C2221031Bpa.LIZIZ().getLong("remote_clean_size", 0L);
                    if (jLIZLLL > jLJFF) {
                        jLJFF = jLIZLLL;
                    }
                    if (interfaceC2221051Bpc != null) {
                        interfaceC2221051Bpc.LJFF(LIZ(jLJFF));
                    }
                }
                LJIIJJI(i, jLJFF);
                return jLJFF;
            }
            if (jCurrentTimeMillis - j4 < LIZJ) {
                long jLIZLLL2 = LIZLLL(i);
                if (interfaceC2221051Bpc != null) {
                    interfaceC2221051Bpc.LJI(100, jLIZLLL2, "aweme");
                    interfaceC2221051Bpc.LJFF(LIZ(jLIZLLL2));
                }
                LJIIJJI(i, jLIZLLL2);
                return jLIZLLL2;
            }
            long jLJFF6 = LJFF(i, interfaceC2221051Bpc);
            if (jLJFF6 < C2221031Bpa.LIZ()) {
                jLJFF6 = C2221031Bpa.LIZ();
            }
            LJIIJJI(i, jLJFF6);
            if (interfaceC2221051Bpc != null) {
                interfaceC2221051Bpc.LJFF(LIZ(jLJFF6));
            }
            return jLJFF6;
        }
        long jLJFF7 = LJFF(i, interfaceC2221051Bpc);
        if (interfaceC2221051Bpc != null) {
            interfaceC2221051Bpc.LJFF(LIZ(jLJFF7));
        }
        LJIIJJI(i, jLJFF7);
        return jLJFF7;
    }

    public static void LJIIIIZZ(long j, long j2, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        eventMapBuilderNewBuilder.appendParam("enter_from", LJFF);
        eventMapBuilderNewBuilder.appendParam("size", j);
        eventMapBuilderNewBuilder.appendParam("package", LJI);
        eventMapBuilderNewBuilder.appendParam("measure_time", j2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C437301gG.LIZ(mapBuilder);
    }
}
