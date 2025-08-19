package X;

import com.bytedance.android.bst.impl.alogemit.AppLogEmitter;
import com.bytedance.android.btm.api.model.EventModelV1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1F10, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F10 {
    public final AppLogEmitter LIZ = new AppLogEmitter();
    public final Gson LIZIZ = new Gson();
    public C2304181F0z LIZJ = new C2304181F0z();

    public final void LIZ(EventModelV1 eventModelV1) throws JSONException {
        JSONObject ext_json;
        if (!this.LIZJ.LIZJ()) {
            return;
        }
        if (((!Intrinsics.areEqual(eventModelV1.getEvent(), "click_product")) && (!Intrinsics.areEqual(eventModelV1.getEvent(), "click_product_bst"))) || (ext_json = eventModelV1.getExt_json()) == null || ext_json.has("bst_back_up_tag")) {
            return;
        }
        ext_json.put("bst_back_up_tag", ProfileManager.VERSION);
        String strOptString = ext_json.optString("btm");
        if (strOptString == null) {
            strOptString = ext_json.optString("btm_id");
        }
        if (strOptString != null && strOptString.length() != 0) {
            Iterator<String> it = this.LIZJ.LIZ().iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.startsWith$default(strOptString, it.next(), false, 2, null)) {
                    if (Intrinsics.areEqual(eventModelV1.getEvent(), "click_product")) {
                        Gson gson = this.LIZIZ;
                        JSONObject ext_json2 = ((EventModelV1) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, eventModelV1), EventModelV1.class)).getExt_json();
                        if (ext_json2 != null) {
                            ext_json2.put("bst_is_back_up", ProfileManager.VERSION);
                            ext_json2.put("bst_platform", "native");
                            ext_json2.put("is_bst", ProfileManager.VERSION);
                            if (this.LIZJ.LIZIZ().length() > 0) {
                                AppLogEmitter appLogEmitter = this.LIZ;
                                String strLIZIZ = this.LIZJ.LIZIZ();
                                appLogEmitter.getClass();
                                AppLogEmitter.LIZ("send_direct_event", strLIZIZ, ext_json2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }
}
