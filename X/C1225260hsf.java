package X;

import Y.ACListenerS27S0300000_26;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelJingXuanAnchorExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0hsf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225260hsf extends C1225190hsY {
    public DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public DuxTextView f3087t;
    public final String u = "更多优质内容等你探索";

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        DetailPagePanelParams detailPagePanelParams;
        String str;
        int iRoundToInt;
        super.LJJJJJL(qModel);
        this.s = (DuxTextView) LJJJJLI(R.id.mu__res_0x7f0a5681);
        this.f3087t = (DuxTextView) LJJJJLI(R.id.mu7);
        View viewLJJJJLI = LJJJJLI(R.id.mu9);
        if (viewLJJJJLI != null) {
            if (((Number) DetailPagePanelJingXuanAnchorExp.LIZ.getValue()).intValue() == 1) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            float fontScale = iRoundToInt * LargeFontModeService.LIZ().getFontMode().getFontScale();
            UtilsKt.LJII(MathKt__MathJVMKt.roundToInt(fontScale), MathKt__MathJVMKt.roundToInt(fontScale), viewLJJJJLI);
        }
        View viewLJJJJLI2 = LJJJJLI(R.id.mu6);
        if (viewLJJJJLI2 != null) {
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * LargeFontModeService.LIZ().getFontMode().getFontScale();
            UtilsKt.LJII(MathKt__MathJVMKt.roundToInt(fRoundToInt), MathKt__MathJVMKt.roundToInt(fRoundToInt), viewLJJJJLI2);
        }
        DuxTextView duxTextView = this.s;
        if (duxTextView != null) {
            if (ThirdApkUtils.isAppInstall(C440190H7u.LIZ, "com.ss.android.yumme.video")) {
                str = "打开抖音精选App";
            } else {
                str = "下载抖音精选App";
            }
            duxTextView.setText(str);
        }
        DuxTextView duxTextView2 = this.f3087t;
        if (duxTextView2 != null) {
            duxTextView2.setText(this.u);
        }
        View view = getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS27S0300000_26(view, this, qModel, 2));
        if ((qModel instanceof DetailPagePanelParams) && (detailPagePanelParams = (DetailPagePanelParams) qModel) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            LJJJLL(eventMapBuilderNewBuilder, detailPagePanelParams);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_featured_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXAnchorPresenter", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXAnchorPresenter", "mobAnchorShow", "(Lcom/ss/android/ugc/aweme/feed/detail_page_panel/model/DetailPagePanelParams;)V", "0");
        }
    }

    public final EventMapBuilder LJJJLL(EventMapBuilder eventMapBuilder, DetailPagePanelParams detailPagePanelParams) {
        String string;
        String str;
        CharSequence text;
        eventMapBuilder.appendParam("author_id", detailPagePanelParams.getAweme().getAuthorUid());
        DuxTextView duxTextView = this.s;
        if (duxTextView == null || (text = duxTextView.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        eventMapBuilder.appendParam("sub_page_title", string);
        eventMapBuilder.appendParam("group_id", detailPagePanelParams.getAweme().getAid());
        eventMapBuilder.appendParam("enter_from", "recommend_page");
        if (ThirdApkUtils.isAppInstall(C440190H7u.LIZ, "com.ss.android.yumme.video")) {
            str = "yumme_operator_open";
        } else {
            str = "yumme_operator_down";
        }
        eventMapBuilder.appendParam("anchor_type", str);
        return eventMapBuilder;
    }
}
