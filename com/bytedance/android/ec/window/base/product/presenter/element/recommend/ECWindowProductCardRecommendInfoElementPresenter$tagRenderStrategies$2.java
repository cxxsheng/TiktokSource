package com.bytedance.android.ec.window.base.product.presenter.element.recommend;

import X.C0DU9;
import X.C337620D5h;
import Y.ACListenerS27S0200000_14;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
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
public /* synthetic */ class ECWindowProductCardRecommendInfoElementPresenter$tagRenderStrategies$2 extends FunctionReferenceImpl implements Function2<WindowV2ProductItemVO, ECRitTag, Unit> {
    public ECWindowProductCardRecommendInfoElementPresenter$tagRenderStrategies$2(Object obj) {
        super(2, obj, ECWindowProductCardRecommendInfoElementPresenter.class, "initRankRecommend", "initRankRecommend(Lcom/bytedance/android/ec/window/base/repository/vo/WindowV2ProductItemVO;Lcom/bytedance/android/ec/model/response/ECRitTag;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(WindowV2ProductItemVO windowV2ProductItemVO, ECRitTag eCRitTag) {
        invoke2(windowV2ProductItemVO, eCRitTag);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(WindowV2ProductItemVO p0, ECRitTag p1) {
        int i;
        String str;
        String str2;
        String str3;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ECWindowProductCardRecommendInfoElementPresenter eCWindowProductCardRecommendInfoElementPresenter = (ECWindowProductCardRecommendInfoElementPresenter) this.receiver;
        ViewGroup viewGroup = (ViewGroup) eCWindowProductCardRecommendInfoElementPresenter.getQuery().find(R.id._4_d_res_0x7f0acae2).view();
        viewGroup.setVisibility(0);
        LayoutInflater.from(eCWindowProductCardRecommendInfoElementPresenter.getQContext().context()).inflate(R.layout.__res_0x7f0d0f19, viewGroup);
        GenericDraweeView genericDraweeView = (GenericDraweeView) eCWindowProductCardRecommendInfoElementPresenter.getQuery().find(R.id.vlr).view();
        ImageView imageView = (ImageView) eCWindowProductCardRecommendInfoElementPresenter.getQuery().find(R.id.vk3).view();
        ECUrlModel textIcon = p1.getTextIcon();
        if (textIcon != null && (urlList = textIcon.getUrlList()) != null && (!urlList.isEmpty())) {
            ImageHelper.LIZIZ(genericDraweeView, p1.getTextIcon(), null, null, null, null, null);
            genericDraweeView.setVisibility(0);
        } else {
            ExtensionsKt.gone(genericDraweeView);
        }
        if (C337620D5h.LIZJ(p1.getJumpUrl())) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        List<String> text = p1.getText();
        String str4 = null;
        if (text != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) text);
        } else {
            str = null;
        }
        List<String> text2 = p1.getText();
        if (text2 != null) {
            str4 = (String) CollectionsKt___CollectionsKt.getOrNull(text2, 1);
        }
        TextView textView = (TextView) eCWindowProductCardRecommendInfoElementPresenter.getQuery().find(R.id.qwi).view();
        TextView textView2 = (TextView) eCWindowProductCardRecommendInfoElementPresenter.getQuery().find(R.id.q88).view();
        textView.setText(str);
        if (C337620D5h.LIZJ(str4)) {
            textView2.setText(str4);
            textView2.setVisibility(0);
        } else {
            ExtensionsKt.gone(textView2);
        }
        Map<String, String> extraColors = p1.getExtraColors();
        if (extraColors != null && (str3 = extraColors.get("recommend_text_color")) != null) {
            ECColorUtils.INSTANCE.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(str3);
            if (numLIZIZ != null) {
                int iIntValue = numLIZIZ.intValue();
                textView.setTextColor(iIntValue);
                textView2.setTextColor(iIntValue);
            }
        }
        Map<String, String> extraParams = p1.getExtraParams();
        if (extraParams != null && (str2 = extraParams.get("recommend_text_font_size")) != null) {
            C0DU9.LJI(C337620D5h.LJIILJJIL(str2, 12), textView);
            C0DU9.LJI(C337620D5h.LJIILJJIL(str2, 12), textView2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS27S0200000_14(eCWindowProductCardRecommendInfoElementPresenter, p1, 24));
    }
}
