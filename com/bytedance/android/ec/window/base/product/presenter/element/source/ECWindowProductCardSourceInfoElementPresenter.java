package com.bytedance.android.ec.window.base.product.presenter.element.source;

import X.AbstractC609120No3;
import X.C357840Dtj;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ECWindowProductCardSourceInfoElementPresenter extends AbstractC609120No3<WindowV2ProductItemVO> implements View.OnClickListener {
    public final Lazy g;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        ((TextView) getQuery().find(R.id.y7v).view()).setText("");
        super.onUnBind();
    }

    @Override // X.AbstractC609120No3
    public final void LLJL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        WindowV2ProductItemVO windowV2ProductItemVO = this.e;
        if (windowV2ProductItemVO != null) {
            this.b.LJ(windowV2ProductItemVO);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowProductCardSourceInfoElementPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 87));
    }

    public void LLJLIL(WindowV2ProductItemVO item) {
        List<String> urlList;
        Intrinsics.checkNotNullParameter(item, "item");
        GenericDraweeView genericDraweeView = (GenericDraweeView) getQuery().find(R.id.y7w).view();
        if (item.x != null) {
            genericDraweeView.setVisibility(0);
            ECUrlModel eCUrlModel = item.x;
            if (eCUrlModel != null) {
                urlList = eCUrlModel.getUrlList();
            } else {
                urlList = null;
            }
            ImageHelper.LIZJ(genericDraweeView, urlList, this.a.LJII(), null, null, null, null);
            return;
        }
        genericDraweeView.setVisibility(8);
    }

    @Override // X.AbstractC609120No3
    public void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
        if (windowV2ProductItemVO == null) {
            return;
        }
        if (StringUtilsKt.isNonNullOrEmpty(windowV2ProductItemVO.g)) {
            View view = (View) this.g.getValue();
            if (view != null) {
                view.setVisibility(0);
            }
            LLJLIL(windowV2ProductItemVO);
            ((TextView) getQuery().find(R.id.y7v).view()).setText(windowV2ProductItemVO.g);
            if (StringUtilsKt.takeIfNotEmpty(windowV2ProductItemVO.r) != null) {
                Drawable drawable = ResUtilKt.getDrawable(R.drawable.__res_0x7f081a96);
                if (drawable != null) {
                    drawable.setBounds(0, C357840Dtj.LIZIZ(Double.valueOf(1.5d)), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(Double.valueOf(12.5d)));
                }
                TextView textView = (TextView) getQuery().find(R.id.y7v).view();
                textView.setCompoundDrawables(null, null, drawable, null);
                textView.setCompoundDrawablePadding(C357840Dtj.LIZIZ(Float.valueOf(1.0f)));
            } else {
                ((TextView) getQuery().find(R.id.y7v).view()).setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
            this.b.LIZJ(windowV2ProductItemVO);
            return;
        }
        View view2 = (View) this.g.getValue();
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }
}
