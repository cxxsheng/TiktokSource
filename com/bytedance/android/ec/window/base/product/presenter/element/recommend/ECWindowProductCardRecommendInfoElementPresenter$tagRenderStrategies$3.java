package com.bytedance.android.ec.window.base.product.presenter.element.recommend;

import X.C0DU9;
import X.C337620D5h;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowProductCardRecommendInfoElementPresenter$tagRenderStrategies$3 extends FunctionReferenceImpl implements Function2<WindowV2ProductItemVO, ECRitTag, Unit> {
    public ECWindowProductCardRecommendInfoElementPresenter$tagRenderStrategies$3(Object obj) {
        super(2, obj, ECWindowProductCardRecommendInfoElementPresenter.class, "initPeopleSayRecommend", "initPeopleSayRecommend(Lcom/bytedance/android/ec/window/base/repository/vo/WindowV2ProductItemVO;Lcom/bytedance/android/ec/model/response/ECRitTag;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(WindowV2ProductItemVO windowV2ProductItemVO, ECRitTag eCRitTag) {
        invoke2(windowV2ProductItemVO, eCRitTag);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(WindowV2ProductItemVO p0, ECRitTag p1) {
        Boolean boolValueOf;
        String str;
        String str2;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ECWindowProductCardRecommendInfoElementPresenter eCWindowProductCardRecommendInfoElementPresenter = (ECWindowProductCardRecommendInfoElementPresenter) this.receiver;
        eCWindowProductCardRecommendInfoElementPresenter.getClass();
        ECUrlModel textIcon = p1.getTextIcon();
        String str3 = null;
        if (textIcon != null && (urlList = textIcon.getUrlList()) != null) {
            boolValueOf = Boolean.valueOf(!urlList.isEmpty());
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolValueOf, bool)) {
            eCWindowProductCardRecommendInfoElementPresenter.LLJLIL(p0);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) eCWindowProductCardRecommendInfoElementPresenter.getQuery().find(R.id._4_d_res_0x7f0acae2).view();
        viewGroup.setVisibility(0);
        LayoutInflater.from(eCWindowProductCardRecommendInfoElementPresenter.getQContext().context()).inflate(R.layout.__res_0x7f0d0f18, viewGroup);
        GenericDraweeView genericDraweeView = (GenericDraweeView) eCWindowProductCardRecommendInfoElementPresenter.getQuery().find(R.id.vlr).view();
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            ImageHelper.LIZIZ(genericDraweeView, p1.getTextIcon(), null, null, null, null, null);
            genericDraweeView.setVisibility(0);
        } else {
            ExtensionsKt.gone(genericDraweeView);
        }
        List<String> text = p1.getText();
        if (text != null) {
            str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) text);
        }
        TextView textView = (TextView) eCWindowProductCardRecommendInfoElementPresenter.getQuery().find(R.id.qwi).view();
        textView.setText(str3);
        Map<String, String> extraColors = p1.getExtraColors();
        if (extraColors != null && (str2 = extraColors.get("recommend_text_color")) != null) {
            ECColorUtils.INSTANCE.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(str2);
            if (numLIZIZ != null) {
                textView.setTextColor(numLIZIZ.intValue());
            }
        }
        Map<String, String> extraParams = p1.getExtraParams();
        if (extraParams == null || (str = extraParams.get("recommend_text_font_size")) == null) {
            return;
        }
        C0DU9.LJI(C337620D5h.LJIILJJIL(str, 12), textView);
    }
}
