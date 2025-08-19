package X;

import X.C0DA5;
import X.C0DDF;
import X.C0DDG;
import X.C0DE8;
import X.C339620DCz;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.event.goodprice.enums.LocationType;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDF, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDF extends FrameLayout {
    public C339620DCz a;
    public ECUrlModel b;
    public final LinearLayout c;
    public final ECDraweeView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DDF(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d87, this, true);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xf5);
        this.d = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xf6);
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.fin5.inf140", "com_bytedance_android_shopping_feed_fullproductinflow_view_findsimilarview_InflowFullSearchSimilarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(final C339620DCz c339620DCz, ECUrlModel eCUrlModel, final View view, final C339640DDb c339640DDb) {
        final String strLIZ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        if (c339620DCz != null) {
            final C0DE8 c0de8LIZIZ = c339620DCz.LIZIZ();
            this.a = c339620DCz;
            this.b = eCUrlModel;
            C0DD1 c0dd1LJIIJJI = c339620DCz.LJIIJJI();
            if (c0dd1LJIIJJI != null) {
                strLIZ = c0dd1LJIIJJI.LIZ();
            } else {
                strLIZ = null;
            }
            C0DD0 c0dd0LIZJ = c339620DCz.LIZJ();
            if (c0dd0LIZJ == null || (strLIZIZ = c0dd0LIZJ.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            ECDraweeView eCDraweeView = this.d;
            if (eCDraweeView != null) {
                ImageHelper.LIZIZ(eCDraweeView, eCUrlModel, new C1886380z4z("ec_goods_feed", "ec_goods_feed_default"), null, null, null, null);
            }
            LinearLayout linearLayout = this.c;
            if (linearLayout != null) {
                final String str = strLIZIZ;
                C321390Cc2.LIZIZ(linearLayout, null, null, new Function1<View, Unit>() { // from class: com.bytedance.android.shopping.feed.fullproductinflow.view.findsimilarview.InflowFullSearchSimilarView$bind$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view2) {
                        C0DE8 c0de8LIZIZ2;
                        C0DE8 c0de8LIZIZ3;
                        String str2;
                        View it = view2;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ECRouterService eCRouterService = ECRouterService.INSTANCE;
                        Context context = this.this$0.getContext();
                        C0DDF c0ddf = this.this$0;
                        String str3 = strLIZ;
                        View view3 = view;
                        c0ddf.getClass();
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        InflowFullProductTracker inflowFullProductTracker = InflowFullProductTracker.LIZ;
                        C339620DCz c339620DCz2 = c0ddf.a;
                        String firstUrl = null;
                        if (c339620DCz2 != null) {
                            c0de8LIZIZ2 = c339620DCz2.LIZIZ();
                        } else {
                            c0de8LIZIZ2 = null;
                        }
                        inflowFullProductTracker.getClass();
                        String strLIZJ = InflowFullProductTracker.LIZJ(c0de8LIZIZ2, "c12364.d714373");
                        PageFinder pageFinderVia = PageFinder.via(view3);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        BcmParams bcmParams = new BcmParams();
                        C339620DCz c339620DCz3 = c0ddf.a;
                        if (c339620DCz3 != null) {
                            c0de8LIZIZ3 = c339620DCz3.LIZIZ();
                        } else {
                            c0de8LIZIZ3 = null;
                        }
                        C339620DCz c339620DCz4 = c0ddf.a;
                        if (c339620DCz4 != null) {
                            str2 = c339620DCz4.LIZIZ().LJIJJ;
                        } else {
                            str2 = null;
                        }
                        bcmParams.put("video_guide_search", ECHybridGsonUtilKt.toJSONString(InflowFullProductTracker.LJFF(c0de8LIZIZ3, str2)));
                        String strLIZ2 = C0DA5.LIZ(str3, btmSDK.createJumpSourceBtmToken(strLIZJ, pageFinderVia, bcmParams));
                        try {
                            ECUrlModel eCUrlModel2 = c0ddf.b;
                            if (eCUrlModel2 != null) {
                                firstUrl = eCUrlModel2.getFirstUrl();
                            }
                            if (strLIZ2 != null && strLIZ2.length() != 0 && firstUrl != null && firstUrl.length() != 0) {
                                Uri.Builder builderBuildUpon = Uri.parse(strLIZ2).buildUpon();
                                builderBuildUpon.appendQueryParameter("search_image_url", firstUrl);
                                strLIZ2 = builderBuildUpon.toString();
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.v.fin5.inf140", "fil1sc", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        eCRouterService.openSchema(context, strLIZ2);
                        InflowFullProductTracker inflowFullProductTracker2 = InflowFullProductTracker.LIZ;
                        Context context2 = this.this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        InflowFullProductTracker.LJIIJ(inflowFullProductTracker2, context2, c339620DCz, "inflow_low_price_entrance_click", ECHybridGsonUtilKt.toJSONString(CollectionsKt__CollectionsKt.emptyList()), LocationType.INFLOW_MAIN_CARD_IMAGE_WIDTH_FEEDBACK.getType(), "c12364.d714373", str, c0de8LIZIZ.LJIJJ);
                        C0DDG c0ddg = c339640DDb;
                        if (c0ddg != null) {
                            c0ddg.onClick();
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            InflowFullProductTracker inflowFullProductTracker = InflowFullProductTracker.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            InflowFullProductTracker.LJIIJ(inflowFullProductTracker, context, c339620DCz, "inflow_low_price_entrance_show", ECHybridGsonUtilKt.toJSONString(CollectionsKt__CollectionsKt.emptyList()), LocationType.INFLOW_MAIN_CARD_IMAGE_WIDTH_FEEDBACK.getType(), "c12364.d714373", strLIZIZ, c0de8LIZIZ.LJIJJ);
        }
    }
}
