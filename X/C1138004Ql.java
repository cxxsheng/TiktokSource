package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.04Ql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1138004Ql {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Map<String, String> LIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return new HashMap();
        }
        HashMap map = (HashMap) dataCenter.get("live_effect_ad_log_extra_map", (String) new HashMap());
        if (map != null) {
            return map;
        }
        return new HashMap();
    }
}
