package X;

import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@ABKey("live_preview_bottom_mask_alpha_setting")
/* renamed from: X.0ZTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904540ZTt {
    public static final boolean LIZ;

    static {
        boolean z;
        if (LIZ() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
    }

    public static float LIZ() {
        Map linkedHashMap;
        Float floatOrNull;
        Integer intOrNull;
        ILive live;
        InterfaceC902890ZNk featureOuterService;
        IFeatureService iFeatureServiceLIZ;
        InterfaceC912590ZkM featureManager;
        float floatValue = ABManager.getInstance().getFloatValue(true, "live_preview_bottom_mask_alpha_setting", 31744, 0.25f) * 2.0f;
        if (TTLiveService.getLiveService() != null) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL == null || (linkedHashMap = (Map) iLiveOuterServiceLLLLLLIL.LLLLIIIILLL(new LinkedHashMap(), "preview_mask_strategy")) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            if (!linkedHashMap.isEmpty()) {
                String str = (String) linkedHashMap.get("strategy_type");
                if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null && intOrNull.intValue() != 0) {
                    ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL2 != null && (live = iLiveOuterServiceLLLLLLIL2.getLive()) != null && (featureOuterService = live.getFeatureOuterService()) != null && (iFeatureServiceLIZ = ((C902900ZNl) featureOuterService).LIZ()) != null && (featureManager = iFeatureServiceLIZ.getFeatureManager()) != null) {
                        String str2 = (String) linkedHashMap.get("predict_key");
                        if (str2 == null) {
                            str2 = "";
                        }
                        return ((Number) featureManager.getFeature(str2, Float.valueOf(floatValue))).floatValue();
                    }
                    return floatValue;
                }
                String str3 = (String) linkedHashMap.get("alpha");
                if (str3 == null || (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str3)) == null) {
                    return floatValue;
                }
                return floatOrNull.floatValue();
            }
            return floatValue;
        }
        return floatValue;
    }
}
