package com.bytedance.android.ec.window.base.product.presenter.element.addCart;

import X.AbstractC609120No3;
import X.C606020Nj3;
import X.C608240Nmd;
import X.C608480Nn1;
import X.C608540Nn7;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.window.base.common.datachannel.ECWindowProductForm;
import com.bytedance.android.ec.window.base.common.datachannel.ECWindowSourceMethod;
import com.bytedance.android.ec.window.base.common.datachannel.ECWindowStoreType;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.window.shop.router.WindowEntranceInfoScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ECWindowProductCardAddCartElementPresenter extends AbstractC609120No3<WindowV2ProductItemVO> {
    public final Lazy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowProductCardAddCartElementPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 79));
    }

    @Override // X.AbstractC609120No3
    public final void LLJL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        PageFinder pageFinderVia = PageFinder.via(getView());
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "product");
        EcomBcmTracker.setUnitParams(pageFinderVia, bcmParams);
        if (Intrinsics.areEqual(v, this.g.getValue())) {
            WindowV2ProductItemVO windowV2ProductItemVO = this.e;
            if (windowV2ProductItemVO != null) {
                this.b.LJIIIIZZ(windowV2ProductItemVO);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c3406.d18983_i");
                sb.append(windowV2ProductItemVO.C.LIZ(C608240Nmd.LJJIII));
                String strRelease = StringBuilderCache.release(sb);
                C608480Nn1 c608480Nn1 = C608480Nn1.LJFF;
                QContext qContext = getQContext();
                FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                    fragmentActivityFindFragmentActivity = qContext.activity();
                }
                ECWindowStoreType eCWindowStoreType = ECWindowStoreType.WINDOW;
                ECWindowSourceMethod eCWindowSourceMethod = ECWindowSourceMethod.LIVE_TOP;
                ECWindowProductForm eCWindowProductForm = ECWindowProductForm.SINGLE_PRODUCT;
                String strLIZJ = this.a.LIZJ();
                String str = "";
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                String strLIZ = this.a.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                Pair[] pairArr = new Pair[7];
                String strLIZJ2 = this.a.LIZJ();
                if (strLIZJ2 == null) {
                    strLIZJ2 = "";
                }
                pairArr[0] = TuplesKt.to("author_id", strLIZJ2);
                String strLIZJ3 = this.a.LIZJ();
                if (strLIZJ3 == null) {
                    strLIZJ3 = "";
                }
                pairArr[1] = TuplesKt.to("anchor_id", strLIZJ3);
                String str2 = windowV2ProductItemVO.b;
                if (str2 == null) {
                    str2 = "";
                }
                pairArr[2] = TuplesKt.to("promotion_id", str2);
                pairArr[3] = TuplesKt.to("carrier_source", "store_page");
                pairArr[4] = TuplesKt.to("source_method", "live_top");
                pairArr[5] = TuplesKt.to("tab_name_second", "live_top_101");
                pairArr[6] = TuplesKt.to("product_form", eCWindowProductForm.getDes());
                C608540Nn7 c608540Nn7 = new C608540Nn7(eCWindowStoreType, eCWindowSourceMethod, eCWindowProductForm, strLIZJ, strLIZ, MapsKt__MapsKt.mutableMapOf(pairArr));
                Function1<Integer, Unit> function1LIZIZ = this.a.LIZIZ();
                Function3<String, String, Long, Unit> function3LIZLLL = this.a.LIZLLL();
                BtmModel btmModel = new BtmModel();
                btmModel.setBtm(strRelease);
                PageFinder pageFinderVia2 = PageFinder.via(getView());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                btmModel.setPageFinder(pageFinderVia2);
                String strLIZJ4 = this.a.LIZJ();
                if (strLIZJ4 != null) {
                    str = strLIZJ4;
                }
                btmModel.setBcm(C606020Nj3.LIZ(windowV2ProductItemVO, str));
                c608480Nn1.LIZ(fragmentActivityFindFragmentActivity, windowV2ProductItemVO, c608540Nn7, strRelease, function1LIZIZ, function3LIZLLL, btmModel, WindowEntranceInfoScene.ADD_TO_CART);
                return;
            }
            return;
        }
        WindowV2ProductItemVO windowV2ProductItemVO2 = this.e;
        if (windowV2ProductItemVO2 == null) {
            return;
        }
        this.b.LIZIZ(windowV2ProductItemVO2);
    }
}
