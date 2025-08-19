package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.anchorv3.CategoryInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.TrendCardStruct;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.TrendCardWrapper;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.banner.DoubleFeedViewPagerWrapper;
import com.ss.android.ugc.aweme.commerce.sdk.widget.RoundedFrameLayout;
import com.ss.android.ugc.aweme.commerce.sdk.widget.SquareFrameLayout;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EE6, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EE6 extends FrameLayout {
    public final SquareFrameLayout a;
    public final ECDraweeView b;
    public final TextView c;
    public final TextView d;
    public final RoundedFrameLayout e;
    public final DoubleFeedViewPagerWrapper f;
    public final TextView g;
    public final ECDraweeView h;
    public TrendCardWrapper i;
    public Integer j;
    public DoubleFeedViewModel k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public CommonCard f4771m;

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedTrendCardView", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedTrendCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EE6(final Context context) throws Exception {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C04DP c04dp = new C04DP() { // from class: X.1EE5
            /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0102  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0104  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0113  */
            @Override // X.C04DP
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r12) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 317
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1EE5.LIZ(android.view.View):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        };
        if (C1027220cjF.LIZIZ().getViewByAsyncInflater(context, R.layout.__res_0x7f0d0d21, this, true) == null) {
            C618600O7z.LIZ(context, R.layout.__res_0x7f0d0d21, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._06o_res_0x7f0ab09c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._06r_res_0x7f0ab09f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.a = (SquareFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._06s_res_0x7f0ab0a0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.b = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._06t_res_0x7f0ab0a1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._06q_res_0x7f0ab09e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._06n_res_0x7f0ab09b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._06p_res_0x7f0ab09d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        DoubleFeedViewPagerWrapper doubleFeedViewPagerWrapper = new DoubleFeedViewPagerWrapper(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(doubleFeedViewPagerWrapper, new FrameLayout.LayoutParams(-1, -1));
        doubleFeedViewPagerWrapper.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06088f));
        doubleFeedViewPagerWrapper.f.add(new InterfaceC20655715lQ() { // from class: X.1EE8
            @Override // X.InterfaceC20655715lQ
            public final void onPageSelected(int i) {
                String requestId;
                String string;
                String title;
                String firstName;
                TrendCardWrapper trendCardInfo;
                CategoryInfo categoryInfo;
                TrendCardWrapper trendCardInfo2;
                List<TrendCardStruct> trendList;
                TrendCardStruct trendCardStruct;
                TrendCardWrapper trendCardInfo3;
                List<TrendCardStruct> trendList2;
                TrendCardStruct trendCardStruct2;
                Long trendId;
                Context context2 = context;
                C1EE6 c1ee6 = this;
                DoubleFeedViewModel doubleFeedViewModel = c1ee6.k;
                CommonCard commonCard = c1ee6.f4771m;
                C1EEA c1eea = new C1EEA();
                VideoDoubleFeedParam videoDoubleFeedParam = null;
                if (commonCard != null) {
                    requestId = commonCard.getRequestId();
                } else {
                    requestId = null;
                }
                c1eea.LJ = requestId;
                c1eea.LJIIIIZZ = "trend_card";
                if (commonCard != null && (trendCardInfo3 = commonCard.getTrendCardInfo()) != null && (trendList2 = trendCardInfo3.getTrendList()) != null && (trendCardStruct2 = (TrendCardStruct) CollectionsKt___CollectionsKt.getOrNull(trendList2, i)) != null && (trendId = trendCardStruct2.getTrendId()) != null) {
                    string = trendId.toString();
                } else {
                    string = null;
                }
                c1eea.LJFF = string;
                if (commonCard != null && (trendCardInfo2 = commonCard.getTrendCardInfo()) != null && (trendList = trendCardInfo2.getTrendList()) != null && (trendCardStruct = (TrendCardStruct) CollectionsKt___CollectionsKt.getOrNull(trendList, i)) != null) {
                    title = trendCardStruct.getTitle();
                } else {
                    title = null;
                }
                c1eea.LJI = title;
                if (commonCard != null && (trendCardInfo = commonCard.getTrendCardInfo()) != null && (categoryInfo = trendCardInfo.getCategoryInfo()) != null) {
                    firstName = categoryInfo.getFirstName();
                } else {
                    firstName = null;
                }
                c1eea.LJII = firstName;
                if (doubleFeedViewModel != null) {
                    videoDoubleFeedParam = doubleFeedViewModel.d;
                }
                c1eea.LJIIIZ = C1EEM.LIZ(videoDoubleFeedParam);
                C1065330dii.LIZ(c1eea, context2);
            }
        });
        doubleFeedViewPagerWrapper.setOnItemClickListener(c04dp);
        this.f = doubleFeedViewPagerWrapper;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._06m_res_0x7f0ab09a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.e = (RoundedFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c04dp);
    }
}
