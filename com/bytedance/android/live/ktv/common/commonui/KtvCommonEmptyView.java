package com.bytedance.android.live.ktv.common.commonui;

import X.C0XNL;
import X.C1615680s2N;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvCommonEmptyView extends FrameLayout {
    public final View a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;
    public final LinearLayout e;
    public final View f;

    public void setGoSelectMusicAction(Function0<Unit> function0) {
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(function0, 4584));
        }
    }

    public final void LIZJ(int i) {
        LinearLayout linearLayout;
        if (i != 0) {
            if (i != 4) {
                if (i == 8 && (linearLayout = this.e) != null) {
                    linearLayout.setVisibility(i);
                    return;
                }
                return;
            }
            LinearLayout linearLayout2 = this.e;
            if (linearLayout2 == null) {
                return;
            }
            linearLayout2.setVisibility(i);
            return;
        }
        LinearLayout linearLayout3 = this.e;
        if (linearLayout3 == null) {
            return;
        }
        linearLayout3.setVisibility(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.com175.KtvCommonEmptyView", "com_bytedance_android_live_ktv_common_commonui_KtvCommonEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(String hintPhase1, String hintPhase2) {
        Intrinsics.checkNotNullParameter(hintPhase1, "hintPhase1");
        Intrinsics.checkNotNullParameter(hintPhase2, "hintPhase2");
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(hintPhase1);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setText(hintPhase2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvCommonEmptyView(Context context, AttributeSet attributeSet) throws Throwable {
        ImageView imageView;
        TextView textView;
        TextView textView2;
        LinearLayout linearLayout;
        TextView textView3;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3e48, this, true);
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tf8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hno);
        } else {
            imageView = null;
        }
        this.b = imageView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hn7);
        } else {
            textView = null;
        }
        this.c = textView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hn8);
        } else {
            textView2 = null;
        }
        this.d = textView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j3e);
        } else {
            linearLayout = null;
        }
        this.e = linearLayout;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j3g);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j3f);
        } else {
            textView3 = null;
        }
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView2.getContext());
            c1615680s2NLJIIJJI.LJII("https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_bg_ktv_empty_black_light.png");
            c1615680s2NLJIIJJI.LJFF(imageView2);
        }
        if (textView != null) {
            KtvOrderSongThemeManager.LIZLLL(106, textView);
        }
        if (textView2 != null) {
            KtvOrderSongThemeManager.LIZLLL(107, textView2);
        }
        if (textView3 != null) {
            KtvOrderSongThemeManager.LIZLLL(108, textView3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        if (r4.equals("mine_want_sing") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r4.equals("play_list") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0088, code lost:
    
        if (r4.equals("sung") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008b, code lost:
    
        r1 = r3.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008d, code lost:
    
        if (r1 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008f, code lost:
    
        r1.setText(X.C1621630sBy.LJJIII(com.ss.android.ugc.aweme.R.string.__res_0x7f119ee1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0099, code lost:
    
        r1 = r3.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009b, code lost:
    
        if (r1 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009d, code lost:
    
        r1.setText(X.C1621630sBy.LJJIII(com.ss.android.ugc.aweme.R.string.__res_0x7f119ee2));
     */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            java.lang.String r0 = "tabName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.hashCode()
            java.lang.String r2 = ""
            switch(r0) {
                case -2123439502: goto L24;
                case -1877754167: goto L2d;
                case -906336856: goto L36;
                case -808572632: goto L5b;
                case 3541915: goto L82;
                case 1050790300: goto La8;
                default: goto Le;
            }
        Le:
            android.widget.TextView r1 = r3.c
            if (r1 == 0) goto L1c
            r0 = 2131861285(0x7f119f25, float:1.9356439E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
        L1c:
            android.widget.TextView r0 = r3.d
            if (r0 == 0) goto L23
            r0.setText(r2)
        L23:
            return
        L24:
            java.lang.String r0 = "mine_want_sing"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L8b
            goto Le
        L2d:
            java.lang.String r0 = "play_list"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L8b
            goto Le
        L36:
            java.lang.String r0 = "search"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Le
            android.widget.TextView r1 = r3.c
            if (r1 == 0) goto L4c
            r0 = 2131861233(0x7f119ef1, float:1.9356333E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
        L4c:
            android.widget.TextView r1 = r3.d
            if (r1 == 0) goto L23
            r0 = 2131861234(0x7f119ef2, float:1.9356335E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
            return
        L5b:
            java.lang.String r0 = "recently"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Le
            android.widget.TextView r1 = r3.c
            if (r1 == 0) goto L71
            r0 = 2131861168(0x7f119eb0, float:1.9356201E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
        L71:
            android.widget.TextView r1 = r3.d
            if (r1 == 0) goto L23
            if (r5 != 0) goto L7e
            r0 = 2131861172(0x7f119eb4, float:1.935621E38)
            java.lang.String r2 = X.C1621630sBy.LJJIII(r0)
        L7e:
            r1.setText(r2)
            return
        L82:
            java.lang.String r0 = "sung"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L8b
            goto Le
        L8b:
            android.widget.TextView r1 = r3.c
            if (r1 == 0) goto L99
            r0 = 2131861217(0x7f119ee1, float:1.93563E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
        L99:
            android.widget.TextView r1 = r3.d
            if (r1 == 0) goto L23
            r0 = 2131861218(0x7f119ee2, float:1.9356303E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
            return
        La8:
            java.lang.String r0 = "favorite"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Le
            android.widget.TextView r1 = r3.c
            if (r1 == 0) goto Lbe
            r0 = 2131861047(0x7f119e37, float:1.9355956E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
        Lbe:
            android.widget.TextView r0 = r3.d
            if (r0 == 0) goto L23
            r0.setText(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.commonui.KtvCommonEmptyView.LIZIZ(java.lang.String, boolean):void");
    }
}
