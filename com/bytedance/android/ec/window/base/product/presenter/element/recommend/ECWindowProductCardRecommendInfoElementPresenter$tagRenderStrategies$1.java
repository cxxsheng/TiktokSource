package com.bytedance.android.ec.window.base.product.presenter.element.recommend;

import X.C0DU9;
import X.C337620D5h;
import Y.ACListenerS27S0200000_14;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowProductCardRecommendInfoElementPresenter$tagRenderStrategies$1 extends FunctionReferenceImpl implements Function2<WindowV2ProductItemVO, ECRitTag, Unit> {
    public ECWindowProductCardRecommendInfoElementPresenter$tagRenderStrategies$1(Object obj) {
        super(2, obj, ECWindowProductCardRecommendInfoElementPresenter.class, "initInventoryRecommend", "initInventoryRecommend(Lcom/bytedance/android/ec/window/base/repository/vo/WindowV2ProductItemVO;Lcom/bytedance/android/ec/model/response/ECRitTag;)V", 0);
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
        String str4;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ECWindowProductCardRecommendInfoElementPresenter eCWindowProductCardRecommendInfoElementPresenter = (ECWindowProductCardRecommendInfoElementPresenter) this.receiver;
        ViewGroup viewGroup = (ViewGroup) eCWindowProductCardRecommendInfoElementPresenter.getQuery().find(R.id._4_d_res_0x7f0acae2).view();
        viewGroup.setVisibility(0);
        LayoutInflater.from(PluginResourcesKt.pluginContext(eCWindowProductCardRecommendInfoElementPresenter.getQContext().context(), true)).inflate(R.layout.__res_0x7f0d0f17, viewGroup);
        TextView textView = (TextView) eCWindowProductCardRecommendInfoElementPresenter.getQuery().find(R.id.qwi).view();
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
        if (text != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) text);
        } else {
            str = null;
        }
        textView.setText(C337620D5h.LJIIIZ(str));
        int[] iArrPlus = new int[0];
        Map<String, String> extraColors = p1.getExtraColors();
        if (extraColors != null && (str4 = extraColors.get("text_bg_colors")) != null) {
            List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            for (String str5 : listSplit$default) {
                ECColorUtils.INSTANCE.getClass();
                arrayList.add(Integer.valueOf(C337620D5h.LJI(ECColorUtils.LIZIZ(str5))));
            }
            iArrPlus = ArraysKt___ArraysJvmKt.plus(iArrPlus, CollectionsKt___CollectionsKt.toIntArray(arrayList));
        }
        if (iArrPlus.length >= 2) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArrPlus);
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(ECDensityUtil.INSTANCE.getDp(10));
            viewGroup.setBackground(gradientDrawable);
        } else {
            viewGroup.setBackground(null);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS27S0200000_14(eCWindowProductCardRecommendInfoElementPresenter, p1, 24));
        Map<String, String> extraColors2 = p1.getExtraColors();
        if (extraColors2 != null && (str3 = extraColors2.get("recommend_text_color")) != null) {
            ECColorUtils.INSTANCE.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(str3);
            if (numLIZIZ != null) {
                textView.setTextColor(numLIZIZ.intValue());
            }
        }
        Map<String, String> extraParams = p1.getExtraParams();
        if (extraParams != null && (str2 = extraParams.get("recommend_text_font_size")) != null) {
            C0DU9.LJI(C337620D5h.LJIILJJIL(str2, 12), textView);
        }
    }
}
