package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import kotlin.jvm.JvmStatic;

@ABKey("life_service_spu_rate_list")
/* renamed from: X.0omH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490380omH {
    @JvmStatic
    public static final boolean LIZ(Integer num) {
        int value = UgcSceneType.SPU_UGC_LIST.getValue();
        if (num == null || num.intValue() != value || ABManager.getInstance().getIntValue(true, "life_service_spu_rate_list", 31744, 0) == 0) {
            return false;
        }
        return true;
    }
}
