package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.GameInfo;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.GamesInfo;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Imo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480950Imo {
    public static final C480950Imo LIZ = new C480950Imo();
    public static final Gson LIZIZ;
    public static GamesInfo LIZJ;
    public static boolean LIZLLL;
    public static final List<String> LJ;
    public static final List<String> LJFF;

    public static List LIZ() {
        List<GameInfo> games = LIZJ.getGames();
        Intrinsics.checkNotNull(games);
        return games;
    }

    public static void LIZIZ() {
        if (LIZLLL) {
            C473210IaK.LIZIZ.putString("GAMES", GsonProtectorUtils.toJson(LIZIZ, LIZJ, GamesInfo.class)).apply();
            LIZLLL = false;
        }
    }

    public static void LIZJ() {
        Object objFromJson = GsonProtectorUtils.fromJson(LIZIZ, C473210IaK.LIZ.getString("GAMES", "{}"), (Class<Object>) GamesInfo.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(gameInfoStr, GamesInfo::class.java)");
        GamesInfo gamesInfo = (GamesInfo) objFromJson;
        LIZJ = gamesInfo;
        if (gamesInfo.getGames() == null) {
            LIZJ.setGames(new ArrayList());
        }
        LIZLLL = true;
    }

    static {
        ArrayList arrayList;
        ArrayList arrayList2;
        BdpHostSettingService bdpHostSettingService;
        JSONObject settingJson;
        JSONObject settingJson2;
        Gson gson = new Gson();
        LIZIZ = gson;
        try {
            Object objFromJson = gson.fromJson(C473210IaK.LIZ.getString("GAMES", "{}"), GamesInfo.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(gameInfoStr, GamesInfo::class.java)");
            GamesInfo gamesInfo = (GamesInfo) objFromJson;
            LIZJ = gamesInfo;
            if (gamesInfo.getGames() == null) {
                LIZJ.setGames(new ArrayList());
            }
            String whitelist = (String) C472370IXo.LIZ("clean_whitelist", "");
            String blacklist = (String) C472370IXo.LIZ("clean_blacklist", "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Clean white list: [");
            sb.append(whitelist);
            sb.append("], blacklist: [");
            sb.append(blacklist);
            sb.append(']');
            BdpLogger.i("StarkClean-Info", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(whitelist)) {
                Intrinsics.checkNotNullExpressionValue(whitelist, "whitelist");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) whitelist, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
                }
            } else {
                arrayList = new ArrayList();
            }
            LJ = arrayList;
            if (TextUtils.isEmpty(blacklist)) {
                arrayList2 = new ArrayList();
            } else {
                Intrinsics.checkNotNullExpressionValue(blacklist, "blacklist");
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) blacklist, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2, 10));
                Iterator it2 = listSplit$default2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(StringsKt__StringsKt.trim((CharSequence) it2.next()).toString());
                }
            }
            LJFF = arrayList2;
            List<GameInfo> games = LIZJ.getGames();
            if (games != null) {
                Iterator<GameInfo> it3 = games.iterator();
                while (it3.hasNext()) {
                    GameInfo next = it3.next();
                    if (LJFF.contains(next.getAppid())) {
                        BdpLogger.i("StarkClean-Info", next.getAppid() + " is in blacklist, remove it");
                        it3.remove();
                        LIZLLL = true;
                    } else {
                        List<String> list = LJ;
                        if ((!list.isEmpty()) && !list.contains(next.getAppid())) {
                            BdpLogger.i("StarkClean-Info", next.getAppid() + " is not in whitelist, remove it");
                            it3.remove();
                            LIZLLL = true;
                        }
                    }
                }
            }
            BdpHostSettingService bdpHostSettingService2 = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            if ((bdpHostSettingService2 != null && (settingJson2 = bdpHostSettingService2.getSettingJson("bdp_unity_webgl_clean_bugfix")) != null && settingJson2.optBoolean("enable", false)) || ((bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)) != null && (settingJson = bdpHostSettingService.getSettingJson("bdp_unity_native_clean_bugfix")) != null && settingJson.optBoolean("enable", false))) {
                MiniGameLaunchInfoPool.LIZ(new ProcessStatusListener() { // from class: X.0Imq
                    @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
                    public final void onAlive(ProcessMonitor monitor) {
                        Intrinsics.checkNotNullParameter(monitor, "monitor");
                    }

                    @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
                    public final void onDied(List<String> lastAppIds, ProcessMonitor monitor) {
                        Intrinsics.checkNotNullParameter(lastAppIds, "lastAppIds");
                        Intrinsics.checkNotNullParameter(monitor, "monitor");
                        C480950Imo c480950Imo = C480950Imo.LIZ;
                        BdpLogger.i("StarkClean-Info", "onDied , start reload");
                        C480950Imo c480950Imo2 = C480950Imo.LIZ;
                        C480950Imo.LIZJ();
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.gam65.StarkGamesInfo", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            BdpLogger.e("StarkClean-Info", e.getMessage());
            GamesInfo gamesInfo2 = new GamesInfo();
            LIZJ = gamesInfo2;
            gamesInfo2.setGames(new ArrayList());
            LJ = new ArrayList();
            LJFF = new ArrayList();
        }
    }
}
