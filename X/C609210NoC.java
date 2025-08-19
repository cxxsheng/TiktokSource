package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C609210NoC extends AbstractC609120No3<WindowV2ProductItemVO> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C609210NoC(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC609120No3
    public void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
        if (windowV2ProductItemVO != 0) {
            this.e = windowV2ProductItemVO;
            LLJLIL(windowV2ProductItemVO);
            this.b.LJI(windowV2ProductItemVO);
        }
    }

    public void LLJLIL(WindowV2ProductItemVO item) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(item, "item");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7g);
        List<String> list = item.h;
        Integer numValueOf2 = null;
        if (!list.isEmpty()) {
            GenericDraweeView draweeView = (GenericDraweeView) getQuery().find(R.id.y7e).view();
            ECUrlModel eCUrlModel = new ECUrlModel();
            eCUrlModel.setUri((String) CollectionsKt___CollectionsKt.firstOrNull((List) list));
            eCUrlModel.setUrlList(list);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth());
                numValueOf2 = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight());
            } else {
                numValueOf = null;
            }
            Intrinsics.checkNotNullParameter(draweeView, "draweeView");
            ImageHelper.LIZJ(draweeView, eCUrlModel.getUrlList(), this.a.LJII(), numValueOf, numValueOf2, null, null);
        }
    }
}
