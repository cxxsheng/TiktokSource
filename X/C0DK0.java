package X;

import Y.ACListenerS8S0300000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DK0, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DK0 extends C0DK1 {
    public static final /* synthetic */ int g = 0;
    public final TextView a;
    public final ECDraweeView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public boolean f;

    public final void LIZIZ() {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f1127cf));
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setBackgroundResource(R.drawable.__res_0x7f085a84);
        }
        TextView textView3 = this.e;
        if (textView3 != null) {
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE496A"));
        }
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.CouponNodeViewStyle4", "com_bytedance_android_shopping_feed_resourcecard_view_CouponNodeViewStyle4_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DK0(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d12, this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_p_res_0x7f0a26a6);
        this.b = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_j_res_0x7f0a26a0);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_l_res_0x7f0a26a2);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_s_res_0x7f0a26a9);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_k_res_0x7f0a26a1);
    }

    @Override // X.C0DK1
    public final void LIZ(C0DE8 anchorInflowFeedItem) {
        C0DK3 c0dk3LIZLLL;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        C0DHV c0dhvLJIIIIZZ = anchorInflowFeedItem.LJIIIIZZ();
        if (c0dhvLJIIIIZZ != null && (c0dk3LIZLLL = c0dhvLJIIIIZZ.LIZLLL()) != null) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setText(C345790DaI.LIZ(c0dk3LIZLLL.LJIIIIZZ()));
            }
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setText(c0dk3LIZLLL.LJFF());
            }
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView3.setText(c0dk3LIZLLL.LJIIIZ());
            }
            ECFrescoHelper.bindImage(this.b, c0dk3LIZLLL.LIZJ());
            TextView textView4 = this.e;
            if (textView4 != null) {
                C337470D4s.LJI(textView4, true, C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12));
            }
            TextView textView5 = this.e;
            if (textView5 != null) {
                C0DKA c0dkaLJII = c0dk3LIZLLL.LJII();
                if (c0dkaLJII != null) {
                    strLIZLLL = c0dkaLJII.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                textView5.setText(strLIZLLL);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS8S0300000_7(anchorInflowFeedItem, this, c0dk3LIZLLL, 10));
        }
    }
}
