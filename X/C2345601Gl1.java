package X;

import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345601Gl1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String stage, String str, Long l, LiveRoomParams liveRoomParams) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(stage, "stage");
        AbsBaseParams absBaseParams = liveRoomParams;
        if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
            if (liveRoomParams == null) {
                absBaseParams = BaseParams.INSTANCE;
            }
        } else {
            AbsBaseParams absBaseParamsLJJJIL = ControllerCenter.LIZLLL(str, null).LJJJIL();
            absBaseParams = absBaseParamsLJJJIL;
            if (absBaseParamsLJJJIL == null) {
                absBaseParams = BaseParams.INSTANCE;
            }
        }
        C622230OLy c622230OLy = new C622230OLy("ec_live_client_ai_preload_promotion_list", absBaseParams);
        c622230OLy.LIZJ("stage", stage);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        c622230OLy.LIZIZ(jLongValue, "api_duration");
        c622230OLy.LJII(null);
    }
}
