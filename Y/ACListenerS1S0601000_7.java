package Y;

import X.C0DBP;
import X.C0DE8;
import X.C0DKH;
import X.C0DKI;
import X.C0DOL;
import X.C0DOO;
import X.C0XNL;
import X.C1065330dii;
import X.C1EEM;
import X.C324970Cho;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.searchsimilar.model.DislikeType;
import com.bytedance.android.shopping.searchsimilar.view.SimilarProductFeedbackView;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.DislikeTypeStruct;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductFeedbackView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class ACListenerS1S0601000_7 implements View.OnClickListener {
    public final int $t;
    public int i6;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS1S0601000_7 aCListenerS1S0601000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S0601000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0601000_7.class.getName());
            LIZ$0(aCListenerS1S0601000_7, view);
        }
    }

    public static final void onClick$1(ACListenerS1S0601000_7 aCListenerS1S0601000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S0601000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0601000_7.class.getName());
            LIZ$1(aCListenerS1S0601000_7, view);
        }
    }

    public static void LIZ$0(ACListenerS1S0601000_7 aCListenerS1S0601000_7, View view) {
        String id;
        String str;
        Integer numValueOf;
        String productId;
        String strLIZ;
        String str2;
        String similarProductType;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductExtraStruct extraInfo;
        C0DBP c0dbpLIZLLL;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo;
        Integer type;
        Promotion promotionLJFF3;
        SimilarProductFeedbackView similarProductFeedbackView = (SimilarProductFeedbackView) aCListenerS1S0601000_7.l0;
        View view2 = (View) aCListenerS1S0601000_7.l1;
        Intrinsics.checkNotNull(view2);
        int iIntValue = 0;
        similarProductFeedbackView.LIZIZ(view2, false);
        UIUtils.displayToast(((View) aCListenerS1S0601000_7.l1).getContext(), ((DislikeType) aCListenerS1S0601000_7.l2).getToastContent());
        Function0 function0 = (Function0) aCListenerS1S0601000_7.l3;
        if (function0 != null) {
            function0.invoke();
        }
        C324970Cho c324970Cho = C324970Cho.LIZ;
        C0DE8 c0de8 = (C0DE8) aCListenerS1S0601000_7.l4;
        if (c0de8 == null || (promotionLJFF3 = c0de8.LJFF()) == null || (id = promotionLJFF3.getId()) == null) {
            id = "";
        }
        DislikeType dislikeType = (DislikeType) CollectionsKt___CollectionsKt.getOrNull(((SimilarProductVM) aCListenerS1S0601000_7.l5).c, aCListenerS1S0601000_7.i6);
        if (dislikeType != null && (type = dislikeType.getType()) != null) {
            iIntValue = type.intValue();
        }
        c324970Cho.getClass();
        C324970Cho.LIZJ(iIntValue, id);
        Context context = ((View) aCListenerS1S0601000_7.l1).getContext();
        SimilarProductVM similarProductVM = (SimilarProductVM) aCListenerS1S0601000_7.l5;
        C0DE8 c0de82 = (C0DE8) aCListenerS1S0601000_7.l4;
        String name = ((DislikeType) aCListenerS1S0601000_7.l2).getName();
        C0DKH c0dkh = new C0DKH();
        c0dkh.d = name;
        String simpleName = null;
        if (similarProductVM != null) {
            str = similarProductVM.h;
        } else {
            str = null;
        }
        c0dkh.a = str;
        if (similarProductVM != null) {
            numValueOf = Integer.valueOf(similarProductVM.n);
        } else {
            numValueOf = null;
        }
        c0dkh.b = String.valueOf(numValueOf);
        if (c0de82 != null && (promotionLJFF2 = c0de82.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo = promotionInfo2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c0dkh.c = productId;
        if (c0de82 != null && (c0dbpLIZLLL = c0de82.LIZLLL()) != null) {
            strLIZ = c0dbpLIZLLL.LIZ();
        } else {
            strLIZ = null;
        }
        c0dkh.e = strLIZ;
        if (similarProductVM != null) {
            str2 = similarProductVM.l;
        } else {
            str2 = null;
        }
        c0dkh.f = str2;
        if (c0de82 != null && (promotionLJFF = c0de82.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (extraInfo = promotionInfo.getExtraInfo()) != null) {
            similarProductType = extraInfo.getSimilarProductType();
        } else {
            similarProductType = null;
        }
        c0dkh.g = similarProductType;
        C0DKI.LIZ(c0dkh, context);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0601000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sea261.v.SimilarProductFeedbackView$bindFeedbackView$1$feedbackItem$1$1", "com_bytedance_android_shopping_searchsimilar_view_SimilarProductFeedbackView$bindFeedbackView$1$feedbackItem$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS1S0601000_7 aCListenerS1S0601000_7, View view) {
        String id;
        String productId;
        String recommendInfo;
        String requestId;
        VideoDoubleFeedParam videoDoubleFeedParam;
        Promotion productCardInfo;
        Promotion productCardInfo2;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        Integer type;
        int iIntValue = 0;
        ((DoubleFeedProductFeedbackView) aCListenerS1S0601000_7.l0).LIZIZ((View) aCListenerS1S0601000_7.l1, false);
        UIUtils.displayToast(((View) aCListenerS1S0601000_7.l1).getContext(), ((DislikeTypeStruct) aCListenerS1S0601000_7.l2).getToastContent());
        Function0 function0 = (Function0) aCListenerS1S0601000_7.l3;
        if (function0 != null) {
            function0.invoke();
        }
        Promotion promotion = ((DoubleFeedProductFeedbackView) aCListenerS1S0601000_7.l0).e;
        if (promotion == null || (id = promotion.getId()) == null) {
            id = "";
        }
        DislikeTypeStruct dislikeTypeStruct = (DislikeTypeStruct) CollectionsKt___CollectionsKt.getOrNull(((DoubleFeedViewModel) aCListenerS1S0601000_7.l4).i, aCListenerS1S0601000_7.i6);
        if (dislikeTypeStruct != null && (type = dislikeTypeStruct.getType()) != null) {
            iIntValue = type.intValue();
        }
        C0DOL.LIZ.add(iIntValue + "_2_" + id);
        Context context = ((View) aCListenerS1S0601000_7.l1).getContext();
        DoubleFeedViewModel doubleFeedViewModel = (DoubleFeedViewModel) aCListenerS1S0601000_7.l4;
        CommonCard commonCard = (CommonCard) aCListenerS1S0601000_7.l5;
        String name = ((DislikeTypeStruct) aCListenerS1S0601000_7.l2).getName();
        C0DOO c0doo = new C0DOO();
        c0doo.LJFF = name;
        String simpleName = null;
        if (commonCard != null && (productCardInfo2 = commonCard.getProductCardInfo()) != null && (promotionInfo = productCardInfo2.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c0doo.LJ = productId;
        if (commonCard != null && (productCardInfo = commonCard.getProductCardInfo()) != null) {
            recommendInfo = productCardInfo.getRecommendInfo();
        } else {
            recommendInfo = null;
        }
        c0doo.LJI = recommendInfo;
        if (commonCard != null) {
            requestId = commonCard.getRequestId();
        } else {
            requestId = null;
        }
        c0doo.LJII = requestId;
        if (doubleFeedViewModel != null) {
            videoDoubleFeedParam = doubleFeedViewModel.d;
        } else {
            videoDoubleFeedParam = null;
        }
        c0doo.LJIIIIZZ = C1EEM.LIZ(videoDoubleFeedParam);
        C1065330dii.LIZ(c0doo, context);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0601000_7.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedProductFeedbackView$bindFeedbackView$1$1$1", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedProductFeedbackView$bindFeedbackView$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS1S0601000_7(Object obj, SimilarProductFeedbackView similarProductFeedbackView, View view, DislikeType dislikeType, Function0<Unit> function0, C0DE8 c0de8, SimilarProductVM similarProductVM, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = similarProductFeedbackView;
        this.l2 = view;
        this.l3 = dislikeType;
        this.l4 = function0;
        this.l5 = c0de8;
        this.i6 = similarProductVM;
    }
}
