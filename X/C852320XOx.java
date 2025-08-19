package X;

import android.text.TextUtils;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0XOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852320XOx {
    public static final C852320XOx LIZ = new C852320XOx();
    public static Keva LIZIZ;
    public static Keva LIZJ;
    public static volatile String LIZLLL;
    public static volatile C0XPC LJ;
    public static volatile String LJFF;
    public static volatile boolean LJI;

    public static Keva LJ() {
        Keva keva = LIZIZ;
        if (keva == null) {
            Keva repo = Keva.getRepo("home_side_bar");
            LIZIZ = repo;
            Intrinsics.checkNotNullExpressionValue(repo, "also(...)");
            return repo;
        }
        return keva;
    }

    public static String LJI() {
        String string = LJ().getString(LIZLLL(LJIIIIZZ()), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static Keva LJII() {
        Keva keva = LIZJ;
        if (keva == null) {
            Keva repo = Keva.getRepo("repo_sidebar_other");
            LIZJ = repo;
            Intrinsics.checkNotNullExpressionValue(repo, "also(...)");
            return repo;
        }
        return keva;
    }

    public static String LJIIIIZZ() {
        if (AccountProxyService.userService().isLogin()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNull(curUserId);
            return curUserId;
        }
        return "0";
    }

    public static void LJIILJJIL() {
        C1BQX.LIZIZ.LIZLLL("SideBarLocalDataManager", "sideBarDataHotSwitch");
        LJI = false;
        LJ = null;
        LIZLLL = null;
        LJFF = null;
    }

    public final List<String> LIZIZ() {
        List<String> listSplit$default;
        LJIIJ(LJIIIIZZ());
        String str = LJFF;
        if (str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listSplit$default;
    }

    public static boolean LJIIIZ() {
        int i;
        if (Intrinsics.areEqual(C852470XPm.LIZIZ.LIZ(), "homepage_profile") || (i = LJ().getInt("profile_home_sidebar_config", 0)) == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final C0XPC LIZJ() {
        Integer numValueOf;
        LJIIJ(LJIIIIZZ());
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheSideBarDataStr length = ");
        String str = LIZLLL;
        if (str != null) {
            numValueOf = Integer.valueOf(str.length());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        c1bqx.LIZLLL("SideBarLocalDataManager", StringBuilderCache.release(sb));
        String str2 = "";
        if (!TextUtils.isEmpty(LIZLLL) && LJ != null) {
            C0XPC c0xpc = LJ;
            if (c0xpc == null) {
                String str3 = LIZLLL;
                if (str3 != null) {
                    str2 = str3;
                }
                return LIZ(str2);
            }
            return c0xpc;
        }
        String str4 = LIZLLL;
        if (str4 != null) {
            str2 = str4;
        }
        LJ = LIZ(str2);
        return LJ;
    }

    public static String LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_sidebar_hash");
        return StringBuilderCache.release(sb);
    }

    public static String LJFF(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_side_bar");
        return StringBuilderCache.release(sb);
    }

    public static void LJIIL(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LJ().storeString(LJFF(LJIIIIZZ()), info);
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveData, ");
        sb.append(LJFF(LJIIIIZZ()));
        sb.append(", info length:");
        sb.append(info.length());
        c1bqx.LIZLLL("SideBarLocalDataManager", StringBuilderCache.release(sb));
    }

    public static void LJIILIIL(String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        LJ().storeString(LIZLLL(LJIIIIZZ()), hash);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveSideBarHash, ");
        sb.append(LIZLLL(LJIIIIZZ()));
        sb.append(", hash:");
        sb.append(hash);
        ALog.i("SideBarLocalDataManager", StringBuilderCache.release(sb));
    }

    public static void LJIIJJI(List ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveBusinessIds: ");
        sb.append(ids);
        c1bqx.LIZLLL("SideBarLocalDataManager", StringBuilderCache.release(sb));
        Keva kevaLJ = LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LJIIIIZZ());
        sb2.append("_business_ids");
        kevaLJ.storeString(StringBuilderCache.release(sb2), CollectionsKt___CollectionsKt.joinToString$default(ids, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
    }

    public static C0XPC LIZ(String str) {
        C0XPC c0xpc;
        List<C849850XFk> listLJI;
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("convert2Bean, dataStr length = ");
        sb.append(Integer.valueOf(str.length()));
        c1bqx.LIZLLL("SideBarLocalDataManager", StringBuilderCache.release(sb));
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.dat.SideBarLocalDataManager", "con14bea1", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX c1bqx2 = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getData(), e: ");
            sb2.append(e);
            c1bqx2.LIZ("SideBarLocalDataManager", StringBuilderCache.release(sb2));
        }
        if (str.length() > 0) {
            c0xpc = (C0XPC) GsonProvider.CC.get().getGson().fromJson(str, C0XPC.class);
        } else {
            c0xpc = null;
        }
        StringBuilder sb3 = new StringBuilder();
        if (c0xpc != null && (listLJI = c0xpc.LJI()) != null) {
            for (C849850XFk c849850XFk : listLJI) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(c849850XFk.LJII());
                sb4.append(':');
                sb3.append(StringBuilderCache.release(sb4));
                List<C0XHP> listLIZJ = c849850XFk.LIZJ();
                if (listLIZJ != null) {
                    for (C0XHP c0xhp : listLIZJ) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(c0xhp.LIZIZ());
                        sb5.append(", ");
                        sb3.append(StringBuilderCache.release(sb5));
                    }
                }
            }
        }
        C1BQX c1bqx3 = C1BQX.LIZIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("convert2Bean, ");
        sb6.append((Object) sb3);
        c1bqx3.LIZLLL("SideBarLocalDataManager", StringBuilderCache.release(sb6));
        return c0xpc;
    }

    public final void LJIIJ(String str) {
        String string;
        boolean z;
        if (!LJI) {
            synchronized (this) {
                if (!LJI) {
                    String string2 = LJ().getString(LJFF(str), "");
                    LIZLLL = string2;
                    boolean z2 = false;
                    if ((string2 == null || string2.length() == 0) && (string = LJ().getString(LIZLLL(str), "")) != null && string.length() != 0) {
                        C1BQX.LIZIZ.LIZ("SideBarLocalDataManager", "initCacheData, data is empty, but hash is not empty, clear hash");
                        LJIILIIL("");
                    }
                    if (TextUtils.isEmpty(LIZLLL) && !Intrinsics.areEqual(str, "0")) {
                        LIZLLL = LJ().getString(LJFF("0"), "");
                        C1BQX c1bqx = C1BQX.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initCacheData, use default data:");
                        if (!TextUtils.isEmpty(LIZLLL)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb.append(z);
                        c1bqx.LJIIIIZZ("SideBarLocalDataManager", StringBuilderCache.release(sb));
                    }
                    Boolean boolValueOf = null;
                    if (LIZLLL == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sidebar data return null, ");
                        sb2.append(LJFF(str));
                        String extraInfo = StringBuilderCache.release(sb2);
                        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("extra_info", extraInfo);
                        ApmAgent.monitorStatusAndEvent("sidebar_uid_data_null", 1, jSONObject, null, null);
                    }
                    Keva kevaLJ = LJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append("_business_ids");
                    String string3 = kevaLJ.getString(StringBuilderCache.release(sb3), "");
                    C1BQX c1bqx2 = C1BQX.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("initCacheData, ");
                    sb4.append(str);
                    sb4.append(", cache info is empty:");
                    if (string2 != null) {
                        if (string2.length() == 0) {
                            z2 = true;
                        }
                        boolValueOf = Boolean.valueOf(z2);
                    }
                    sb4.append(boolValueOf);
                    sb4.append(", businessIds:");
                    sb4.append(string3);
                    c1bqx2.LIZLLL("SideBarLocalDataManager", StringBuilderCache.release(sb4));
                    LJFF = string3;
                    LJI = true;
                    HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen();
                } else {
                    C1BQX.LIZIZ.LIZLLL("SideBarLocalDataManager", "initCacheData, hasInitData = true, inner synchronized");
                }
            }
        }
    }
}
