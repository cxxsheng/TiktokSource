package X;

import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftDetail;
import java.util.List;
import java.util.Map;

/* renamed from: X.0AWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268240AWl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ISpecifyGiftConfig iSpecifyGiftConfig, Map map) {
        long jLongValue;
        ISpecifyGiftDetail iSpecifyGiftDetail;
        if (iSpecifyGiftConfig != null) {
            List<Long> giftIds = iSpecifyGiftConfig.getGiftIds();
            if (!giftIds.isEmpty()) {
                jLongValue = giftIds.get(0).longValue();
            } else {
                jLongValue = 0;
            }
            map.put("focus_gift_id", String.valueOf(jLongValue));
            Map<Long, ISpecifyGiftDetail> giftMap = iSpecifyGiftConfig.getGiftMap();
            if ((!giftMap.isEmpty()) && (iSpecifyGiftDetail = giftMap.get(Long.valueOf(jLongValue))) != null) {
                map.put("focus_gift_name", iSpecifyGiftDetail.getGiftName());
            }
        }
    }
}
