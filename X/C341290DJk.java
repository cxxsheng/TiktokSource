package X;

import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.widget.ECCouponView;
import com.bytedance.android.ec.core.widget.RoundedLinearLayout;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.searchsimilar.view.SimilarProductFeedbackView;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import com.bytedance.android.shopping.widget.legacy.SquareImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341290DJk extends FrameLayout {
    public final FrameLayout a;
    public final SquareImageView b;
    public final TextView c;
    public final LinearLayout d;
    public final ECCouponView e;
    public final ECCouponView f;
    public final PriceView g;
    public final SimilarProductFeedbackView h;
    public final TextView i;
    public final RoundedLinearLayout j;
    public final PriceView k;
    public C0DE8 l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f1506m;
    public SimilarProductVM n;

    private final void setImage(ECUrlModel eCUrlModel) {
        String strLIZ;
        int width;
        if (eCUrlModel != null) {
            strLIZ = C0D9V.LIZ(eCUrlModel);
        } else {
            strLIZ = null;
        }
        if (C337620D5h.LIZJ(strLIZ)) {
            SquareImageView squareImageView = this.b;
            int height = -1;
            if (eCUrlModel != null) {
                width = eCUrlModel.getWidth();
                height = eCUrlModel.getHeight();
            } else {
                width = -1;
            }
            ECFrescoHelper.bindImage(squareImageView, eCUrlModel, width, height);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sea261.v.SimilarProductCardView", "com_bytedance_android_shopping_searchsimilar_view_SimilarProductCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setCoupons(List<PromotionDiscountLabel> list) {
        PromotionDiscountLabel promotionDiscountLabel;
        if (list != null) {
            promotionDiscountLabel = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        } else {
            promotionDiscountLabel = null;
        }
        if (promotionDiscountLabel != null) {
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            ECCouponView eCCouponView = this.e;
            if (eCCouponView != null) {
                eCCouponView.setVisibility(0);
            }
            ECCouponView eCCouponView2 = this.e;
            if (eCCouponView2 != null) {
                eCCouponView2.setCouponText(promotionDiscountLabel.getTag(), promotionDiscountLabel.getTagHeader(), true, false, 0);
            }
            ECCouponView eCCouponView3 = this.e;
            if (eCCouponView3 != null) {
                eCCouponView3.setTextSize(1, 10.0f);
            }
            PromotionDiscountLabel promotionDiscountLabel2 = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.getOrNull(list, 1);
            if (promotionDiscountLabel2 != null) {
                ECCouponView eCCouponView4 = this.f;
                if (eCCouponView4 != null) {
                    eCCouponView4.setVisibility(0);
                }
                ECCouponView eCCouponView5 = this.f;
                if (eCCouponView5 != null) {
                    eCCouponView5.setCouponText(promotionDiscountLabel2.getTag(), promotionDiscountLabel2.getTagHeader(), true, false, 0);
                }
                ECCouponView eCCouponView6 = this.f;
                if (eCCouponView6 != null) {
                    eCCouponView6.setTextSize(1, 10.0f);
                    return;
                }
                return;
            }
            ECCouponView eCCouponView7 = this.f;
            if (eCCouponView7 == null) {
                return;
            }
            eCCouponView7.setVisibility(8);
            return;
        }
        ECCouponView eCCouponView8 = this.e;
        if (eCCouponView8 != null) {
            eCCouponView8.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.d;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C341290DJk(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0d8a, this, true);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g70);
        this.a = frameLayout;
        this.b = (SquareImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g7x);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g73);
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g7s);
        this.e = (ECCouponView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g7w);
        this.f = (ECCouponView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g72);
        this.g = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g7y);
        this.h = (SimilarProductFeedbackView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g7v);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g71);
        this.j = (RoundedLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g7u);
        this.k = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g7t);
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS20S0200000_7(context, this, 35));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(frameLayout, new View.OnLongClickListener() { // from class: X.08Q2
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C08Q2.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C08Q2 c08q2, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c08q2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sea261.v.SimilarProductCardView$2", "com_bytedance_android_shopping_searchsimilar_view_SimilarProductCardView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C341290DJk c341290DJk = c08q2.a;
                    SimilarProductFeedbackView similarProductFeedbackView = c341290DJk.h;
                    if (similarProductFeedbackView != null) {
                        similarProductFeedbackView.LIZIZ(c341290DJk, true);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x022d A[PHI: r4
      0x022d: PHI (r4v3 com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO) = 
      (r4v2 com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO)
      (r4v8 com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO)
      (r4v8 com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO)
      (r4v8 com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO)
      (r4v8 com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO)
     binds: [B:123:0x0229, B:43:0x00a6, B:45:0x00ac, B:47:0x00b2, B:48:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x024c A[PHI: r5
      0x024c: PHI (r5v1 java.lang.String) = 
      (r5v0 java.lang.String)
      (r5v7 java.lang.String)
      (r5v7 java.lang.String)
      (r5v7 java.lang.String)
      (r5v7 java.lang.String)
      (r5v7 java.lang.String)
     binds: [B:132:0x0248, B:23:0x005a, B:25:0x0060, B:27:0x0066, B:29:0x006c, B:31:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0252 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C0DE8 r22, com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM r23, java.lang.Integer r24, androidx.recyclerview.widget.RecyclerView r25, X.C0DKJ r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27) {
        /*
            Method dump skipped, instructions count: 595
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C341290DJk.LIZ(X.0DE8, com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM, java.lang.Integer, androidx.recyclerview.widget.RecyclerView, X.0DKJ, kotlin.jvm.functions.Function0):void");
    }
}
