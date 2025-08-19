package X;

import Y.ACListenerS8S0300000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.resourcecard.view.countdownview.CouponCountDownView67;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DK7, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DK7 extends C0DK1 {
    public static final /* synthetic */ int i = 0;
    public final TextView a;
    public final ECDraweeView b;
    public final TextView c;
    public final TextView d;
    public final CouponCountDownView67 e;
    public final ImageView f;
    public final View g;
    public final ConstraintLayout h;

    @Override // X.C0DK1, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.CouponNodeViewStyle67", "com_bytedance_android_shopping_feed_resourcecard_view_CouponNodeViewStyle67_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DK7(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d14, this, true);
        this.h = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_5_res_0x7f0a263e);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_1_res_0x7f0a268a);
        this.b = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a267b);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dqi);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_9_res_0x7f0a2692);
        this.e = (CouponCountDownView67) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_6_res_0x7f0a268f);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_5_res_0x7f0a268e);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_7_res_0x7f0a2690);
    }

    @Override // X.C0DK1
    public final void LIZ(C0DE8 anchorInflowFeedItem) {
        C0DK3 c0dk3LIZLLL;
        ConstraintLayout constraintLayout;
        Long lLIZ;
        String strLIZLLL;
        String strValueOf;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        C0DHV c0dhvLJIIIIZZ = anchorInflowFeedItem.LJIIIIZZ();
        if (c0dhvLJIIIIZZ != null && (c0dk3LIZLLL = c0dhvLJIIIIZZ.LIZLLL()) != null) {
            int iLIZIZ = c0dk3LIZLLL.LIZIZ();
            if ((iLIZIZ == 6 || iLIZIZ == 7) && (constraintLayout = this.h) != null) {
                C0DU9.LJ(constraintLayout, false, C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(3), C357840Dtj.LIZIZ(12), 0);
            }
            TextView textView = this.a;
            if (textView != null) {
                textView.setText(C345790DaI.LIZ(c0dk3LIZLLL.LJIIIIZZ()));
            }
            ECDraweeView eCDraweeView = this.b;
            if (eCDraweeView != null) {
                ImageHelper.LIZIZ(eCDraweeView, c0dk3LIZLLL.LIZJ(), null, null, null, null, null);
            }
            TextView textView2 = this.c;
            String str = "";
            if (textView2 != null) {
                String strLJFF = c0dk3LIZLLL.LJFF();
                String strLJIIIZ = c0dk3LIZLLL.LJIIIZ();
                if (C337620D5h.LIZJ(strLJFF) && C337620D5h.LIZJ(strLJIIIZ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLJFF);
                    sb.append((char) 183);
                    sb.append(strLJIIIZ);
                    strValueOf = StringBuilderCache.release(sb);
                } else if (C337620D5h.LIZJ(strLJFF) && (strLJIIIZ == null || strLJIIIZ.length() == 0)) {
                    strValueOf = String.valueOf(strLJFF);
                } else if ((strLJFF != null && strLJFF.length() != 0) || !C337620D5h.LIZJ(strLJIIIZ)) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(strLJIIIZ);
                }
                textView2.setText(strValueOf);
            }
            TextView textView3 = this.d;
            if (textView3 != null) {
                C0DKA c0dkaLJII = c0dk3LIZLLL.LJII();
                if (c0dkaLJII != null && (strLIZLLL = c0dkaLJII.LIZLLL()) != null) {
                    str = strLIZLLL;
                }
                textView3.setText(str);
            }
            ImageView imageView = this.f;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            C341470DKc c341470DKcLJIIJ = c0dk3LIZLLL.LJIIJ();
            if (c341470DKcLJIIJ != null && (lLIZ = c341470DKcLJIIJ.LIZ()) != null) {
                CouponCountDownView67 couponCountDownView67 = this.e;
                if (couponCountDownView67 != null) {
                    couponCountDownView67.setVisibility(0);
                }
                TextView textView4 = this.d;
                if (textView4 != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView4.setText(PluginResourcesKt.string(context, R.string.__res_0x7f112974));
                }
                ImageView imageView2 = this.f;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                TextView textView5 = this.d;
                if (textView5 != null) {
                    C0DU9.LJ(textView5, false, 0, 0, C357840Dtj.LIZIZ(6), 0);
                }
                CouponCountDownView67 couponCountDownView672 = this.e;
                if (couponCountDownView672 != null) {
                    long jLongValue = lLIZ.longValue();
                    C0DLD c0dld = new C0DLD() { // from class: X.0DK8
                        @Override // X.C0DLD
                        public final void LIZ() {
                            CouponCountDownView67 couponCountDownView673 = this.LIZ.e;
                            if (couponCountDownView673 != null) {
                                couponCountDownView673.setVisibility(8);
                            }
                            ImageView imageView3 = this.LIZ.f;
                            if (imageView3 != null) {
                                imageView3.setVisibility(8);
                            }
                            C0DK7 c0dk7 = this.LIZ;
                            TextView textView6 = c0dk7.d;
                            if (textView6 != null) {
                                Context context2 = c0dk7.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                textView6.setText(PluginResourcesKt.string(context2, R.string.__res_0x7f11278b));
                            }
                            TextView textView7 = this.LIZ.d;
                            if (textView7 != null) {
                                C0DU9.LJ(textView7, false, 0, 0, C357840Dtj.LIZIZ(12), 0);
                            }
                        }
                    };
                    couponCountDownView672.e = Long.valueOf(jLongValue);
                    couponCountDownView672.f = c0dld;
                    couponCountDownView672.LIZIZ();
                }
            } else {
                CouponCountDownView67 couponCountDownView673 = this.e;
                if (couponCountDownView673 != null) {
                    couponCountDownView673.setVisibility(8);
                }
                TextView textView6 = this.d;
                if (textView6 != null) {
                    C0DU9.LJ(textView6, false, 0, 0, C357840Dtj.LIZIZ(4), 0);
                }
            }
            View view = this.g;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS8S0300000_7(anchorInflowFeedItem, this, c0dk3LIZLLL, 11));
            }
        }
    }
}
