package X;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338990DAo {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZJ(BtmModel btmModel) throws JSONException {
        Intrinsics.checkNotNullParameter(btmModel, "btmModel");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : BtmSDK.INSTANCE.createReportParams(btmModel.getBtm(), btmModel.getPageFinder()).entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return StringExtensionsKt.toMap(jSONObject);
    }

    public static void LIZ(BcmParams bcm, String str) {
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(bcm, "bcm");
        if (str != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str)) != null) {
            Iterator<String> itKeys = jSONObjectOrNull.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObjectOrNull.optString(next);
                Intrinsics.checkNotNull(next);
                bcm.put(next, strOptString);
            }
        }
    }

    public static String LIZIZ(Object page, String btm) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(btm, "btm");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btm, false);
        btmItemBuilder.withPageFinder(PageFinder.via(page));
        return btmSDK.createBtmId(btmItemBuilder.build());
    }
}
