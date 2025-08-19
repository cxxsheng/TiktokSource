package X;

import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.product.presenter.element.title.ECWindowProductCardTitleElementDefaultPresenter;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NnI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608650NnI extends ECWindowProductCardTitleElementDefaultPresenter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C608650NnI(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.bytedance.android.ec.window.base.product.presenter.element.title.ECWindowProductCardTitleElementDefaultPresenter
    public final void LLJLILLLLZIIL(WindowV2ProductItemVO item) {
        List<ECRitTag> listLIZIZ;
        List<ECRitTag> listLIZJ;
        List<PromotionDiscountLabel> list;
        List<ECRitTag> listLIZLLL;
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = (TextView) getQuery().find(R.id.y7z).view();
        if (this.a.LJ() == WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
            textView.setMaxLines(1);
            return;
        }
        if ((!item.o && (((list = item.n) == null || list.isEmpty()) && ((listLIZLLL = item.LIZLLL()) == null || listLIZLLL.isEmpty()))) || (((listLIZIZ = item.LIZIZ()) == null || listLIZIZ.isEmpty()) && ((listLIZJ = item.LIZJ()) == null || listLIZJ.isEmpty()))) {
            textView.setMaxLines(2);
        } else {
            textView.setMaxLines(1);
        }
    }
}
