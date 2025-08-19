package X;

import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.util.BcmExtKt;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.bcm.track.api.extensions.EcomBcmTrackExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615610NyW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bc.bcm1", "cop", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    @JvmStatic
    public static final String LIZLLL(View view, BcmParams bcmParams, String btm) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btm, Boolean.FALSE);
        btmItemBuilder.withPageFinder(PageFinder.via(view));
        if (bcmParams != null) {
            BcmExtKt.setDescription(btmItemBuilder, bcmParams);
        }
        return btmItemBuilder.obtainEventBtmParams();
    }

    @JvmStatic
    public static final String LIZIZ(View view, JSONObject jSONObject, String str, String str2, String str3, String str4, String str5, String str6, String btm, String str7, BcmParams bcmParams, boolean z) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        JSONObject jSONObject2 = new JSONObject();
        LIZ(jSONObject, jSONObject2);
        if (str6 != null) {
            jSONObject2.put("pipeline_version", str6);
        }
        BcmParams bcmParams2 = new BcmParams();
        bcmParams2.put("search_params", jSONObject2);
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btm, Boolean.valueOf(z));
        PageFinder pageFinder = new PageFinder();
        pageFinder.btmPageId = null;
        pageFinder.view = view;
        btmItemBuilder.withPageFinder(pageFinder);
        btmItemBuilder.withView(view);
        BcmExtKt.setDescription(btmItemBuilder, bcmParams);
        if (str != null) {
            bcmParams2.put("enter_from", str);
        }
        if (str2 != null) {
            bcmParams2.put("ecom_entrance_form", str2);
        }
        if (str3 != null) {
            bcmParams2.put("enter_from_merge", str3);
        }
        if (str4 != null) {
            bcmParams2.put("enter_method", str4);
        }
        if (str5 != null) {
            bcmParams2.put("entrance_location", str5);
        }
        if (str7 != null) {
            bcmParams2.put("bst_group_type", str7);
        }
        EcomBcmTrackExtKt.setUnitEcomTrackParams(btmItemBuilder, bcmParams2);
        return btmItemBuilder.createBtmId();
    }
}
