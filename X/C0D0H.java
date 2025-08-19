package X;

import android.text.TextUtils;
import com.bytedance.android.ec.core.utils.ECUrlBuilderV2;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;

/* renamed from: X.0D0H, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0H {
    public static final String LIZ(String str, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, String str2, Long l, boolean z) {
        if (str == null || !(!TextUtils.isEmpty(str))) {
            str = "";
        }
        ECUrlBuilderV2 eCUrlBuilderV2 = new ECUrlBuilderV2(str, false);
        if (l != null) {
            eCUrlBuilderV2.addParam("spell_group_id", l.longValue());
        }
        if (eCBoltParam != null) {
            String activityId = eCBoltParam.getActivityId();
            if (activityId != null && (!TextUtils.isEmpty(activityId))) {
                eCUrlBuilderV2.addParam("activity_id", activityId);
            }
            String newSourceId = eCBoltParam.getNewSourceId();
            if (newSourceId != null && (!TextUtils.isEmpty(newSourceId))) {
                eCUrlBuilderV2.addParam("new_source_id", newSourceId);
            }
        }
        if (str2 != null && (!TextUtils.isEmpty(str2))) {
            eCUrlBuilderV2.addParam("entrance_info", str2);
        }
        eCUrlBuilderV2.addParam("page_init_timestamp", System.currentTimeMillis());
        return C336300D0f.LIZ(C336300D0f.LIZ, eCUrlBuilderV2.toString(), eCAdLogExtra, z);
    }
}
