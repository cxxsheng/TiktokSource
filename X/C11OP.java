package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.order.OrderConstant$RESERVE_TYPE;
import com.bytedance.gamecenter.base.order.OrderConstant$TAG;
import com.bytedance.gamecenter.base.order.preres.GResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.addownload.model.OrderItem;
import com.ss.android.downloadlib.utils.ToolUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11OP, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OP extends OrderItem {
    public long LIZ;
    public Boolean LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public GResourceInfo LJI;
    public int LJII;

    public final String LIZLLL() {
        return super.getKey();
    }

    public final String LIZJ() {
        if (LJFF()) {
            return OrderConstant$TAG.TAG_ORDER_UPDATE.getTag();
        }
        return "order_download";
    }

    public final boolean LJ() {
        Boolean bool = this.LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        this.LIZIZ = Boolean.FALSE;
        AdDownloadModel adDownloadModel = this.downloadModel;
        if (adDownloadModel != null && adDownloadModel.getExtra() != null) {
            String strOptString = this.downloadModel.getExtra().optString("product_type");
            if (!TextUtils.isEmpty(strOptString) && strOptString.equals("live_union")) {
                this.LIZIZ = Boolean.TRUE;
            }
        }
        return this.LIZIZ.booleanValue();
    }

    public final boolean LJFF() {
        JSONObject extra;
        AdDownloadModel adDownloadModel = this.downloadModel;
        if (adDownloadModel == null || (extra = adDownloadModel.getExtra()) == null || extra.optInt("reserve_type", OrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType()) != OrderConstant$RESERVE_TYPE.ORDER_UPDATE.getType()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.downloadlib.addownload.model.OrderItem
    public final String getKey() {
        int type;
        JSONObject extra;
        String str = this.LJ;
        if (str != null) {
            return str;
        }
        if (TextUtils.isEmpty(this.LIZJ)) {
            this.LJ = super.getKey();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(super.getKey());
            sb.append(this.LIZJ);
            this.LJ = StringBuilderCache.release(sb);
        }
        if (LJFF()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJ);
            sb2.append("r");
            AdDownloadModel adDownloadModel = this.downloadModel;
            if (adDownloadModel != null && (extra = adDownloadModel.getExtra()) != null) {
                type = extra.optInt("reserve_type", OrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType());
            } else {
                type = OrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType();
            }
            sb2.append(type);
            this.LJ = StringBuilderCache.release(sb2);
        }
        return this.LJ;
    }

    @Override // com.ss.android.downloadlib.addownload.model.OrderItem
    public final String toString() throws JSONException {
        int i;
        JSONObject json;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("next_interval", this.nextRequestInterval);
            jSONObject.put("last_time", this.lastRequestTime);
            jSONObject.put("order_id", this.orderId);
            if (!TextUtils.isEmpty(this.LIZLLL)) {
                jSONObject.put("game_name", this.LIZLLL);
            }
            jSONObject.put("biz_type", this.bizType);
            jSONObject.put("order_url", this.orderUrl);
            if (this.eventV3) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("event_v3", i);
            AdDownloadModel adDownloadModel = this.downloadModel;
            if (adDownloadModel == null) {
                json = null;
            } else {
                json = adDownloadModel.toJson();
            }
            jSONObject.put("download_model", json);
            jSONObject.put("order_time", this.orderTime);
            jSONObject.put("user_id", this.LIZJ);
            if (C19533711Ns.LJIIIZ()) {
                GResourceInfo gResourceInfo = this.LJI;
                if (gResourceInfo != null) {
                    jSONObject.put("resource_info", C0PKN.LIZ(gResourceInfo));
                }
                jSONObject.put("shelved_time", this.LIZ);
            }
            jSONObject.put("resource_download_flag", this.LJII);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.cus25", "tstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static C11OP LIZ(OrderItem orderItem) {
        C11OP c11op = new C11OP();
        c11op.orderId = orderItem.orderId;
        c11op.nextRequestInterval = orderItem.nextRequestInterval;
        c11op.lastRequestTime = orderItem.lastRequestTime;
        c11op.bizType = orderItem.bizType;
        c11op.orderUrl = orderItem.orderUrl;
        c11op.eventV3 = orderItem.eventV3;
        c11op.downloadModel = orderItem.downloadModel;
        c11op.orderTime = orderItem.orderTime;
        return c11op;
    }

    public static C11OP LIZIZ(String str) {
        boolean z;
        C11OP c11op = new C11OP();
        if (TextUtils.isEmpty(str)) {
            return c11op;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            c11op.nextRequestInterval = ToolUtils.optLong(jSONObject, "next_interval");
            c11op.lastRequestTime = ToolUtils.optLong(jSONObject, "last_time");
            c11op.orderId = jSONObject.optString("order_id");
            c11op.LIZLLL = jSONObject.optString("game_name");
            c11op.bizType = jSONObject.optString("biz_type");
            c11op.orderUrl = jSONObject.optString("order_url");
            if (jSONObject.optInt("event_v3", 1) == 1) {
                z = true;
            } else {
                z = false;
            }
            c11op.eventV3 = z;
            c11op.downloadModel = AdDownloadModel.fromJson(jSONObject.optJSONObject("download_model"));
            c11op.orderTime = ToolUtils.optLong(jSONObject, "order_time");
            c11op.LIZ = jSONObject.optLong("shelved_time");
            c11op.LIZJ = jSONObject.optString("user_id");
            if (C19533711Ns.LJIIIZ()) {
                try {
                    String strOptString = jSONObject.optString("resource_info");
                    if (strOptString != null && strOptString.length() > 0) {
                        c11op.LJI = (GResourceInfo) new Gson().fromJson(strOptString, GResourceInfo.class);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.pre30.gpr", "pares2i", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            c11op.LJII = jSONObject.optInt("resource_download_flag");
            return c11op;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.gam1.ba.ord.cus25", "fstr", "org/json/JSONException", ProfileManager.VERSION);
            return c11op;
        }
    }
}
