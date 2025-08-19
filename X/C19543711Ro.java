package X;

import android.content.Context;
import android.os.SystemClock;
import android.util.LruCache;
import com.bytedance.android.gamecp.base.core.service.depend.PackageType;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.GameStatusCacheHelper;
import com.bytedance.android.gamecp.common.utils.PkgInstallChecker;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11Ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19543711Ro {
    public static final Map<String, C19545211Sd> LIZ = new LinkedHashMap();

    public static Map LJFF(String str) {
        if (str != null && str.length() != 0) {
            Context contextLIZLLL = C826900WPd.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(contextLIZLLL, "getContext(...)");
            return LJI(contextLIZLLL, (C19545211Sd) ((LinkedHashMap) LIZ).get(str));
        }
        return null;
    }

    public static List LJIIIZ(String supportPkgJsonString) {
        Intrinsics.checkNotNullParameter(supportPkgJsonString, "supportPkgJsonString");
        try {
            return LJIIJ(new JSONObject(supportPkgJsonString));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.mul5.om", "paalcha2pk", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return new ArrayList();
        }
    }

    public static Integer LIZLLL(List list) {
        Object next;
        Boolean userHasPkgAccount;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((PlatformSupportPkg) next).getType() == PackageType.UnionPackage.getValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PlatformSupportPkg platformSupportPkg = (PlatformSupportPkg) next;
            if (platformSupportPkg != null && (userHasPkgAccount = platformSupportPkg.getUserHasPkgAccount()) != null) {
                if (!userHasPkgAccount.booleanValue()) {
                    return 0;
                }
                if (!platformSupportPkg.getUserPkgAccountTransferred()) {
                    return 1;
                }
                return 2;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    public static List LJIIJ(JSONObject extraObj) {
        JSONArray jSONArrayOptJSONArray;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(extraObj, "extraObj");
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray2 = extraObj.optJSONArray("potential_support_pkg");
            int i = 0;
            i = 0;
            if (jSONArrayOptJSONArray2 != null) {
                int length = jSONArrayOptJSONArray2.length();
                int i2 = 0;
                while (i2 < length) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i2);
                    String strOptString = jSONObjectOptJSONObject.optString("name");
                    int iOptInt = jSONObjectOptJSONObject.optInt("pkg_type", i);
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("support_open", i);
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("open_priority", i);
                    boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("support_callback", true);
                    String strOptString2 = jSONObjectOptJSONObject.optString("open_game_url", "");
                    String strOptString3 = jSONObjectOptJSONObject.optString("click_id_nature", "");
                    Boolean boolValueOf2 = null;
                    if (jSONObjectOptJSONObject.has("force_transfer_game_user")) {
                        boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("force_transfer_game_user", false));
                    } else {
                        boolValueOf = null;
                    }
                    if (jSONObjectOptJSONObject.has("user_has_pkg_account")) {
                        boolValueOf2 = Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("user_has_pkg_account", false));
                    }
                    boolean zOptBoolean3 = jSONObjectOptJSONObject.optBoolean("user_pkg_account_transferred", false);
                    Intrinsics.checkNotNull(strOptString2);
                    Intrinsics.checkNotNull(strOptString3);
                    arrayList.add(new PlatformSupportPkg(strOptString, iOptInt, zOptBoolean, iOptInt2, zOptBoolean2, strOptString2, strOptString3, boolValueOf, boolValueOf2, zOptBoolean3));
                    i2++;
                    i = 0;
                }
            }
            if (arrayList.isEmpty() && (jSONArrayOptJSONArray = extraObj.optJSONArray("support_pkg")) != null) {
                int length2 = jSONArrayOptJSONArray.length();
                while (i < length2) {
                    arrayList.add(new PlatformSupportPkg(jSONArrayOptJSONArray.optJSONObject(i).optString("name"), 0, true, 0, true, "", "", null, null, false));
                    i++;
                }
            }
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.mul5.om", "paalcha2pk", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return new ArrayList();
        }
    }

    public static boolean LIZIZ(Context context, C19545211Sd c19545211Sd) {
        List<PlatformSupportPkg> list;
        Intrinsics.checkNotNullParameter(context, "context");
        if (c19545211Sd != null) {
            list = c19545211Sd.LIZ;
        } else {
            list = null;
        }
        return LIZJ(context, list, false, c19545211Sd);
    }

    public static C11QM LJIIIIZZ(Context context, PlatformSupportPkg pkgInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        String name = pkgInfo.getName();
        int i = 0;
        if (name != null && name.length() != 0) {
            String openGameUrl = pkgInfo.getOpenGameUrl();
            C1296280jjD c1296280jjDLIZJ = PkgInstallChecker.LIZJ(context, name);
            if (c1296280jjDLIZJ == null) {
                c1296280jjDLIZJ = new C1296280jjD(i);
            }
            return new C11QM(openGameUrl, c1296280jjDLIZJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pkg ");
        sb.append(name);
        sb.append(" is null");
        GameCPLogger.LIZ("OmniCooperation", StringBuilderCache.release(sb));
        return new C11QM(pkgInfo.getOpenGameUrl(), new C1296280jjD(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0049 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJI(android.content.Context r14, X.C19545211Sd r15) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19543711Ro.LJI(android.content.Context, X.11Sd):java.util.Map");
    }

    public static C11QM LJII(Context context, C19545211Sd c19545211Sd) {
        ArrayList arrayList;
        C11QM c11qm;
        List<PlatformSupportPkg> list;
        Intrinsics.checkNotNullParameter(context, "context");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (c19545211Sd != null && (list = c19545211Sd.LIZ) != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((PlatformSupportPkg) obj).getSupportOpen()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            int priority = Integer.MIN_VALUE;
            while (it.hasNext()) {
                PlatformSupportPkg platformSupportPkg = (PlatformSupportPkg) it.next();
                if (platformSupportPkg.getPriority() > priority) {
                    priority = platformSupportPkg.getPriority();
                    arrayList5 = new ArrayList();
                    arrayList4.add(arrayList5);
                }
                arrayList5.add(platformSupportPkg);
            }
        }
        Iterator it2 = arrayList4.iterator();
        while (true) {
            int i = 0;
            if (it2.hasNext()) {
                List<PlatformSupportPkg> list2 = (List) it2.next();
                c11qm = new C11QM("", new C1296280jjD(i));
                for (PlatformSupportPkg platformSupportPkg2 : list2) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    C11QM c11qmLJIIIIZZ = LJIIIIZZ(context, platformSupportPkg2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("curInstallPkg");
                    sb.append(c11qmLJIIIIZZ);
                    sb.append(" cost: ");
                    sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime2);
                    GameCPLogger.LIZ("OmniCooperation", StringBuilderCache.release(sb));
                    C1296280jjD c1296280jjD = c11qmLJIIIIZZ.LIZIZ;
                    int i2 = c1296280jjD.LIZJ;
                    C1296280jjD c1296280jjD2 = c11qm.LIZIZ;
                    int i3 = c1296280jjD2.LIZJ;
                    if (i2 > i3) {
                        arrayList2.add(c1296280jjD.LIZ);
                        arrayList3.add(Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
                    } else if (i2 == i3 && c1296280jjD.LJ > c1296280jjD2.LJ) {
                        arrayList2.add(c1296280jjD.LIZ);
                        arrayList3.add(Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
                    }
                    c11qm = c11qmLJIIIIZZ;
                }
                if (c11qm.LIZ()) {
                    break;
                }
            } else {
                c11qm = new C11QM("", new C1296280jjD(i));
                break;
            }
        }
        C1296280jjD c1296280jjD3 = c11qm.LIZIZ;
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (c19545211Sd != null) {
            IHostLogService logService = HostProxy.getHostService().getLogService();
            Map<String, String> mapLIZ = C19543611Rn.LIZ(c19545211Sd, c1296280jjD3, jElapsedRealtime3);
            mapLIZ.put("g_install_pkg_list", String.valueOf(C1753206n1.LIZ(arrayList2)));
            mapLIZ.put("g_install_pkg_cost_list", String.valueOf(C1753206n1.LIZ(arrayList3)));
            logService.logV3("game_latest_install_pkg_before_open", mapLIZ);
        }
        return c11qm;
    }

    public static boolean LIZ(Context context, List list, C19545211Sd c19545211Sd) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((PlatformSupportPkg) obj).getSupportOpen()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                PlatformSupportPkg platformSupportPkg = (PlatformSupportPkg) it.next();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                LruCache<String, C1296280jjD> lruCache = PkgInstallChecker.LIZ;
                C1296280jjD c1296280jjDLIZJ = PkgInstallChecker.LIZJ(context, platformSupportPkg.getName());
                if (c1296280jjDLIZJ != null) {
                    z = c1296280jjDLIZJ.LIZIZ;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("检测其他渠道包是否安装：");
                sb.append(z);
                sb.append(' ');
                sb.append(c1296280jjDLIZJ);
                sb.append(" getPkgUpdateTime cost: ");
                sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime2);
                GameCPLogger.LIZ("OmniCooperation", StringBuilderCache.release(sb));
                LruCache<String, Triple<Integer, Object, Boolean>> lruCache2 = GameStatusCacheHelper.LIZ;
                String name = platformSupportPkg.getName();
                if (GameStatusCacheHelper.LIZIZ() && name != null) {
                    GameStatusCacheHelper.LIZIZ.put(name, Boolean.valueOf(z));
                }
                if (z) {
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (c19545211Sd != null) {
                        HostProxy.getHostService().getLogService().logV3("game_check_all_channel_installed", C19543611Rn.LIZ(c19545211Sd, c1296280jjDLIZJ, jElapsedRealtime3));
                        return true;
                    }
                    return true;
                }
            }
        }
        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (c19545211Sd != null) {
            HostProxy.getHostService().getLogService().logV3("game_check_all_channel_installed", C19543611Rn.LIZ(c19545211Sd, null, jElapsedRealtime4));
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJ(android.content.Context r7, java.util.List r8, boolean r9) {
        /*
            if (r7 != 0) goto L7
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L7:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkAllChannelInstalled:allChannelPkg -> "
            r1.append(r0)
            r3 = 0
            if (r8 == 0) goto La7
            java.lang.String r0 = X.C1753206n1.LIZ(r8)
        L17:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "OmniCooperation"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r0, r1)
            if (r8 == 0) goto Laa
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r6 = r8.iterator()
        L2e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r4 = r6.next()
            r1 = r4
            com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg r1 = (com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg) r1
            java.lang.String r0 = r1.getName()
            r5 = 1
            if (r0 == 0) goto L2e
            int r0 = r0.length()
            if (r0 == 0) goto L2e
            if (r9 == 0) goto L66
            android.util.LruCache<java.lang.String, kotlin.Triple<java.lang.Integer, java.lang.Object, java.lang.Boolean>> r0 = com.bytedance.android.gamecp.business.download.GameStatusCacheHelper.LIZ
            java.lang.String r2 = r1.getName()
            if (r2 == 0) goto L66
            android.util.LruCache<java.lang.String, java.lang.Boolean> r0 = com.bytedance.android.gamecp.business.download.GameStatusCacheHelper.LIZIZ
            java.lang.Object r0 = r0.get(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L66
            boolean r5 = r0.booleanValue()
        L60:
            if (r5 == 0) goto L2e
            r3.add(r4)
            goto L2e
        L66:
            boolean r0 = com.bytedance.android.gamecp.common.utils.PkgInstallChecker.LIZLLL()
            if (r0 == 0) goto L90
            java.lang.String r0 = r1.getName()
            X.0jjD r0 = com.bytedance.android.gamecp.common.utils.PkgInstallChecker.LIZJ(r7, r0)
            if (r0 == 0) goto La5
            boolean r5 = r0.LIZIZ
        L78:
            android.util.LruCache<java.lang.String, kotlin.Triple<java.lang.Integer, java.lang.Object, java.lang.Boolean>> r0 = com.bytedance.android.gamecp.business.download.GameStatusCacheHelper.LIZ
            java.lang.String r2 = r1.getName()
            boolean r0 = com.bytedance.android.gamecp.business.download.GameStatusCacheHelper.LIZIZ()
            if (r0 == 0) goto L60
            if (r2 == 0) goto L60
            android.util.LruCache<java.lang.String, java.lang.Boolean> r1 = com.bytedance.android.gamecp.business.download.GameStatusCacheHelper.LIZIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            r1.put(r2, r0)
            goto L60
        L90:
            java.lang.String r0 = r1.getName()
            boolean r0 = com.bytedance.android.gamecp.common.utils.UtilsKt.LIZIZ(r0)
            if (r0 == 0) goto La5
            java.lang.String r0 = r1.getName()
            boolean r0 = com.ss.android.common.util.ToolUtils.isInstalledApp(r7, r0)
            if (r0 == 0) goto La5
            goto L78
        La5:
            r5 = 0
            goto L78
        La7:
            r0 = r3
            goto L17
        Laa:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19543711Ro.LJ(android.content.Context, java.util.List, boolean):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(android.content.Context r7, java.util.List r8, boolean r9, X.C19545211Sd r10) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0Fpw r0 = new com.bytedance.android.gamecp.common.setting.SettingKey<java.lang.Integer>() { // from class: X.0Fpw
                static {
                    /*
                        X.0Fpw r0 = new X.0Fpw
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0Fpw) X.0Fpw.LIZ X.0Fpw
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C406450Fpw.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        r0 = 1
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                        java.lang.String r1 = "live_gamecp_sup_all_channel_game_open_enable"
                        java.lang.String r0 = "支持全渠道打开AB实验"
                        r3.<init>(r1, r0, r2, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C406450Fpw.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            java.lang.String r3 = "OmniCooperation"
            r2 = 0
            if (r0 == 0) goto Lda
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto Lda
            r6 = 0
            if (r8 == 0) goto L44
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r8.iterator()
        L25:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r1 = r4.next()
            r0 = r1
            com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg r0 = (com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg) r0
            boolean r0 = r0.getSupportOpen()
            if (r0 == 0) goto L25
            r5.add(r1)
            goto L25
        L3c:
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L44
            r4 = 0
            goto L45
        L44:
            r4 = 1
        L45:
            java.lang.Class<X.11gV> r0 = X.InterfaceC19606011gV.class
            X.0PEI r0 = X.C646030PFm.LIZ(r0)
            X.11gV r0 = (X.InterfaceC19606011gV) r0
            if (r0 == 0) goto L57
            int r0 = r0.getAllChannelInstallEnable()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L57:
            if (r10 == 0) goto L6c
            java.lang.String r1 = r10.LJIIJ
            if (r1 == 0) goto L6c
            if (r4 != 0) goto L67
            if (r6 == 0) goto L74
            int r0 = r6.intValue()
            if (r0 != 0) goto L74
        L67:
            java.util.Map<java.lang.String, X.11Sd> r0 = X.C19543711Ro.LIZ
            r0.remove(r1)
        L6c:
            if (r4 == 0) goto L79
            java.lang.String r0 = "包名列表为空，return"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r3, r0)
            return r2
        L74:
            java.util.Map<java.lang.String, X.11Sd> r0 = X.C19543711Ro.LIZ
            r0.put(r1, r10)
        L79:
            if (r6 == 0) goto L87
            int r0 = r6.intValue()
            if (r0 != 0) goto L87
            java.lang.String r0 = "该场景配置不展示 allChannelInstallEnable为0"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r3, r0)
            return r2
        L87:
            if (r10 == 0) goto Ld9
            java.lang.String r1 = r10.LJJLIIIJJIZ
            if (r1 == 0) goto Ld9
            long r5 = android.os.SystemClock.elapsedRealtime()
            boolean r0 = com.bytedance.android.gamecp.common.utils.PkgInstallChecker.LIZLLL()
            if (r0 == 0) goto Ld4
            X.0jjD r0 = com.bytedance.android.gamecp.common.utils.PkgInstallChecker.LIZJ(r7, r1)
            if (r0 == 0) goto L9f
            boolean r2 = r0.LIZIZ
        L9f:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "检测当前包是否安装："
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = " gameid:"
            r4.append(r0)
            java.lang.String r0 = r10.LJIIJ
            r4.append(r0)
            java.lang.String r0 = " Installed "
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ", cost time "
            r4.append(r0)
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r0 = r0 - r5
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r3, r0)
            r0 = r2 ^ 1
            return r0
        Ld4:
            boolean r2 = X.C1278770jGy.LIZJ(r7, r1)
            goto L9f
        Ld9:
            return r9
        Lda:
            java.lang.String r0 = "配置关闭，return"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19543711Ro.LIZJ(android.content.Context, java.util.List, boolean, X.11Sd):boolean");
    }
}
