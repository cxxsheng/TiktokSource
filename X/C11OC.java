package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.order.IOrderDownloader;
import com.bytedance.gamecenter.base.order.SdkInitStatusEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListenerForInstall;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.OrderItem;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11OC, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OC implements IOrderDownloader {
    public final Map<String, C11OP> LIZ = new ConcurrentHashMap();
    public IOrderDownloader.CurUserIdGetter LIZIZ;

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void LIZIZ() {
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void LJ(SdkInitStatusEnum sdkInitStatusEnum) {
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final IOrderDownloader.CurUserIdGetter LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void start() {
        if (GameCenterBase.LJIIIIZZ().LJI().optInt("order_download_mode", 1) == 0) {
            C11OV.LJ(LJI(2001), false);
        } else {
            DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: X.11OD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_g_order_download", 0).getAll();
                    if (all == null) {
                        this.a.getClass();
                        C11OV.LJ(C11OC.LJI(2002), false);
                        return;
                    }
                    ((ConcurrentHashMap) this.a.LIZ).clear();
                    Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                    while (it.hasNext()) {
                        C11OP c11opLIZIZ = C11OP.LIZIZ(String.valueOf(it.next().getValue()));
                        ((ConcurrentHashMap) this.a.LIZ).put(c11opLIZIZ.getKey(), c11opLIZIZ);
                    }
                    if (((ConcurrentHashMap) this.a.LIZ).isEmpty()) {
                        this.a.getClass();
                        C11OV.LJ(C11OC.LJI(2003), false);
                        return;
                    }
                    C11OC c11oc = this.a;
                    Map<String, C11OP> map = c11oc.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList();
                    for (C11OP c11op : ((ConcurrentHashMap) map).values()) {
                        if (!"game".equals(c11op.bizType)) {
                            C11OV.LJI(c11op, C11OC.LJI(2005));
                        } else if (c11op.lastRequestTime + c11op.nextRequestInterval > jCurrentTimeMillis) {
                            C11OV.LJI(c11op, C11OC.LJI(2007));
                        } else if (c11oc.LIZIZ != null && !TextUtils.isEmpty(c11op.LIZJ) && !c11op.LIZJ.equals(c11oc.LIZIZ.getCurUserId())) {
                            C11OV.LJI(c11op, C11OC.LJI(2006));
                        } else {
                            HashMap map2 = new HashMap();
                            map2.put("order_ids", c11op.orderId);
                            AdDownloadModel adDownloadModel = c11op.downloadModel;
                            if (adDownloadModel != null && adDownloadModel.getExtra() != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c11op.downloadModel.getExtra());
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                            }
                            map2.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            c11op.LJFF = "cold_trigger";
                            arrayList.add(new C11OI(c11op, c11op.orderUrl, map2));
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C11OI c11oi = (C11OI) it2.next();
                        final C11OC c11oc2 = this.a;
                        c11oc2.getClass();
                        final C11OP c11op2 = c11oi.LIZ;
                        C11OV.LJIIIZ(c11op2, "order_download_query", null);
                        GlobalInfo.getDownloadNetworkFactory().execute("GET", c11oi.LIZIZ, c11oi.LIZJ, new IHttpCallback() { // from class: X.11OG
                            @Override // com.ss.android.download.api.config.IHttpCallback
                            public final void onError(Throwable th) {
                                if (th != null) {
                                    C11OV.LJIIL(c11op2, -1, th.getMessage());
                                } else {
                                    C11OV.LJIIL(c11op2, -1, "");
                                }
                            }

                            @Override // com.ss.android.download.api.config.IHttpCallback
                            public final void onResponse(String str) {
                                try {
                                    c11oc2.LJII(c11op2, new JSONObject(str));
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.GAppOrderDownloaderOld$2", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalInfo.getTTMonitor().monitorException(e, "OrderDownloader requestGameApi handleResponse");
                                }
                            }
                        });
                    }
                }
            }, 0L);
        }
        C11OV.LJIILJJIL(LJI(-1), false);
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void registerCurUserIdGetter(IOrderDownloader.CurUserIdGetter curUserIdGetter) {
        this.LIZIZ = curUserIdGetter;
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void LIZLLL(C11OP c11op) {
        ((ConcurrentHashMap) this.LIZ).remove(c11op.getKey());
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final boolean LIZ(OrderItem orderItem) {
        C11OP c11opLIZ = C11OP.LIZ(orderItem);
        IOrderDownloader.CurUserIdGetter curUserIdGetter = this.LIZIZ;
        if (curUserIdGetter != null) {
            c11opLIZ.LIZJ = curUserIdGetter.getCurUserId();
        }
        return C11OQ.LIZ(c11opLIZ);
    }

    public static JSONObject LJI(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("status", Integer.valueOf(i));
            jSONObject.putOpt("logic", "old");
            jSONObject.putOpt("trigger", "cold_trigger");
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.gap7", "gintext1j", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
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

    public final void LJII(C11OP c11op, JSONObject jSONObject) {
        if (jSONObject.optInt("code") == 0 && !jSONObject.isNull("data")) {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_g_order_download", 0).edit();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    final C11OY c11oyLIZIZ = C11OY.LIZIZ(c11op, JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i));
                    if (c11oyLIZIZ != null) {
                        C11OV.LJIIJJI(c11oyLIZIZ, c11op, c11oyLIZIZ.LIZJ);
                        int i2 = c11oyLIZIZ.LIZJ;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                editorEdit.remove(c11oyLIZIZ.LIZJ());
                                ((ConcurrentHashMap) this.LIZ).remove(c11oyLIZIZ.LIZJ());
                                ((ConcurrentHashMap) C11OV.LIZ).remove(c11oyLIZIZ.LIZJ());
                            } else {
                                editorEdit.remove(c11oyLIZIZ.LIZJ());
                                ((ConcurrentHashMap) this.LIZ).remove(c11oyLIZIZ.LIZJ());
                                ((ConcurrentHashMap) C11OV.LIZ).remove(c11oyLIZIZ.LIZJ());
                                int iLIZJ = C11OQ.LIZJ(c11oyLIZIZ);
                                if (iLIZJ == 1) {
                                    DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: X.11M9
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            TTDownloader.inst(C11NB.LIZ()).bind(1, (DownloadStatusChangeListenerForInstall) null, (DownloadModel) c11oyLIZIZ.LJFF);
                                            TTDownloader.inst(C11NB.LIZ()).action(c11oyLIZIZ.LJFF.getDownloadUrl(), c11oyLIZIZ.LJFF.getId(), 2, c11oyLIZIZ.LJI, new AdDownloadController.Builder().build());
                                            try {
                                                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_download_task_info", 0);
                                                JSONObject jSONObject2 = new JSONObject();
                                                jSONObject2.putOpt("raw_data", c11oyLIZIZ.LJII);
                                                jSONObject2.putOpt("time_stamp", Long.valueOf(System.currentTimeMillis()));
                                                sharedPreferences.edit().putString(C0HJ7.LIZ(c11oyLIZIZ.LJFF.getDownloadUrl()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)).apply();
                                                KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_info_key_url", 0).edit().putString(C0HJ7.LIZ(c11oyLIZIZ.LJFF.getDownloadUrl()), c11oyLIZIZ.LJFF.getDownloadUrl()).apply();
                                                SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_group_info", 0);
                                                String strOptString = c11oyLIZIZ.LJII.optString("task_group", "");
                                                if (!TextUtils.isEmpty(strOptString)) {
                                                    sharedPreferences2.edit().putString(c11oyLIZIZ.LJFF.getDownloadUrl(), strOptString).apply();
                                                }
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.GAppOrderDownloaderOld$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                            }
                                        }
                                    });
                                }
                                C11OV.LJII(c11oyLIZIZ, c11op, iLIZJ);
                            }
                        } else {
                            C11OP c11op2 = (C11OP) ((ConcurrentHashMap) this.LIZ).get(c11oyLIZIZ.LIZJ());
                            if (c11op2 != null) {
                                c11op2.nextRequestInterval = c11oyLIZIZ.LJ;
                                c11op2.lastRequestTime = System.currentTimeMillis();
                                editorEdit.putString(c11oyLIZIZ.LIZJ(), c11op2.toString());
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.gap7", "hres1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalInfo.getTTMonitor().monitorException(e, "OrderDownloader getOrdersFromJson");
                }
            }
            editorEdit.apply();
            return;
        }
        C11OV.LJIIL(c11op, -2, "");
    }
}
