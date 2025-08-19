package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.IGameCPBridge;
import com.bytedance.gamecenter.base.OrderDownloadInfoTrigger;
import com.bytedance.gamecenter.base.TriggerType;
import com.bytedance.gamecenter.base.order.IOrderDownloader;
import com.bytedance.gamecenter.base.order.OrderDownloadRealTriggerImpl;
import com.bytedance.gamecenter.base.order.OrderDownloadTriggerFrom;
import com.bytedance.gamecenter.base.order.SdkInitStatusEnum;
import com.bytedance.gamecenter.base.order.cache.TriggerDownloadRecordCacheImpl;
import com.bytedance.gamecenter.base.order.preres.GGameResItem;
import com.bytedance.gamecenter.base.order.preres.GResDownloadFlag;
import com.bytedance.gamecenter.base.order.preres.GResourceInfo;
import com.bytedance.gamecenter.base.order.ws.OrderDownloadByWebSocketManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.OrderItem;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.network.DeviceBandwidthSampler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11OB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OB implements IOrderDownloader {
    public IOrderDownloader.CurUserIdGetter LIZIZ;
    public InterfaceC1791540wc1 LIZJ;
    public final Map<String, C11OP> LIZ = new ConcurrentHashMap();
    public boolean LIZLLL = true;
    public SdkInitStatusEnum LJ = SdkInitStatusEnum.DEFAULT;
    public final OrderDownloadRealTriggerImpl LJFF = OrderDownloadRealTriggerImpl.LIZ;
    public final C19533011Nl LJI = new C19533011Nl(this);

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final IOrderDownloader.CurUserIdGetter LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void LIZIZ() {
        this.LIZJ = new InterfaceC1791540wc1() { // from class: X.0wc0
            @Override // X.InterfaceC1791540wc1
            public final void onEvent(String str, Map<String, String> map) {
                HostProxy.getHostService().getLogService().logV3(str, map);
            }
        };
    }

    public final JSONObject LJIIIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("game_wait_sdk_init_status", Integer.valueOf(this.LJ.getV()));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.gap4", "getReportToDownloadExtraParams", "org/json/JSONException", ProfileManager.VERSION);
            e.toString();
            return jSONObject;
        }
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void start() {
        LJIILIIL(null, true);
        OrderDownloadInfoTrigger.INSTANCE.setCallback(this.LJI);
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: X.11LI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                GGameResItem gGameResItem;
                try {
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_order_game_online", 0);
                    Map<String, ?> all = sharedPreferences.getAll();
                    if (all != null && !all.isEmpty()) {
                        for (Map.Entry<String, ?> entry : all.entrySet()) {
                            Object value = entry.getValue();
                            if (value != null && (string = value.toString()) != null && (gGameResItem = (GGameResItem) new Gson().fromJson(string, GGameResItem.class)) != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("上架时间：");
                                sb.append(gGameResItem.getShelvedTime());
                                sb.append(" 当前时间：");
                                sb.append(System.currentTimeMillis());
                                sb.append(" 资源是否使用：");
                                sb.append(gGameResItem.getUseRes());
                                StringBuilderCache.release(sb);
                                if (gGameResItem.getShelvedTime() > 0 && System.currentTimeMillis() - (gGameResItem.getShelvedTime() * 1000) > 1209600000 && !gGameResItem.getUseRes() && C19535611Ol.LJ(gGameResItem)) {
                                    C19535611Ol.LIZLLL(gGameResItem, true);
                                    sharedPreferences.edit().remove(entry.getKey()).apply();
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.pre30.gpr", "dostchres4val", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }, 0L);
        C11OV.LJIILJJIL(LJIIIIZZ(-1, null, "", true), this.LIZLLL);
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void LJ(SdkInitStatusEnum sdkInitStatusEnum) {
        this.LJ = sdkInitStatusEnum;
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void registerCurUserIdGetter(IOrderDownloader.CurUserIdGetter curUserIdGetter) {
        this.LIZIZ = curUserIdGetter;
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void LIZLLL(C11OP c11op) {
        ((ConcurrentHashMap) this.LIZ).remove(c11op.getKey());
    }

    public static String LJII(C11OP c11op) {
        JSONObject extra;
        AdDownloadModel adDownloadModel = c11op.downloadModel;
        if (adDownloadModel != null && (extra = adDownloadModel.getExtra()) != null) {
            return extra.optString("game_id");
        }
        return "";
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final boolean LIZ(OrderItem orderItem) {
        C11OP c11opLIZ = C11OP.LIZ(orderItem);
        IOrderDownloader.CurUserIdGetter curUserIdGetter = this.LIZIZ;
        if (curUserIdGetter != null) {
            c11opLIZ.LIZJ = curUserIdGetter.getCurUserId();
        }
        boolean zLIZ = C11OQ.LIZ(c11opLIZ);
        this.LIZLLL = true;
        return zLIZ;
    }

    public final void LJIIL(C11OI c11oi) {
        final C11OP c11op = c11oi.LIZ;
        C11OV.LJIIIZ(c11op, "order_download_query", null);
        GlobalInfo.getDownloadNetworkFactory().execute("GET", c11oi.LIZIZ, c11oi.LIZJ, new IHttpCallback() { // from class: X.11OF
            @Override // com.ss.android.download.api.config.IHttpCallback
            public final void onError(Throwable th) {
                if (c11op.LJ()) {
                    C11OV.LJIIJ(1002, c11op, C11LS.LIZ("GlobalInfo.getDownloadNetworkFactory.onError 请求 Api 失败", th), false);
                }
                if (th != null) {
                    C11OV.LJIIL(c11op, -1, th.getMessage());
                } else {
                    C11OV.LJIIL(c11op, -1, "");
                }
            }

            @Override // com.ss.android.download.api.config.IHttpCallback
            public final void onResponse(String str) {
                try {
                    this.LIZIZ.LJIIJJI(c11op, new JSONObject(str));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.GAppOrderDownloaderOpt$3", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalInfo.getTTMonitor().monitorException(e, "OrderDownloader requestGameApi handleResponse");
                    C11OV.LJIIL(c11op, -1, e.getMessage());
                    if (c11op.LJ()) {
                        C11OV.LJIIJ(1002, c11op, C11LS.LIZ("getDownloadNetworkFactory().execute.onResponse", e), false);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void LJFF(C11OS c11os) {
        IOrderDownloader.CurUserIdGetter curUserIdGetter = this.LIZIZ;
        if (curUserIdGetter != null) {
            c11os.LIZ = curUserIdGetter.getCurUserId();
        }
        c11os.LIZIZ = "game";
        boolean zLIZIZ = C11OQ.LIZIZ(c11os);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("触发了取消预约，删除预约记录是否成功：");
        sb.append(zLIZIZ);
        StringBuilderCache.release(sb);
    }

    public static C11OI LJIIJ(C11OP c11op) throws JSONException {
        Pair<String, Integer> pairLJIIIZ;
        AdDownloadModel adDownloadModel = c11op.downloadModel;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (adDownloadModel != null && adDownloadModel.getExtra() != null) {
            try {
                String strOptString = c11op.downloadModel.getExtra().optString("game_package_name", "");
                if (!TextUtils.isEmpty(strOptString)) {
                    c11op.downloadModel.getExtra().putOpt("game_version_code", Integer.valueOf(ToolUtils.getVersionCode(C11NB.LIZ(), strOptString)));
                    IGameCPBridge iGameCPBridge = GameCenterBase.LJIIIIZZ().LJI;
                    if (iGameCPBridge != null && (pairLJIIIZ = iGameCPBridge.LJIIIZ(LJII(c11op), strOptString, "GAppOrderDownloaderOpt.getRequest")) != null) {
                        c11op.downloadModel.getExtra().putOpt("local_apk_md5", pairLJIIIZ.getFirst());
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.gap4", "gre", "java/lang/Exception", ProfileManager.VERSION);
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c11op.downloadModel.getExtra());
        }
        HashMap map = new HashMap();
        map.put("order_ids", c11op.orderId);
        map.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return new C11OI(c11op, c11op.orderUrl, map);
    }

    public final void LJIILIIL(final String str, final boolean z) {
        IOrderDownloader.CurUserIdGetter curUserIdGetter = this.LIZIZ;
        if (curUserIdGetter != null && !TextUtils.isEmpty(curUserIdGetter.getCurUserId()) && (z || TextUtils.isEmpty(str))) {
            ((C11OJ) OrderDownloadByWebSocketManager.LIZIZ.getValue()).LIZ(this.LIZIZ.getCurUserId());
        }
        if (GameCenterBase.LJIIIIZZ().LJI().optInt("order_download_mode", 1) == 0) {
            C11OV.LJ(LJIIIIZZ(2001, null, str, z), this.LIZLLL);
        } else {
            DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: X.11MK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("优化逻辑开始 mHasNewOrder = ");
                    sb.append(this.c.LIZLLL);
                    StringBuilderCache.release(sb);
                    if (this.c.LIZLLL) {
                        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_g_order_download", 0).getAll();
                        if (all == null) {
                            C11OB c11ob = this.c;
                            boolean z2 = z;
                            String str2 = str;
                            c11ob.getClass();
                            C11OV.LJ(C11OB.LJIIIIZZ(2002, null, str2, z2), this.c.LIZLLL);
                            return;
                        }
                        ((ConcurrentHashMap) this.c.LIZ).clear();
                        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                        while (it.hasNext()) {
                            C11OP c11opLIZIZ = C11OP.LIZIZ(String.valueOf(it.next().getValue()));
                            ((ConcurrentHashMap) this.c.LIZ).put(c11opLIZIZ.getKey(), c11opLIZIZ);
                        }
                        this.c.LIZLLL = false;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("优化逻辑 更新 orderItemMap = ");
                        sb2.append(this.c.LIZ);
                        StringBuilderCache.release(sb2);
                    }
                    if (((ConcurrentHashMap) this.c.LIZ).isEmpty()) {
                        C11OB c11ob2 = this.c;
                        boolean z3 = z;
                        String str3 = str;
                        c11ob2.getClass();
                        C11OV.LJ(C11OB.LJIIIIZZ(2003, null, str3, z3), this.c.LIZLLL);
                        return;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("优化逻辑 定时任务触发 keyWithGameId = ");
                        sb3.append(str);
                        StringBuilderCache.release(sb3);
                        C11OP c11op = (C11OP) ((ConcurrentHashMap) this.c.LIZ).get(str);
                        if (c11op == null) {
                            C11OB c11ob3 = this.c;
                            boolean z4 = z;
                            String str4 = str;
                            c11ob3.getClass();
                            C11OV.LJ(C11OB.LJIIIIZZ(2004, null, str4, z4), this.c.LIZLLL);
                            return;
                        }
                        C11OI c11oiLJI = this.c.LJI(c11op, z, true);
                        if (c11oiLJI != null) {
                            this.c.LJIIL(c11oiLJI);
                            return;
                        }
                        return;
                    }
                    C11OB c11ob4 = this.c;
                    Map<String, C11OP> map = c11ob4.LIZ;
                    boolean z5 = z;
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = ((ConcurrentHashMap) map).values().iterator();
                    while (it2.hasNext()) {
                        C11OI c11oiLJI2 = c11ob4.LJI((C11OP) it2.next(), z5, false);
                        if (c11oiLJI2 != null) {
                            arrayList.add(c11oiLJI2);
                        }
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        this.c.LJIIL((C11OI) it3.next());
                    }
                }
            }, 0L);
        }
    }

    public final void LJIIJJI(C11OP c11op, JSONObject jSONObject) {
        if (jSONObject.optInt("code") == 0 && !jSONObject.isNull("data")) {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_g_order_download", 0).edit();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            boolean z = false;
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    C11OY c11oyLIZIZ = C11OY.LIZIZ(c11op, jSONObject2);
                    if (c11oyLIZIZ != null) {
                        try {
                            C11OV.LJIIJJI(c11oyLIZIZ, c11op, c11oyLIZIZ.LIZJ);
                            int i2 = c11oyLIZIZ.LIZJ;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (this.LIZIZ != null && !TextUtils.isEmpty(c11oyLIZIZ.LJIIIZ) && c11oyLIZIZ.LJIIIZ.equals(this.LIZIZ.getCurUserId())) {
                                        editorEdit.remove(c11oyLIZIZ.LIZJ());
                                        ((ConcurrentHashMap) this.LIZ).remove(c11oyLIZIZ.LIZJ());
                                        ((ConcurrentHashMap) C11OV.LIZ).remove(c11oyLIZIZ.LIZJ());
                                    }
                                } else {
                                    editorEdit.remove(c11oyLIZIZ.LIZJ());
                                    ((ConcurrentHashMap) this.LIZ).remove(c11oyLIZIZ.LIZJ());
                                    ((ConcurrentHashMap) C11OV.LIZ).remove(c11oyLIZIZ.LIZJ());
                                    OrderDownloadInfoTrigger.INSTANCE.stopAlarmCheck(c11oyLIZIZ.LIZIZ, TriggerType.GAME);
                                    C19535611Ol.LIZIZ(c11oyLIZIZ);
                                    int iLIZJ = C11OQ.LIZJ(c11oyLIZIZ);
                                    if (iLIZJ == 1) {
                                        if (c11op.LJ()) {
                                            DeviceBandwidthSampler.updateNetworkStatus();
                                            if (TextUtils.isEmpty(c11oyLIZIZ.LJFF.getDownloadUrl())) {
                                                C11OV.LJIIJ(1003, c11op, "no download url", true);
                                            } else if (DeviceBandwidthSampler.isMobileNet()) {
                                                C11OV.LJIIJ(1005, c11op, "no wifi", true);
                                            } else {
                                                C11OV.LJIILIIL(c11op);
                                            }
                                        }
                                        this.LJFF.LIZLLL(c11oyLIZIZ, OrderDownloadTriggerFrom.USER_ACTIVE, new C11MQ(C11O7.LIZ(jSONObject2)), LJIIIZ());
                                    } else if (iLIZJ == 2) {
                                        if (c11op.LJ()) {
                                            C11OV.LJIIJ(1004, c11op, "installed", true);
                                        }
                                    } else if (iLIZJ == 6) {
                                        if (c11op.LJ()) {
                                            C11OV.LJIIJ(1007, c11op, "channel_installed", true);
                                        }
                                    } else if (c11op.LJ()) {
                                        C11OV.LJIIJ(1006, c11op, "unknown", true);
                                    }
                                    C11OV.LJII(c11oyLIZIZ, c11op, iLIZJ);
                                }
                            } else {
                                C11OP c11op2 = (C11OP) ((ConcurrentHashMap) this.LIZ).get(c11oyLIZIZ.LIZJ());
                                if (c11op2 != null) {
                                    if (c11op2.LJ()) {
                                        C11OV.LJIIJ(1001, c11op2, "ordering", false);
                                        long j = c11oyLIZIZ.LJIIIIZZ;
                                        if (j != 0) {
                                            if (c11op2.LIZ != j) {
                                                c11op2.LIZ = j;
                                                OrderDownloadInfoTrigger.INSTANCE.startCheck(c11oyLIZIZ.LJIIIIZZ * 1000, c11op2.getKey(), TriggerType.GAME);
                                            } else if (j < System.currentTimeMillis() / 1000) {
                                                c11op2.LIZ = 0L;
                                            }
                                        }
                                    }
                                    c11op2.LIZLLL = c11oyLIZIZ.LIZLLL;
                                    c11op2.nextRequestInterval = c11oyLIZIZ.LJ;
                                    c11op2.lastRequestTime = System.currentTimeMillis();
                                    editorEdit.putString(c11oyLIZIZ.LIZJ(), c11op2.toString());
                                }
                            }
                            C19535611Ol.LIZJ(editorEdit, c11oyLIZIZ, c11op, jSONObject2);
                            z = true;
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.gap4", "hres1", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalInfo.getTTMonitor().monitorException(e, "OrderDownloader getOrdersFromJson");
                            if (z) {
                                if (c11op.LJ()) {
                                    C11OV.LJIIJ(1002, c11op, C11LS.LIZ("handleResponse-Exception", e), false);
                                }
                            } else if (!z) {
                                C11OV.LJIIJ(1002, c11op, "no data", false);
                            }
                            editorEdit.apply();
                            return;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            if (!z && c11op.LJ()) {
                C11OV.LJIIJ(1002, c11op, "no data", false);
            }
            editorEdit.apply();
            return;
        }
        C11OV.LJIIL(c11op, -2, "");
        if (c11op.LJ()) {
            C11OV.LJIIJ(1002, c11op, "handleResponse 数据为空", false);
        }
    }

    public final C11OI LJI(C11OP c11op, boolean z, boolean z2) {
        String str;
        long jLongValue;
        Long resourceOnlineTime;
        String str2 = "cold_trigger";
        if (z) {
            str = "cold_trigger";
        } else {
            str = "warm_trigger";
        }
        c11op.LJFF = str;
        if (!"game".equals(c11op.bizType)) {
            C11OV.LJI(c11op, LJIIIIZZ(2005, c11op, null, z));
            return null;
        }
        if (this.LIZIZ != null && !TextUtils.isEmpty(c11op.LIZJ) && !c11op.LIZJ.equals(this.LIZIZ.getCurUserId())) {
            C11OV.LJI(c11op, LJIIIIZZ(2006, c11op, null, z));
        }
        if (!z && !c11op.LJ()) {
            return null;
        }
        if (c11op.LJ() && C19533711Ns.LIZ() == 1) {
            return null;
        }
        if (c11op.LJ()) {
            String strLJII = LJII(c11op);
            if (!TextUtils.isEmpty(strLJII)) {
                Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_game_info_by_web_socket", 0).getAll();
                Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key != null && key.length() != 0 && key.equals(strLJII)) {
                        return null;
                    }
                }
            }
        }
        String strLJII2 = LJII(c11op);
        if (c11op.LJ() && C19533711Ns.LJFF() && !c11op.LJFF()) {
            this.LJFF.getClass();
            if (!((TriggerDownloadRecordCacheImpl) OrderDownloadRealTriggerImpl.LIZIZ.getValue()).LIZ(strLJII2)) {
                JSONObject jSONObjectLJIIIIZZ = LJIIIIZZ(2008, c11op, null, z);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已经请求过，不需要再次请求,gameId:");
                sb.append(strLJII2);
                sb.append(",orderId:");
                sb.append(c11op.orderId);
                StringBuilderCache.release(sb);
                C11OV.LJI(c11op, jSONObjectLJIIIIZZ);
                return null;
            }
        }
        if (c11op.LJ()) {
            if (z2) {
                c11op.LJFF = "time_trigger";
                return LJIIJ(c11op);
            }
            long j = c11op.LIZ;
            if (j != 0 && j <= System.currentTimeMillis() / 1000) {
                if (!z) {
                    str2 = "warm_trigger";
                }
                c11op.LJFF = str2;
                return LJIIJ(c11op);
            }
        }
        if (c11op.lastRequestTime + c11op.nextRequestInterval > System.currentTimeMillis()) {
            if (c11op.LJ()) {
                OrderDownloadInfoTrigger orderDownloadInfoTrigger = OrderDownloadInfoTrigger.INSTANCE;
                orderDownloadInfoTrigger.startCheck(c11op.LIZ * 1000, c11op.getKey(), TriggerType.GAME);
                if (C19533711Ns.LJIIIZ() && c11op.LJII == GResDownloadFlag.NOT_START.getFlag()) {
                    GResourceInfo gResourceInfo = c11op.LJI;
                    if (gResourceInfo != null && (resourceOnlineTime = gResourceInfo.getResourceOnlineTime()) != null) {
                        jLongValue = resourceOnlineTime.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startTimerTrigger，onLineTime: ");
                    sb2.append(jLongValue);
                    StringBuilderCache.release(sb2);
                    if (jLongValue > 0) {
                        orderDownloadInfoTrigger.startCheck(jLongValue * 1000, c11op.getKey(), TriggerType.RES);
                    }
                }
            }
            C11OV.LJI(c11op, LJIIIIZZ(2007, c11op, null, z));
            return null;
        }
        return LJIIJ(c11op);
    }

    public static JSONObject LJIIIIZZ(int i, C11OP c11op, String str, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("status", Integer.valueOf(i));
            jSONObject.putOpt("logic", "new");
            if (c11op != null) {
                jSONObject.putOpt("trigger", c11op.LJFF);
                return jSONObject;
            }
            if (z) {
                jSONObject.putOpt("trigger", "cold_trigger");
                return jSONObject;
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.putOpt("trigger", "time_trigger");
                return jSONObject;
            }
            jSONObject.putOpt("trigger", "warm_trigger");
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.gap4", "gintext1j", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }
}
