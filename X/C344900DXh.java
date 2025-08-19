package X;

import android.content.Context;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.ec.common.api.AddCartListener;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344900DXh {
    public static void LIZ(Context context, int i, String originType, String originId, String promotionId, String productId, String authorId, String str, String roomId, String shopId, String trackExtra, boolean z, boolean z2, String str2, String str3, boolean z3, String str4, IBtmModel iBtmModel, String str5, Integer num, AddCartListener addCartListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originType, "originType");
        Intrinsics.checkNotNullParameter(originId, "originId");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(trackExtra, "trackExtra");
        IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
        if (iECCommonService != null) {
            iECCommonService.addCartDirectly(context, 201, i, originType, originId, promotionId, productId, authorId, str, roomId, shopId, trackExtra, z, null, null, z2, str2, str3, z3, str4, iBtmModel, false, null, str5, num, null, null, null, null, addCartListener, null, null, null, null);
        }
        if (str3 == null || str3.length() == 0) {
            ECExceptionMonitor.ensureNotReachHere("直播间加购缺少combo_id");
        }
    }
}
