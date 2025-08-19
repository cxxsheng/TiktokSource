package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606020Nj3 {
    public static final /* synthetic */ int LIZ = 0;

    public static BcmParams LIZ(WindowV2ProductItemVO item, String str) {
        Intrinsics.checkNotNullParameter(item, "item");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("author_id", str);
        bcmParams.put("product_id", item.a);
        bcmParams.put("promotion_id", item.b);
        bcmParams.put("buyin_track", (String) item.C.LIZ(C608240Nmd.LJIL));
        bcmParams.put("c_biz_combo", (String) item.C.LIZ(C608240Nmd.LJIJJLI));
        bcmParams.put("bst_group_type", "product");
        bcmParams.merge((Map<String, ? extends Object>) item.M.getValue());
        return bcmParams;
    }

    public static String LIZJ(BcmParams bcmParams, PageFinder pageFinder, String originSchema, String btmId) {
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        Uri.Builder builderBuildUpon = Uri.parse(originSchema).buildUpon();
        String strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken(btmId, pageFinder, bcmParams);
        if (strCreateJumpSourceBtmToken != null) {
            builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LIZIZ(Context context, ECWindowViewModel viewModel, String originSchema, String sourceBtmId, PageFinder pageFinder, WindowV2ProductItemVO windowV2ProductItemVO) {
        BcmParams bcmParamsLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(sourceBtmId, "sourceBtmId");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        if (windowV2ProductItemVO == null) {
            bcmParamsLIZ = null;
        } else {
            bcmParamsLIZ = LIZ(windowV2ProductItemVO, viewModel.i.getAuthorId());
        }
        ECRouterService.INSTANCE.openSchema(context, LIZJ(bcmParamsLIZ, pageFinder, originSchema, sourceBtmId));
    }
}
