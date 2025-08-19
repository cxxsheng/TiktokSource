package com.bytedance.android.ec.window.base.product.presenter.element.title;

import X.AbstractC609120No3;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.SpanUtil;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ECWindowProductCardTitleElementDefaultPresenter extends AbstractC609120No3<WindowV2ProductItemVO> implements View.OnClickListener {
    public Disposable g;
    public final FunctionReferenceImpl h;

    public void LLJLILLLLZIIL(WindowV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public String LLJLIL(WindowV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowProductCardTitleElementDefaultPresenter(Fragment fragment) {
        FunctionReferenceImpl eCWindowProductCardTitleElementDefaultPresenter$imageBinder$2;
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (((Boolean) WindowConstDef.LJIJJLI.getValue()).booleanValue()) {
            eCWindowProductCardTitleElementDefaultPresenter$imageBinder$2 = new ECWindowProductCardTitleElementDefaultPresenter$imageBinder$1(SpanUtil.INSTANCE);
        } else {
            eCWindowProductCardTitleElementDefaultPresenter$imageBinder$2 = new ECWindowProductCardTitleElementDefaultPresenter$imageBinder$2(SpanUtil.INSTANCE);
        }
        this.h = eCWindowProductCardTitleElementDefaultPresenter$imageBinder$2;
    }

    @Override // X.AbstractC609120No3
    public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
        Disposable disposable;
        if (windowV2ProductItemVO != null) {
            Disposable disposable2 = this.g;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            LLJLILLLLZIIL(windowV2ProductItemVO);
            Map<String, ? extends List<ECRitTag>> map = windowV2ProductItemVO.s;
            String name = LLJLIL(windowV2ProductItemVO);
            Intrinsics.checkNotNullParameter(name, "name");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7z);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                disposable = null;
            } else {
                disposable = (Disposable) ((Function6) this.h).invoke("ecom_shop_product_before", map, name, Float.valueOf(3.0f), Float.valueOf(14.0f), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            this.g = disposable;
        }
    }
}
