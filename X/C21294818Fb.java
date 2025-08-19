package X;

import android.content.Context;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.coupon.AdCouponUtils;
import com.ss.android.ugc.aweme.commercialize.coupon.IAdCouponUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21294818Fb implements IAdCouponUtils {
    public static final C21294818Fb LIZIZ = new C21294818Fb();
    public final /* synthetic */ IAdCouponUtils LIZ;

    @Override // com.ss.android.ugc.aweme.commercialize.coupon.IAdCouponUtils
    public final void LIZ(IRoomState currentRoomState, Context context, String str) {
        Intrinsics.checkNotNullParameter(currentRoomState, "currentRoomState");
        this.LIZ.LIZ(currentRoomState, context, str);
    }

    public C21294818Fb() {
        IAdCouponUtils iAdCouponUtilsLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdCouponUtils.class, false);
        if (serviceFromMap != null) {
            iAdCouponUtilsLIZIZ = (IAdCouponUtils) serviceFromMap;
        } else {
            iAdCouponUtilsLIZIZ = AdCouponUtils.LIZIZ();
        }
        this.LIZ = iAdCouponUtilsLIZIZ;
    }
}
