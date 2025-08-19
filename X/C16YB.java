package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.poi.PoiTaskModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16YB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16YB {
    public static final String[] LJIIIZ = {"life_task_extra", "life_task_order_id", "life_task_type", "life_task_id", "life_task_name", "life_task_order_title"};
    public final PoiTaskModel LIZ;
    public final String LIZIZ;
    public final UrlModel LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;
    public final JSONObject LJII;
    public final JSONObject LJIIIIZZ;

    public final JSONObject LIZ() throws JSONException {
        if (this.LJIIIIZZ.has("poi_indirect") && this.LJIIIIZZ.has("life_product_id")) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("anchor_id", this.LIZIZ);
            jSONObject.put("anchor_title", this.LJ);
            Iterator<String> itKeys = this.LJIIIIZZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!ArraysKt___ArraysKt.contains(LJIIIZ, next)) {
                    jSONObject.put(next, this.LJIIIIZZ.get(next));
                }
            }
            return jSONObject;
        }
        return null;
    }

    public C16YB(PoiTaskModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZIZ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJI = "";
        this.LJII = new JSONObject();
        this.LJIIIIZZ = new JSONObject();
        this.LIZ = item;
        try {
            String taskExtra = item.getTaskExtra();
            this.LJII = new JSONObject(taskExtra == null ? "{}" : taskExtra);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ta.pu.poi54", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            AnchorTransData anchorTransData = (AnchorTransData) GsonUtil.fromJson(item.getTaskContent(), AnchorTransData.class);
            JSONObject jSONObjectOptJSONObject = new JSONObject(anchorTransData.getAnchorContent()).optJSONObject(MiPushMessage.KEY_CONTENT);
            jSONObjectOptJSONObject = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
            this.LJIIIIZZ = jSONObjectOptJSONObject;
            String title = anchorTransData.getTitle();
            this.LJ = title == null ? "" : title;
            this.LIZJ = anchorTransData.getAnchorIcon();
            String id = anchorTransData.getId();
            this.LIZIZ = id == null ? "" : id;
            String anchorTag = anchorTransData.getAnchorTag();
            this.LIZLLL = anchorTag != null ? anchorTag : "";
            this.LJFF = anchorTransData.getBusinessType();
            String strOptString = jSONObjectOptJSONObject.optString("life_product_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            this.LJI = strOptString;
            Integer source = anchorTransData.getSource();
            if (source != null) {
                source.intValue();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.an.ta.pu.poi54", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C16YB(AnchorTransData anchorData) throws JSONException {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(anchorData, "anchorData");
        this.LIZIZ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJI = "";
        this.LJII = new JSONObject();
        this.LJIIIIZZ = new JSONObject();
        try {
            JSONObject jSONObject = new JSONObject(anchorData.getAnchorContent());
            this.LJIIIIZZ = jSONObject;
            jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_CONTENT);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ta.pu.poi54", "<i", "org/json/JSONException", ProfileManager.VERSION);
            new JSONObject();
        }
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        this.LJIIIIZZ = jSONObjectOptJSONObject;
        String title = anchorData.getTitle();
        this.LJ = title == null ? "" : title;
        this.LIZJ = anchorData.getAnchorIcon();
        String id = anchorData.getId();
        this.LIZIZ = id == null ? "" : id;
        String anchorTag = anchorData.getAnchorTag();
        this.LIZLLL = anchorTag != null ? anchorTag : "";
        this.LJFF = anchorData.getBusinessType();
        Integer source = anchorData.getSource();
        if (source != null) {
            source.intValue();
        }
        String strOptString2 = this.LJIIIIZZ.optString("life_product_id");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        this.LJI = strOptString2;
        PoiTaskModel poiTaskModel = new PoiTaskModel(null, null, null, null, null, null);
        poiTaskModel.setTaskContent(GsonUtil.toJson(anchorData));
        if (!TextUtils.isEmpty(this.LJIIIIZZ.optString("life_task_order_title"))) {
            strOptString = this.LJIIIIZZ.optString("life_task_order_title");
        } else {
            strOptString = this.LJIIIIZZ.optString("life_task_name");
        }
        poiTaskModel.setTaskName(strOptString);
        poiTaskModel.setTaskId(this.LJIIIIZZ.optString("life_task_id"));
        poiTaskModel.setTaskType(Integer.valueOf(this.LJIIIIZZ.optInt("life_task_type")));
        poiTaskModel.setTaskOrderId(this.LJIIIIZZ.optString("life_task_order_id"));
        this.LIZ = poiTaskModel;
        JSONObject jSONObjectOptJSONObject2 = this.LJIIIIZZ.optJSONObject("life_task_extra");
        jSONObjectOptJSONObject2 = jSONObjectOptJSONObject2 == null ? new JSONObject() : jSONObjectOptJSONObject2;
        this.LJII = jSONObjectOptJSONObject2;
        if (!StringsKt__StringsKt.isBlank(strOptString2)) {
            jSONObjectOptJSONObject2.put("product_id", strOptString2);
        }
        poiTaskModel.setTaskExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2));
    }
}
