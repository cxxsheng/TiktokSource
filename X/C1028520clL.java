package X;

import com.bytedance.android.btm.api.util.BtmExtKt;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0clL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028520clL {
    public static HashMap LIZ(SharePackage sharePackage) {
        JSONObject jSONObjectLJ;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        HashMap map2 = new HashMap();
        String string = sharePackage.getExtras().getString("qr_meta_params");
        if (string != null && (jSONObjectLJ = C1027390cjW.LJ(string)) != null && (map = BtmExtKt.toMap(jSONObjectLJ)) != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if ((key instanceof String) && (value instanceof String)) {
                    map2.put(key, value);
                }
            }
        }
        return map2;
    }
}
