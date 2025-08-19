package X;

import android.graphics.Typeface;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.product.presenter.element.title.ECWindowProductCardTitleElementDefaultPresenter;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NnJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608660NnJ extends ECWindowProductCardTitleElementDefaultPresenter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C608660NnJ(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.bytedance.android.ec.window.base.product.presenter.element.title.ECWindowProductCardTitleElementDefaultPresenter
    public final void LLJLILLLLZIIL(WindowV2ProductItemVO item) {
        boolean z;
        List<ECRitTag> listLIZIZ;
        List<ECRitTag> listLIZJ;
        List<PromotionDiscountLabel> list;
        List<ECRitTag> listLIZLLL;
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7z);
        if (textView == null) {
            return;
        }
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        if (WindowConstDef.LIZ()) {
            C048J.LIZJ(textView, Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        } else {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        boolean z2 = false;
        int i = 1;
        if (this.a.LJ() == WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
            z = true;
        } else {
            z = false;
        }
        if ((item.o || (((list = item.n) != null && !list.isEmpty()) || ((listLIZLLL = item.LIZLLL()) != null && !listLIZLLL.isEmpty()))) && (((listLIZIZ = item.LIZIZ()) != null && !listLIZIZ.isEmpty()) || ((listLIZJ = item.LIZJ()) != null && !listLIZJ.isEmpty()))) {
            z2 = true;
        }
        if (item.F == 0) {
            if (z) {
                textView.setMaxLines(1);
                return;
            }
            if (!z2) {
                i = 2;
            }
            textView.setMaxLines(i);
            return;
        }
        textView.setEllipsize(null);
        int i2 = item.F;
        if (i2 == 1 || i2 == 2) {
            textView.setMaxLines(i2);
        }
    }
}
