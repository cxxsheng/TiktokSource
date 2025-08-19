package com.bytedance.android.gamecp.business.orderdownload.order.model;

import X.C11LO;
import X.C11ME;
import X.C11OO;
import X.C11UI;
import X.C11UP;
import X.C19533811Nt;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceInfo;
import com.bytedance.android.gamecp.business.orderdownload.order.constant.GameOrderConstant$RESERVE_TYPE;
import com.bytedance.android.gamecp.business.orderdownload.order.constant.GameOrderConstant$TAG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCustomOrderItem extends C11OO {
    public long LJIIIIZZ;
    public Boolean LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public GResourceInfo LJIILJJIL;
    public int LJIILL;

    public final String LIZLLL() {
        return super.LIZ();
    }

    public final String LIZJ() {
        if (LJFF()) {
            return GameOrderConstant$TAG.TAG_ORDER_UPDATE.getTag();
        }
        return "order_download";
    }

    public final boolean LJFF() {
        JSONObject jSONObject;
        C11UI c11ui = this.LJI;
        if (c11ui == null || (jSONObject = c11ui.LJIIIZ) == null || jSONObject.optInt("reserve_type", GameOrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType()) != GameOrderConstant$RESERVE_TYPE.ORDER_UPDATE.getType()) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        JSONObject jSONObject;
        Boolean bool = this.LJIIIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        this.LJIIIZ = Boolean.FALSE;
        C11UI c11ui = this.LJI;
        if (c11ui != null && (jSONObject = c11ui.LJIIIZ) != null) {
            String strOptString = jSONObject.optString("product_type");
            if (!TextUtils.isEmpty(strOptString) && strOptString.equals("live_union")) {
                this.LJIIIZ = Boolean.TRUE;
            }
        }
        return this.LJIIIZ.booleanValue();
    }

    @Override // X.C11OO
    public final String LIZ() {
        int type;
        JSONObject jSONObject;
        String str = this.LJIIL;
        if (str != null) {
            return str;
        }
        if (TextUtils.isEmpty(this.LJIIJ)) {
            this.LJIIL = super.LIZ();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(super.LIZ());
            sb.append(this.LJIIJ);
            this.LJIIL = StringBuilderCache.release(sb);
        }
        if (LJFF()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJIIL);
            sb2.append("r");
            C11UI c11ui = this.LJI;
            if (c11ui != null && (jSONObject = c11ui.LJIIIZ) != null) {
                type = jSONObject.optInt("reserve_type", GameOrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType());
            } else {
                type = GameOrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType();
            }
            sb2.append(type);
            this.LJIIL = StringBuilderCache.release(sb2);
        }
        return this.LJIIL;
    }

    @Override // X.C11OO
    public final String toString() throws JSONException {
        int i;
        JSONObject jSONObjectLIZIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("next_interval", this.LIZ);
            jSONObject.put("last_time", this.LIZIZ);
            jSONObject.put("order_id", this.LIZJ);
            if (!TextUtils.isEmpty(this.LJIIJJI)) {
                jSONObject.put("game_name", this.LJIIJJI);
            }
            jSONObject.put("biz_type", this.LIZLLL);
            jSONObject.put("order_url", this.LJ);
            if (this.LJFF) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("event_v3", i);
            C11UI c11ui = this.LJI;
            if (c11ui == null) {
                jSONObjectLIZIZ = null;
            } else {
                jSONObjectLIZIZ = c11ui.LIZIZ();
            }
            jSONObject.put("download_model", jSONObjectLIZIZ);
            jSONObject.put("order_time", this.LJII);
            jSONObject.put("user_id", this.LJIIJ);
            if (C19533811Nt.LJIIIZ()) {
                GResourceInfo gResourceInfo = this.LJIILJJIL;
                if (gResourceInfo != null) {
                    jSONObject.put("resource_info", C11ME.LIZ(gResourceInfo));
                }
                jSONObject.put("shelved_time", this.LJIIIIZZ);
            }
            jSONObject.put("resource_download_flag", this.LJIILL);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.mo.GameCustomOrderItem", "tstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static GameCustomOrderItem LIZIZ(String str) {
        boolean z;
        GameCustomOrderItem gameCustomOrderItem = new GameCustomOrderItem();
        if (TextUtils.isEmpty(str)) {
            return gameCustomOrderItem;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            gameCustomOrderItem.LIZ = C11UP.LJ(jSONObject, "next_interval");
            gameCustomOrderItem.LIZIZ = C11UP.LJ(jSONObject, "last_time");
            gameCustomOrderItem.LIZJ = jSONObject.optString("order_id");
            gameCustomOrderItem.LJIIJJI = jSONObject.optString("game_name");
            gameCustomOrderItem.LIZLLL = jSONObject.optString("biz_type");
            gameCustomOrderItem.LJ = jSONObject.optString("order_url");
            if (jSONObject.optInt("event_v3", 1) == 1) {
                z = true;
            } else {
                z = false;
            }
            gameCustomOrderItem.LJFF = z;
            gameCustomOrderItem.LJI = C11UI.LIZ(jSONObject.optJSONObject("download_model"));
            gameCustomOrderItem.LJII = C11UP.LJ(jSONObject, "order_time");
            gameCustomOrderItem.LJIIIIZZ = jSONObject.optLong("shelved_time");
            gameCustomOrderItem.LJIIJ = jSONObject.optString("user_id");
            if (!C19533811Nt.LJIIIZ()) {
                C11LO.LIZ("GPreDownloadRes", "对照组，parseResourceInfo return");
            } else {
                try {
                    String strOptString = jSONObject.optString("resource_info");
                    if (strOptString != null && strOptString.length() > 0) {
                        gameCustomOrderItem.LJIILJJIL = (GResourceInfo) new Gson().fromJson(strOptString, GResourceInfo.class);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.gameresource.pre30.gpr", "pares2i", "java/lang/Exception", ProfileManager.VERSION);
                    C11LO.LIZIZ("GPreDownloadRes", "parseResourceInfo，error", e);
                }
            }
            gameCustomOrderItem.LJIILL = jSONObject.optInt("resource_download_flag");
            return gameCustomOrderItem;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.orderdownload.ord.mo.GameCustomOrderItem", "fstr", "org/json/JSONException", ProfileManager.VERSION);
            return gameCustomOrderItem;
        }
    }
}
