package com.bytedance.android.ec.store.product.presenter.element.title;

import X.AbstractC605140Nhd;
import X.C0NV7;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.SpanUtil;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.window.ShopWindowConstDef;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ECProductCardTitleElementDefaultPresenter extends AbstractC605140Nhd<StoreV2ProductItemVO> implements View.OnClickListener {
    public Disposable h;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECProductCardTitleElementDefaultPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (((Boolean) ShopWindowConstDef.LIZ.getValue()).booleanValue()) {
            new ECProductCardTitleElementDefaultPresenter$imageBinder$1(SpanUtil.INSTANCE);
        } else {
            new ECProductCardTitleElementDefaultPresenter$imageBinder$2(SpanUtil.INSTANCE);
        }
    }

    @Override // X.AbstractC605140Nhd
    public final void LLJL(StoreV2ProductItemVO storeV2ProductItemVO) {
        int iIntValue;
        if (storeV2ProductItemVO != null) {
            Disposable disposable = this.h;
            if (disposable != null) {
                disposable.dispose();
            }
            String str = storeV2ProductItemVO.d;
            TextView textView = (TextView) getQuery().find(R.id.y7z).view();
            if (this.a.LJ() == LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
                Integer numLJIILLIIL = this.a.LJIILLIIL();
                if (numLJIILLIIL != null) {
                    iIntValue = numLJIILLIIL.intValue();
                } else {
                    iIntValue = 1;
                }
                Lazy lazy = ExtensionsKt.LIZ;
                Intrinsics.checkNotNullParameter(textView, "<this>");
                if (iIntValue != textView.getMaxLines()) {
                    textView.setMaxLines(iIntValue);
                }
            } else {
                Lazy lazy2 = ExtensionsKt.LIZ;
                Intrinsics.checkNotNullParameter(textView, "<this>");
                if (2 != textView.getMaxLines()) {
                    textView.setMaxLines(2);
                }
            }
            Disposable disposableBuildPicturesTextSpanNewOpt = SpanUtil.INSTANCE.buildPicturesTextSpanNewOpt("ecom_shop_product_before", storeV2ProductItemVO.q, str, 3.0f, C0NV7.LIZ * 14.0f, (TextView) getQuery().find(R.id.y7z).view());
            if (disposableBuildPicturesTextSpanNewOpt != null) {
                this.h = disposableBuildPicturesTextSpanNewOpt;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
    }
}
