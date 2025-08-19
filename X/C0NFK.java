package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.util.BcmExtKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NFK, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NFK {
    public static final C0NFK LIZ = new C0NFK();

    public static HashMap LIZIZ(PageFinder pageFinder) {
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        HashMap map = new HashMap();
        for (Map.Entry<String, Object> entry : BtmSDK.INSTANCE.createReportParams("c5962.d531010", pageFinder).entrySet()) {
            Object value = entry.getValue();
            if ((value instanceof String) && value != null) {
                map.put(entry.getKey(), value);
            }
        }
        return map;
    }

    public static void LJ(String btmID, JSONObject obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(btmID, "btmID");
        BtmExtKt.putBtmId(obj, btmID);
    }

    public static Map LIZJ(Fragment page, Map params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(page, "page");
        PageFinder pageFinderVia = PageFinder.via(page);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return LIZLLL(pageFinderVia, params, z);
    }

    public static Map LIZLLL(PageFinder pageFinder, Map map, boolean z) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.btm1", "gbtmi", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("btm");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bcm");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        Intrinsics.checkNotNull(strOptString);
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strOptString, Boolean.valueOf(z));
        btmItemBuilder.withPageFinder(pageFinder);
        JSONObject jSONObjectCreateBtmChain = btmSDK.createBtmChain(btmItemBuilder.build());
        if (z && jSONObjectOptJSONObject != null) {
            BcmParams bcmParams = new BcmParams();
            bcmParams.merge(jSONObjectOptJSONObject);
            BcmSDK.LIZ.appendUnitParams(pageFinder, "ecom_entrance", bcmParams);
        }
        if (z) {
            return MapsKt__MapsKt.emptyMap();
        }
        return BtmExtKt.toMap(jSONObjectCreateBtmChain);
    }

    public static String LIZ(String btm, boolean z, View view, BcmParams bcmParams) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btm, Boolean.valueOf(z));
        btmItemBuilder.withView(view);
        if (bcmParams != null) {
            BcmExtKt.setDescription(btmItemBuilder, bcmParams);
        }
        return btmSDK.createBtmId(btmItemBuilder.build());
    }
}
