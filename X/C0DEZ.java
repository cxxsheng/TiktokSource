package X;

import Y.ACListenerS8S0300000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.ProductTopicInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.TopicItemInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0DEZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DEZ extends AbstractC339970DEi {
    public final View n;
    public boolean o;

    @Override // X.AbstractC339970DEi
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d34ec;
    }

    @Override // X.AbstractC339970DEi
    public final void LIZJ() {
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = getContext();
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJIIJ(context, "click_inflow_similar_tab", "product_image", true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DEZ(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kae);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC339970DEi, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.GuessULikeProductCardHeaderView", "com_bytedance_android_shopping_feed_widget_GuessULikeProductCardHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC339970DEi
    public final void LIZ(C339910DEc data, Function3<? super View, ? super String, ? super String, Unit> detailOnClickListener) {
        List<TopicItemInfo> topicItemList;
        boolean z;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO;
        PageStyle pageStyle;
        ProductFeedViewModel viewModel;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO2;
        PageStyle pageStyle2;
        String str;
        final PromotionProductStruct promotionInfo;
        PageStyle pageStyle3;
        Integer sameProductSwitch;
        String productId;
        PromotionProductBaseStruct baseInfo;
        String productId2;
        PromotionProductBaseStruct baseInfo2;
        Promotion promotionLJFF;
        TopicItemInfo topicItemInfo;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        PromotionProductExtraStruct extraInfo;
        ProductTopicInfo topicInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(detailOnClickListener, "detailOnClickListener");
        super.LIZ(data, detailOnClickListener);
        C0DE8 c0de8 = data.LIZIZ;
        if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (extraInfo = promotionInfo2.getExtraInfo()) != null && (topicInfo = extraInfo.getTopicInfo()) != null) {
            topicItemList = topicInfo.getTopicItemList();
        } else {
            topicItemList = null;
        }
        if (topicItemList != null && (!topicItemList.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (topicItemInfo = (TopicItemInfo) CollectionsKt___CollectionsKt.firstOrNull((List) topicItemList)) == null) {
            getTagInfoView().setVisibility(8);
        } else {
            getTagInfoView().setVisibility(0);
            getTvTagText().setText(topicItemInfo.getName());
            ECFrescoHelper.bindImage(getDvTagIconView(), topicItemInfo.getIcon());
            ArrayList arrayList = new ArrayList();
            topicItemInfo.setSelected(ProfileManager.VERSION);
            arrayList.add(topicItemInfo);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getTagInfoView(), new ACListenerS8S0300000_7(topicItemInfo, this, arrayList, 19));
            if (!this.o) {
                getTagInfoView().setAlpha(0.0f);
            }
        }
        final ProductFeedViewModel viewModel2 = getViewModel();
        if (viewModel2 != null) {
            final C0DE8 c0de82 = data.LIZIZ;
            if (c0de82 != null && (promotionLJFF = c0de82.LJFF()) != null) {
                promotionInfo = promotionLJFF.getPromotionInfo();
            } else {
                promotionInfo = null;
            }
            InnerFlowPageStyleDTO innerFlowPageStyleDTO3 = viewModel2.z;
            if (innerFlowPageStyleDTO3 != null && (pageStyle3 = innerFlowPageStyleDTO3.getPageStyle()) != null && (sameProductSwitch = pageStyle3.getSameProductSwitch()) != null && (sameProductSwitch.intValue() == 2 || sameProductSwitch.intValue() == 3)) {
                this.n.setVisibility(0);
                HashSet<String> hashSet = viewModel2.L;
                if (promotionInfo != null && (baseInfo2 = promotionInfo.getBaseInfo()) != null) {
                    productId = baseInfo2.getProductId();
                } else {
                    productId = null;
                }
                if (!CollectionsKt___CollectionsKt.contains(hashSet, productId)) {
                    if (promotionInfo != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (productId2 = baseInfo.getProductId()) != null) {
                        viewModel2.L.add(productId2);
                    }
                    FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                    Context context = getContext();
                    feedProductEventTracker.getClass();
                    FeedProductEventTracker.LJJIIJ(context, "show_inflow_similar_tab", null, true);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DEU
                    @Override // X.AbstractViewOnClickListenerC324150CgU
                    public final void LIZ(View v) throws JSONException {
                        PromotionProductStruct promotionProductStruct;
                        Intrinsics.checkNotNullParameter(v, "v");
                        FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
                        Context context2 = this.g.getContext();
                        feedProductEventTracker2.getClass();
                        String strLIZ = null;
                        FeedProductEventTracker.LJJIIJ(context2, "click_inflow_similar_tab", null, true);
                        Fragment fragment = viewModel2.g;
                        if (fragment != null && !fragment.isDetached() && (promotionProductStruct = promotionInfo) != null) {
                            View view = this.g.n;
                            ProductFeedViewModel productFeedViewModel = viewModel2;
                            C0DE8 c0de83 = c0de82;
                            String str2 = c0de83.LJIJJ;
                            C0DBP c0dbpLIZLLL = c0de83.LIZLLL();
                            if (c0dbpLIZLLL != null) {
                                strLIZ = c0dbpLIZLLL.LIZ();
                            }
                            ProductFeedActionHelper.LIZIZ(fragment, promotionProductStruct, view, productFeedViewModel, true, str2, strLIZ);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null, null, 3);
                    }
                });
            } else {
                this.n.setVisibility(8);
            }
        }
        ProductFeedViewModel viewModel3 = getViewModel();
        if (viewModel3 != null && (innerFlowPageStyleDTO = viewModel3.z) != null && (pageStyle = innerFlowPageStyleDTO.getPageStyle()) != null && pageStyle.isGuessULikeShowSearchPdt() && (viewModel = getViewModel()) != null && (innerFlowPageStyleDTO2 = viewModel.z) != null && (pageStyle2 = innerFlowPageStyleDTO2.getPageStyle()) != null && pageStyle2.getSearchPdtStyle() == 2) {
            ProductFeedViewModel viewModel4 = getViewModel();
            if (viewModel4 != null) {
                C339360DBz c339360DBz = new C339360DBz();
                c339360DBz.a = "same_product";
                c339360DBz.b = "GuessULikeProductCardHeaderView";
                C0DE8 c0de83 = data.LIZIZ;
                if (c0de83 != null) {
                    str = c0de83.LJIJJ;
                } else {
                    str = null;
                }
                c339360DBz.c = str;
                c339360DBz.post(null, null);
                super.LIZIZ(viewModel4, data.LIZIZ);
                FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
                Context context2 = getContext();
                feedProductEventTracker2.getClass();
                FeedProductEventTracker.LJJIIJ(context2, "show_inflow_similar_tab", "product_image", true);
                getNewSameProductEntranceView().setVisibility(0);
                return;
            }
            getNewSameProductEntranceView().setVisibility(8);
            return;
        }
        getNewSameProductEntranceView().setVisibility(8);
    }
}
