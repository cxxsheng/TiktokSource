package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.orderdownload.GameDownloadSdkInitStatusEnum;
import com.bytedance.android.gamecp.business.orderdownload.api.entity.GameOrderDownloadLaunchType;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResDownloadFlag;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceInfo;
import com.bytedance.android.gamecp.business.orderdownload.order.cache.GameOrderTriggerDownloadRecordCacheImpl;
import com.bytedance.android.gamecp.business.orderdownload.order.impl.GameOrderDownloadRealTriggerImpl;
import com.bytedance.android.gamecp.business.orderdownload.order.impl.GameOrderDownloadWaitDownloadSDKInit;
import com.bytedance.android.gamecp.business.orderdownload.order.model.GameCustomOrderItem;
import com.bytedance.android.gamecp.business.orderdownload.order.model.GameOrderDownloadTriggerFrom;
import com.bytedance.android.gamecp.business.orderdownload.order.multistrategy.TriggerType;
import com.bytedance.android.gamecp.business.orderdownload.order.net.GameOrderDownloadNetworkManager;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.network.DeviceBandwidthSampler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11OA, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OA implements InterfaceC19531911Na<String> {
    public final Map<String, GameCustomOrderItem> LIZ = new ConcurrentHashMap();
    public boolean LIZIZ = true;
    public final GameOrderDownloadRealTriggerImpl LIZJ = GameOrderDownloadRealTriggerImpl.LIZ;
    public GameDownloadSdkInitStatusEnum LIZLLL = GameDownloadSdkInitStatusEnum.DEFAULT;

    public final JSONObject LJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("game_wait_sdk_init_status", Integer.valueOf(this.LIZLLL.getV()));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.multistrategy.GameOrderDownloadByClientRecordImpl", "getReportToDownloadExtraParams", "org/json/JSONException", ProfileManager.VERSION);
            C11LO.LIZIZ("OrderDownloadByClientRecordImpl", "getReportToDownloadExtraParams exception = " + e, null);
            return jSONObject;
        }
    }

    public static void LJII(String str) {
        C11LO.LIZ("OrderDownloadByClientRecordImpl", str);
    }

    public static String LIZLLL(GameCustomOrderItem gameCustomOrderItem) {
        JSONObject jSONObject;
        C11UI c11ui = gameCustomOrderItem.LJI;
        if (c11ui != null && (jSONObject = c11ui.LJIIIZ) != null) {
            return jSONObject.optString("game_id");
        }
        return "";
    }

    public final void LJIIJJI(C11ML c11ml) throws JSONException {
        LJII("开始请求 Api");
        final GameCustomOrderItem gameCustomOrderItem = c11ml.LIZ;
        C11OW.LJIIIZ(gameCustomOrderItem, "order_download_query", null);
        Lazy lazy = GameOrderDownloadNetworkManager.LIZ;
        ((C11OH) GameOrderDownloadNetworkManager.LIZ.getValue()).LIZ(c11ml.LIZIZ, new InterfaceC19543511Rm<String, Throwable>() { // from class: X.11OE
            @Override // X.InterfaceC19543511Rm
            public final void LIZ(Throwable th) throws JSONException {
                Throwable th2 = th;
                this.LIZIZ.getClass();
                C11LO.LIZIZ("OrderDownloadByClientRecordImpl", "请求 Api 失败", th2);
                if (gameCustomOrderItem.LJ()) {
                    C11OW.LJIIJJI(gameCustomOrderItem, 1002, C11LR.LIZ("GlobalInfo.getDownloadNetworkFactory.onError 请求 Api 失败", th2), false);
                }
                if (th2 != null) {
                    C11OW.LJIIL(gameCustomOrderItem, -1, th2.getMessage());
                } else {
                    C11OW.LJIIL(gameCustomOrderItem, -1, "");
                }
            }

            @Override // X.InterfaceC19543511Rm
            public final void onResponse(String str) throws JSONException {
                String str2 = str;
                try {
                    this.LIZIZ.getClass();
                    C11OA.LJII("请求 Api 返回成功");
                    this.LIZIZ.LJI(gameCustomOrderItem, new JSONObject(str2));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.multistrategy.GameOrderDownloadByClientRecordImpl$3", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                    this.LIZIZ.getClass();
                    C11LO.LIZIZ("OrderDownloadByClientRecordImpl", "请求 Api 返回成功, 解析异常", e);
                    C11OW.LJIIL(gameCustomOrderItem, -1, e.getMessage());
                    if (gameCustomOrderItem.LJ()) {
                        C11OW.LJIIJJI(gameCustomOrderItem, 1002, C11LR.LIZ("getDownloadNetworkFactory().execute.onResponse", e), false);
                    }
                }
            }
        });
    }

    public static C11ML LJFF(GameCustomOrderItem gameCustomOrderItem) throws JSONException {
        JSONObject jSONObject;
        LJII("优化逻辑 获取 Request 开始");
        C11UI c11ui = gameCustomOrderItem.LJI;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (c11ui != null && (jSONObject = c11ui.LJIIIZ) != null) {
            try {
                String strOptString = jSONObject.optString("game_package_name", "");
                if (!TextUtils.isEmpty(strOptString)) {
                    gameCustomOrderItem.LJI.LJIIIZ.putOpt("game_version_code", Integer.valueOf(C11ZL.LJIJJLI(C11NV.LIZ(), strOptString)));
                    Lazy lazy = GameApkMd5Manager.LIZ;
                    Pair pairLJ = GameApkMd5Manager.LJ(LIZLLL(gameCustomOrderItem), strOptString, "GameOrderDownloadByClientRecordImpl.getRequest");
                    if (pairLJ != null) {
                        gameCustomOrderItem.LJI.LJIIIZ.putOpt("local_apk_md5", pairLJ.getFirst());
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.multistrategy.GameOrderDownloadByClientRecordImpl", "gre", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getRequest Exception = ");
                sb.append(e);
                C11LO.LIZIZ("OrderDownloadByClientRecordImpl", StringBuilderCache.release(sb), null);
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(gameCustomOrderItem.LJI.LJIIIZ);
        }
        HashMap map = new HashMap();
        map.put("order_ids", gameCustomOrderItem.LIZJ);
        map.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return new C11ML(gameCustomOrderItem, map);
    }

    @Override // X.InterfaceC19531911Na
    public final void LIZ(final GameOrderDownloadLaunchType gameOrderDownloadLaunchType, String str) {
        final String str2 = str;
        if (C192184100l.LIZ.getValue().intValue() == 1) {
            GameOrderDownloadWaitDownloadSDKInit.LIZ(new C11OK() { // from class: X.11O9
                @Override // X.C11OK
                public final void LIZ(boolean z) {
                    GameDownloadSdkInitStatusEnum gameDownloadSdkInitStatusEnum;
                    C11OA c11oa = this.LIZJ;
                    if (z) {
                        gameDownloadSdkInitStatusEnum = GameDownloadSdkInitStatusEnum.INIT_FINISH;
                    } else {
                        gameDownloadSdkInitStatusEnum = GameDownloadSdkInitStatusEnum.WAIT_INIT;
                    }
                    c11oa.LIZLLL = gameDownloadSdkInitStatusEnum;
                    c11oa.LJIIJ(gameOrderDownloadLaunchType, str2);
                    GameOrderDownloadWaitDownloadSDKInit.LIZIZ(this);
                }
            });
        } else {
            LJIIJ(gameOrderDownloadLaunchType, str2);
        }
    }

    public static void LJIIIIZZ(GameOrderDownloadLaunchType gameOrderDownloadLaunchType, GameCustomOrderItem gameCustomOrderItem) {
        if (gameCustomOrderItem == null) {
            return;
        }
        int i = C19532711Ni.LIZ[gameOrderDownloadLaunchType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    gameCustomOrderItem.LJIILIIL = "time_trigger";
                    return;
                }
                return;
            }
            gameCustomOrderItem.LJIILIIL = "warm_trigger";
            return;
        }
        gameCustomOrderItem.LJIILIIL = "cold_trigger";
    }

    public final void LJIIIZ(final GameOrderDownloadLaunchType gameOrderDownloadLaunchType, final String str) {
        if (C826920WPf.LIZ.LIZ().optInt("order_download_mode", 1) == 0) {
            C11OW.LJ(LIZJ(null, gameOrderDownloadLaunchType, 2001), this.LIZIZ);
        } else {
            C11L7.LIZ.LJ(new Runnable() { // from class: X.11MJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C11OA c11oa = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("优化逻辑开始 mHasNewOrder = ");
                    sb.append(this.c.LIZIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    c11oa.getClass();
                    C11OA.LJII(strRelease);
                    if (this.c.LIZIZ) {
                        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_g_order_download", 0).getAll();
                        if (all == null) {
                            C11OA c11oa2 = this.c;
                            GameOrderDownloadLaunchType gameOrderDownloadLaunchType2 = gameOrderDownloadLaunchType;
                            c11oa2.getClass();
                            C11OW.LJ(C11OA.LIZJ(null, gameOrderDownloadLaunchType2, 2002), this.c.LIZIZ);
                            return;
                        }
                        ((ConcurrentHashMap) this.c.LIZ).clear();
                        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                        while (it.hasNext()) {
                            GameCustomOrderItem gameCustomOrderItemLIZIZ = GameCustomOrderItem.LIZIZ(String.valueOf(it.next().getValue()));
                            ((ConcurrentHashMap) this.c.LIZ).put(gameCustomOrderItemLIZIZ.LIZ(), gameCustomOrderItemLIZIZ);
                        }
                        this.c.LIZIZ = false;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("优化逻辑 更新 orderItemMap = ");
                        sb2.append(this.c.LIZ);
                        C11OA.LJII(StringBuilderCache.release(sb2));
                    }
                    if (((ConcurrentHashMap) this.c.LIZ).isEmpty()) {
                        this.c.getClass();
                        C11OA.LJII("优化逻辑 orderItemMap 为空");
                        C11OA c11oa3 = this.c;
                        GameOrderDownloadLaunchType gameOrderDownloadLaunchType3 = gameOrderDownloadLaunchType;
                        c11oa3.getClass();
                        C11OW.LJ(C11OA.LIZJ(null, gameOrderDownloadLaunchType3, 2003), this.c.LIZIZ);
                        return;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        C11OA c11oa4 = this.c;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("优化逻辑 定时任务触发 keyWithGameId = ");
                        sb3.append(str);
                        String strRelease2 = StringBuilderCache.release(sb3);
                        c11oa4.getClass();
                        C11OA.LJII(strRelease2);
                        GameCustomOrderItem gameCustomOrderItem = (GameCustomOrderItem) ((ConcurrentHashMap) this.c.LIZ).get(str);
                        if (gameCustomOrderItem == null) {
                            this.c.getClass();
                            C11OA.LJII("优化逻辑 定时任务触发 orderItem 为空");
                            C11OA c11oa5 = this.c;
                            GameOrderDownloadLaunchType gameOrderDownloadLaunchType4 = gameOrderDownloadLaunchType;
                            c11oa5.getClass();
                            C11OW.LJ(C11OA.LIZJ(null, gameOrderDownloadLaunchType4, 2004), this.c.LIZIZ);
                            return;
                        }
                        C11ML c11mlLIZIZ = this.c.LIZIZ(gameOrderDownloadLaunchType, gameCustomOrderItem);
                        if (c11mlLIZIZ != null) {
                            this.c.getClass();
                            C11OA.LJII("优化逻辑 定时任务触发 开始请求");
                            this.c.LJIIJJI(c11mlLIZIZ);
                            return;
                        }
                        return;
                    }
                    C11OA c11oa6 = this.c;
                    Map<String, GameCustomOrderItem> map = c11oa6.LIZ;
                    GameOrderDownloadLaunchType gameOrderDownloadLaunchType5 = gameOrderDownloadLaunchType;
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = ((ConcurrentHashMap) map).values().iterator();
                    while (it2.hasNext()) {
                        C11ML c11mlLIZIZ2 = c11oa6.LIZIZ(gameOrderDownloadLaunchType5, (GameCustomOrderItem) it2.next());
                        if (c11mlLIZIZ2 != null) {
                            arrayList.add(c11mlLIZIZ2);
                        }
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        this.c.LJIIJJI((C11ML) it3.next());
                    }
                }
            }, 0L);
        }
    }

    public final void LJIIJ(GameOrderDownloadLaunchType gameOrderDownloadLaunchType, String str) {
        int i = C19532711Ni.LIZ[gameOrderDownloadLaunchType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJIIIZ(gameOrderDownloadLaunchType, str);
                    C11OW.LJIILL(LIZJ(null, gameOrderDownloadLaunchType, -1), this.LIZIZ);
                    return;
                }
                return;
            }
            LJIIIZ(gameOrderDownloadLaunchType, null);
            C11OW.LJIILL(LIZJ(null, gameOrderDownloadLaunchType, -1), this.LIZIZ);
            return;
        }
        LJIIIZ(gameOrderDownloadLaunchType, null);
        C11OW.LJIILL(LIZJ(null, gameOrderDownloadLaunchType, -1), this.LIZIZ);
    }

    public final C11ML LIZIZ(GameOrderDownloadLaunchType gameOrderDownloadLaunchType, GameCustomOrderItem gameCustomOrderItem) {
        long jLongValue;
        Long resourceOnlineTime;
        LJII("优化逻辑 构建 Request 开始");
        LJIIIIZZ(gameOrderDownloadLaunchType, gameCustomOrderItem);
        if (!"game".equals(gameCustomOrderItem.LIZLLL)) {
            LJII("优化逻辑 构建 Request bizType != game");
            C11OW.LJII(gameCustomOrderItem, LIZJ(gameCustomOrderItem, gameOrderDownloadLaunchType, 2005));
            return null;
        }
        if (!TextUtils.isEmpty(gameCustomOrderItem.LJIIJ) && !gameCustomOrderItem.LJIIJ.equals(HostProxy.getHostService().getUserService().getCurUserId())) {
            LJII("优化逻辑 构建 Request userId 不匹配");
            C11OW.LJII(gameCustomOrderItem, LIZJ(gameCustomOrderItem, gameOrderDownloadLaunchType, 2006));
        }
        if (gameOrderDownloadLaunchType != GameOrderDownloadLaunchType.COLD && !gameCustomOrderItem.LJ()) {
            LJII("优化逻辑 构建 Request 非冷启或者非联运业务");
            return null;
        }
        if (gameCustomOrderItem.LJ() && C19533811Nt.LIZ() == 1) {
            LJII("长连接触发静默下载，冷启、定时器、前后台切换均不触发静默下载");
            return null;
        }
        if (gameCustomOrderItem.LJ()) {
            String strLIZLLL = LIZLLL(gameCustomOrderItem);
            if (!TextUtils.isEmpty(strLIZLLL)) {
                Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_info_by_web_socket", 0).getAll();
                Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key != null && key.length() != 0 && key.equals(strLIZLLL)) {
                        LJII("兜底方案：实验组全量切换至对照组，避免之前实验组有下载未完成任务，再次创建一条新的下载任务");
                        return null;
                    }
                }
            }
        }
        String strLIZLLL2 = LIZLLL(gameCustomOrderItem);
        if (gameCustomOrderItem.LJ() && C19533811Nt.LJI() && !gameCustomOrderItem.LJFF()) {
            this.LIZJ.getClass();
            if (!((GameOrderTriggerDownloadRecordCacheImpl) GameOrderDownloadRealTriggerImpl.LIZIZ.getValue()).LIZ(strLIZLLL2)) {
                JSONObject jSONObjectLIZJ = LIZJ(gameCustomOrderItem, gameOrderDownloadLaunchType, 2008);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已经请求过，不需要再次请求,gameId:");
                sb.append(strLIZLLL2);
                sb.append(",orderId:");
                sb.append(gameCustomOrderItem.LIZJ);
                LJII(StringBuilderCache.release(sb));
                C11OW.LJII(gameCustomOrderItem, jSONObjectLIZJ);
                return null;
            }
        }
        if (gameCustomOrderItem.LJ()) {
            if (gameOrderDownloadLaunchType == GameOrderDownloadLaunchType.TIMER) {
                LJII("优化逻辑 构建 Request 联运业务 keyWithGameId 不为空说明是定时任务触发, 直接返回 Request");
                return LJFF(gameCustomOrderItem);
            }
            long j = gameCustomOrderItem.LJIIIIZZ;
            if (j != 0 && j <= System.currentTimeMillis() / 1000) {
                LJIIIIZZ(gameOrderDownloadLaunchType, gameCustomOrderItem);
                LJII("优化逻辑 构建 Request 联运业务 gameId 为空, 到了上架时间, 直接返回 Request");
                return LJFF(gameCustomOrderItem);
            }
        }
        if (gameCustomOrderItem.LIZIZ + gameCustomOrderItem.LIZ > System.currentTimeMillis()) {
            LJII("优化逻辑 构建 Request 间隔时间不够直接 return");
            if (gameCustomOrderItem.LJ()) {
                LJII("优化逻辑 构建 Request 联运业务 开启定时任务");
                C19584311d0 c19584311d0 = C19584311d0.a;
                c19584311d0.LIZJ(gameCustomOrderItem.LJIIIIZZ * 1000, gameCustomOrderItem.LIZ(), TriggerType.GAME);
                if (!C19533811Nt.LJIIIZ()) {
                    C11LO.LIZ("GPreDownloadRes", "startTimerTrigger 对照组，return");
                } else if (gameCustomOrderItem.LJIILL != GResDownloadFlag.NOT_START.getFlag()) {
                    C11LO.LIZ("GPreDownloadRes", "已触发下载，return");
                } else {
                    GResourceInfo gResourceInfo = gameCustomOrderItem.LJIILJJIL;
                    if (gResourceInfo != null && (resourceOnlineTime = gResourceInfo.getResourceOnlineTime()) != null) {
                        jLongValue = resourceOnlineTime.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startTimerTrigger，onLineTime: ");
                    sb2.append(jLongValue);
                    C11LO.LIZ("GPreDownloadRes", StringBuilderCache.release(sb2));
                    if (jLongValue > 0) {
                        c19584311d0.LIZJ(jLongValue * 1000, gameCustomOrderItem.LIZ(), TriggerType.RES);
                    }
                }
            }
            C11OW.LJII(gameCustomOrderItem, LIZJ(gameCustomOrderItem, gameOrderDownloadLaunchType, 2007));
            return null;
        }
        return LJFF(gameCustomOrderItem);
    }

    public final void LJI(GameCustomOrderItem gameCustomOrderItem, JSONObject jSONObject) throws JSONException {
        int i;
        boolean z;
        boolean z2 = false;
        if (jSONObject.optInt("code") == 0 && !jSONObject.isNull("data")) {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_g_order_download", 0).edit();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            int i2 = 0;
            boolean z3 = false;
            while (i2 < jSONArrayOptJSONArray.length()) {
                try {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                    C11OX c11oxLIZIZ = C11OX.LIZIZ(gameCustomOrderItem, jSONObject2);
                    if (c11oxLIZIZ != null) {
                        z3 = true;
                        C11OW.LJIILIIL(c11oxLIZIZ, gameCustomOrderItem, c11oxLIZIZ.LIZJ);
                        int i3 = c11oxLIZIZ.LIZJ;
                        if (i3 != 0) {
                            if (i3 == 1) {
                                LJII("handleResponse 游戏上架了");
                                editorEdit.remove(c11oxLIZIZ.LIZLLL());
                                ((ConcurrentHashMap) this.LIZ).remove(c11oxLIZIZ.LIZLLL());
                                ((ConcurrentHashMap) C11OW.LIZ).remove(c11oxLIZIZ.LIZLLL());
                                C19584311d0.a.LIZLLL(c11oxLIZIZ.LIZIZ, TriggerType.GAME);
                                C19535711Om.LIZIZ(c11oxLIZIZ);
                                int iLIZ = C11OR.LIZ(c11oxLIZIZ);
                                if (iLIZ == 1) {
                                    if (gameCustomOrderItem.LJ()) {
                                        DeviceBandwidthSampler.updateNetworkStatus();
                                        if (TextUtils.isEmpty(c11oxLIZIZ.LJFF.LJIIJ)) {
                                            C11OW.LJIIJJI(gameCustomOrderItem, 1003, "no download url", true);
                                        } else if (DeviceBandwidthSampler.isMobileNet()) {
                                            C11OW.LJIIJJI(gameCustomOrderItem, 1005, "no wifi", true);
                                        } else {
                                            C11OW.LJIILJJIL(gameCustomOrderItem);
                                        }
                                    }
                                    this.LIZJ.LIZJ(new C11MS(C11O6.LIZ(jSONObject2)), c11oxLIZIZ, GameOrderDownloadTriggerFrom.USER_ACTIVE, LJ());
                                } else if (iLIZ == 2) {
                                    if (gameCustomOrderItem.LJ()) {
                                        C11OW.LJIIJJI(gameCustomOrderItem, 1004, "installed", true);
                                    }
                                } else if (iLIZ == 6) {
                                    if (gameCustomOrderItem.LJ()) {
                                        C11OW.LJIIJJI(gameCustomOrderItem, 1007, "channel_installed", true);
                                    }
                                } else if (gameCustomOrderItem.LJ()) {
                                    C11OW.LJIIJJI(gameCustomOrderItem, 1006, "unknown", true);
                                }
                                C11OW.LJIIIIZZ(c11oxLIZIZ, gameCustomOrderItem, iLIZ);
                            } else {
                                LJII("handleResponse 游戏取消预约");
                                if (!TextUtils.isEmpty(c11oxLIZIZ.LJIIIZ) && c11oxLIZIZ.LJIIIZ.equals(HostProxy.getHostService().getUserService().getCurUserId())) {
                                    LJII("已取消预约，移除记录");
                                    editorEdit.remove(c11oxLIZIZ.LIZLLL());
                                    ((ConcurrentHashMap) this.LIZ).remove(c11oxLIZIZ.LIZLLL());
                                    ((ConcurrentHashMap) C11OW.LIZ).remove(c11oxLIZIZ.LIZLLL());
                                }
                            }
                        } else {
                            LJII("handleResponse 游戏在预约期");
                            GameCustomOrderItem gameCustomOrderItem2 = (GameCustomOrderItem) ((ConcurrentHashMap) this.LIZ).get(c11oxLIZIZ.LIZLLL());
                            if (gameCustomOrderItem2 != null) {
                                if (gameCustomOrderItem2.LJ()) {
                                    C11OW.LJIIJJI(gameCustomOrderItem2, 1001, "ordering", z2);
                                    long j = c11oxLIZIZ.LJIIIIZZ;
                                    if (j != 0) {
                                        if (gameCustomOrderItem2.LJIIIIZZ != j) {
                                            gameCustomOrderItem2.LJIIIIZZ = j;
                                            LJII("handleResponse 游戏还是预约期, 上架时间不为空且与本地保存时间不同, 更新");
                                            C19584311d0.a.LIZJ(c11oxLIZIZ.LJIIIIZZ * 1000, gameCustomOrderItem2.LIZ(), TriggerType.GAME);
                                        } else if (j < System.currentTimeMillis() / 1000) {
                                            LJII("handleResponse 游戏还是预约期, 上架时间小于当前时间, 置为 0");
                                            gameCustomOrderItem2.LJIIIIZZ = 0L;
                                        }
                                    }
                                }
                                gameCustomOrderItem2.LJIIJJI = c11oxLIZIZ.LIZLLL;
                                gameCustomOrderItem2.LIZ = c11oxLIZIZ.LJ;
                                gameCustomOrderItem2.LIZIZ = System.currentTimeMillis();
                                editorEdit.putString(c11oxLIZIZ.LIZLLL(), gameCustomOrderItem2.toString());
                            }
                        }
                        C19535711Om.LIZJ(editorEdit, c11oxLIZIZ, gameCustomOrderItem, jSONObject2);
                    }
                    i2++;
                    z2 = false;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.multistrategy.GameOrderDownloadByClientRecordImpl", "hres1", "java/lang/Exception", ProfileManager.VERSION);
                    if (z3) {
                        if (gameCustomOrderItem.LJ()) {
                            C11OW.LJIIJJI(gameCustomOrderItem, 1002, C11LR.LIZ("handleResponse-Exception", e), false);
                        }
                    } else {
                        i = 1002;
                        z = false;
                    }
                }
            }
            z = false;
            i = 1002;
            if (!z3 && gameCustomOrderItem.LJ()) {
                C11OW.LJIIJJI(gameCustomOrderItem, i, "no data", z);
            }
            editorEdit.apply();
            return;
        }
        LJII("handleResponse 数据为空");
        C11OW.LJIIL(gameCustomOrderItem, -2, "");
        if (gameCustomOrderItem.LJ()) {
            C11OW.LJIIJJI(gameCustomOrderItem, 1002, "handleResponse 数据为空", false);
        }
    }

    public static JSONObject LIZJ(GameCustomOrderItem gameCustomOrderItem, GameOrderDownloadLaunchType gameOrderDownloadLaunchType, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("status", Integer.valueOf(i));
            jSONObject.putOpt("logic", "new");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.multistrategy.GameOrderDownloadByClientRecordImpl", "gep", "java/lang/Throwable", ProfileManager.VERSION);
            C11LO.LIZIZ("OrderDownloadByClientRecordImpl", "getEventParams exception", th);
        }
        if (gameCustomOrderItem != null) {
            jSONObject.putOpt("trigger", gameCustomOrderItem.LJIILIIL);
            return jSONObject;
        }
        int i2 = C19532711Ni.LIZ[gameOrderDownloadLaunchType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    jSONObject.putOpt("trigger", "time_trigger");
                    return jSONObject;
                }
                return jSONObject;
            }
            jSONObject.putOpt("trigger", "warm_trigger");
            return jSONObject;
        }
        jSONObject.putOpt("trigger", "cold_trigger");
        return jSONObject;
    }
}
