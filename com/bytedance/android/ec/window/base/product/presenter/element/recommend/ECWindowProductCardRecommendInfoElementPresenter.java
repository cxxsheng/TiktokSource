package com.bytedance.android.ec.window.base.product.presenter.element.recommend;

import X.AbstractC609120No3;
import X.C0DU9;
import X.C337620D5h;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.SpanUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.window.base.repository.vo.ECWindowTagListDTO;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.view.ECWindowTagListView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* loaded from: classes7.dex */
public final class ECWindowProductCardRecommendInfoElementPresenter extends AbstractC609120No3<WindowV2ProductItemVO> implements View.OnClickListener {
    public Disposable g;
    public final Map<String, KFunction<Unit>> h;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        getQuery().find(R.id.y7r).gone();
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id._4_d_res_0x7f0acae2).view();
        ExtensionsKt.gone(viewGroup);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new View.OnClickListener() { // from class: X.04eQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1190304eQ.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1190304eQ viewOnClickListenerC1190304eQ, View view) {
                String simpleName;
                viewOnClickListenerC1190304eQ.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1190304eQ.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.pro14.pre.el.rec2.ECWindowProductCardRecommendInfoElementPresenter$resetView$1", "com_bytedance_android_ec_window_base_product_presenter_element_recommend_ECWindowProductCardRecommendInfoElementPresenter$resetView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        getQuery().find(R.id._4_d_res_0x7f0acae2).view().setBackground(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowProductCardRecommendInfoElementPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = MapsKt__MapsKt.mapOf(TuplesKt.to(WindowRitTagEnum.WINDOW_SELLPOINT_INVENTORY.getLabelName(), new ECWindowProductCardRecommendInfoElementPresenter$tagRenderStrategies$1(this)), TuplesKt.to(WindowRitTagEnum.WINDOW_SELLPOINT_RANK.getLabelName(), new ECWindowProductCardRecommendInfoElementPresenter$tagRenderStrategies$2(this)), TuplesKt.to(WindowRitTagEnum.WINDOW_SELLPOINT_AUTHOR_SAY.getLabelName(), new ECWindowProductCardRecommendInfoElementPresenter$tagRenderStrategies$3(this)), TuplesKt.to(WindowRitTagEnum.WINDOW_LIMIT_TIME_SPECIAL.getLabelName(), new ECWindowProductCardRecommendInfoElementPresenter$tagRenderStrategies$4(this)), TuplesKt.to(WindowRitTagEnum.WINDOW_HOT_LIVE.getLabelName(), new ECWindowProductCardRecommendInfoElementPresenter$tagRenderStrategies$5(this)), TuplesKt.to(WindowRitTagEnum.WINDOW_EQUAL_LIVE.getLabelName(), new ECWindowProductCardRecommendInfoElementPresenter$tagRenderStrategies$6(this)));
    }

    @Override // X.AbstractC609120No3
    public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
        ECWindowTagListDTO eCWindowTagListDTO;
        if (windowV2ProductItemVO != null) {
            Map<String, ECWindowTagListDTO> map = windowV2ProductItemVO.K;
            if (map != null && (eCWindowTagListDTO = map.get("ecom_shop_product_recommend")) != null) {
                ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id._4_d_res_0x7f0acae2).view();
                viewGroup.setVisibility(0);
                Context context = getView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ECWindowTagListView eCWindowTagListView = new ECWindowTagListView(context, null, 6);
                eCWindowTagListView.setGravity(16);
                viewGroup.addView(eCWindowTagListView, -2, -2);
                ECWindowTagListView.LIZ(eCWindowTagListView, eCWindowTagListDTO, null, 62);
            } else {
                ECRitTag eCRitTagLIZ = windowV2ProductItemVO.LIZ(new List[]{windowV2ProductItemVO.LIZJ(), windowV2ProductItemVO.LIZIZ()}, false);
                if (eCRitTagLIZ != null) {
                    KFunction<Unit> eCWindowProductCardRecommendInfoElementPresenter$initRecommendInfo$1$renderer$1 = this.h.get(eCRitTagLIZ.getLabelName());
                    if (eCWindowProductCardRecommendInfoElementPresenter$initRecommendInfo$1$renderer$1 == null) {
                        eCWindowProductCardRecommendInfoElementPresenter$initRecommendInfo$1$renderer$1 = new ECWindowProductCardRecommendInfoElementPresenter$initRecommendInfo$1$renderer$1(this);
                    }
                    ((Function2) eCWindowProductCardRecommendInfoElementPresenter$initRecommendInfo$1$renderer$1).invoke(windowV2ProductItemVO, eCRitTagLIZ);
                }
            }
        }
        ViewGroup viewGroup2 = (ViewGroup) getQuery().find(R.id._4_d_res_0x7f0acae2).view();
        if (viewGroup2.getChildCount() == 0) {
            viewGroup2.setVisibility(8);
        }
    }

    public final void LLJLIL(WindowV2ProductItemVO windowV2ProductItemVO) {
        String str;
        String str2;
        String str3;
        TextView textView = (TextView) getQuery().find(R.id.y7r).view();
        ECRitTag eCRitTagLIZ = windowV2ProductItemVO.LIZ(new List[]{windowV2ProductItemVO.LIZJ(), windowV2ProductItemVO.LIZIZ()}, true);
        if (eCRitTagLIZ != null) {
            SpanUtil spanUtil = SpanUtil.INSTANCE;
            Map<String, ? extends List<ECRitTag>> map = windowV2ProductItemVO.s;
            List<? extends ECUrlModel> listListOf = CollectionsKt__CollectionsJVMKt.listOf(eCRitTagLIZ.getTextIcon());
            List<String> text = eCRitTagLIZ.getText();
            if (text != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(text, 0);
            } else {
                str = null;
            }
            Disposable disposableBuildPicturesTextSpanCompact = spanUtil.buildPicturesTextSpanCompact("ecom_shop_product_shop_sellpoint", map, listListOf, str, 3.0f, 14.0f, textView);
            if (disposableBuildPicturesTextSpanCompact != null) {
                this.g = disposableBuildPicturesTextSpanCompact;
            }
            Map<String, String> extraColors = eCRitTagLIZ.getExtraColors();
            if (extraColors != null && (str3 = extraColors.get("recommend_text_color")) != null) {
                ECColorUtils.INSTANCE.getClass();
                Integer numLIZIZ = ECColorUtils.LIZIZ(str3);
                if (numLIZIZ != null) {
                    textView.setTextColor(numLIZIZ.intValue());
                }
            }
            Map<String, String> extraParams = eCRitTagLIZ.getExtraParams();
            if (extraParams != null && (str2 = extraParams.get("recommend_text_font_size")) != null) {
                C0DU9.LJI(C337620D5h.LJIILJJIL(str2, 12), textView);
            }
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLILLLLZIIL(com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO r19, com.bytedance.android.ec.model.response.ECRitTag r20) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.product.presenter.element.recommend.ECWindowProductCardRecommendInfoElementPresenter.LLJLILLLLZIIL(com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO, com.bytedance.android.ec.model.response.ECRitTag):void");
    }
}
