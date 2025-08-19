package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import kotlin.jvm.JvmStatic;

@ABKey("life_service_poi_rate_list")
/* renamed from: X.0omK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490410omK {
    @JvmStatic
    public static final boolean LIZ(Integer num) {
        int value = UgcSceneType.POI_UGC_LIST.getValue();
        if (num == null || num.intValue() != value || ABManager.getInstance().getIntValue(true, "life_service_poi_rate_list", 31744, 0) == 0) {
            return false;
        }
        return true;
    }
}
