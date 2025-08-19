package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08US, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08US {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.util.AttributeSet] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView] */
    public static BaseMessageView LIZ(final Context context, AbstractC1456330ntM message, int i) {
        BaseMessageView c08ut;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        String type = message.LJFF().getType();
        final ?? r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        switch (type.hashCode()) {
            case -2042205234:
                if (type.equals("info_comment")) {
                    final int i2 = 0;
                    c08ut = new BaseMessageView(context, r1, i2) { // from class: X.08UV
                        public TextView a;
                        public FrameLayout b;
                        public boolean c;
                        public int d;

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public int getLayoutId() {
                            return R.layout.__res_0x7f0d3c06;
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public final void D1() {
                            this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text);
                            this.a = textView;
                            if (textView != null) {
                                textView.setTypeface(Typeface.DEFAULT_BOLD);
                            }
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public int getTopMargin() {
                            if (this.d != 1 || !this.c) {
                                return 0;
                            }
                            return C1621630sBy.LIZJ(6.0f);
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.mes.CommentMessageView", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_message_CommentMessageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        private final void setStyle(int i3) {
                            int measuredWidth;
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
                            FrameLayout frameLayout = this.b;
                            if (frameLayout != null) {
                                frameLayout.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            this.d = i3;
                            int measuredWidth2 = 0;
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    FrameLayout frameLayout2 = this.b;
                                    if (frameLayout2 != null) {
                                        measuredWidth2 = frameLayout2.getMeasuredWidth();
                                    }
                                    if (measuredWidth2 >= C1621630sBy.LIZJ(240.0f)) {
                                        BaseMessageView.H1(C1621630sBy.LIZJ(240.0f), this.b);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            FrameLayout frameLayout3 = this.b;
                            if (frameLayout3 != null) {
                                measuredWidth = frameLayout3.getMeasuredWidth();
                            } else {
                                measuredWidth = 0;
                            }
                            if (measuredWidth < C1621630sBy.LIZJ(240.0f)) {
                                return;
                            }
                            BaseMessageView.H1(C1621630sBy.LIZJ(240.0f), this.b);
                            this.c = false;
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public final void E1(AbstractC1456330ntM message2, int i3) {
                            Spannable spannableLJIILJJIL;
                            Intrinsics.checkNotNullParameter(message2, "message");
                            if (message2 instanceof C08UX) {
                                spannableLJIILJJIL = ((C08UX) message2).LIZLLL.LJIILJJIL();
                            } else if (!(message2 instanceof C08UW)) {
                                return;
                            } else {
                                spannableLJIILJJIL = ((C08UW) message2).LIZLLL;
                            }
                            if (spannableLJIILJJIL != null) {
                                TextView textView = this.a;
                                if (textView != null) {
                                    textView.setText(spannableLJIILJJIL);
                                }
                                TextView textView2 = this.a;
                                if (textView2 != null) {
                                    textView2.setVisibility(0);
                                }
                                TextView textView3 = this.a;
                                if (textView3 != null) {
                                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                                }
                            } else {
                                TextView textView4 = this.a;
                                if (textView4 != null) {
                                    textView4.setVisibility(8);
                                }
                            }
                            if (FloatWindowSetting.LJFF()) {
                                FrameLayout frameLayout = this.b;
                                if (frameLayout != null) {
                                    frameLayout.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861f7));
                                }
                            } else {
                                FrameLayout frameLayout2 = this.b;
                                if (frameLayout2 != null) {
                                    frameLayout2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861f4));
                                }
                            }
                            FloatWindowSetting.LJIIIIZZ(this.a);
                            setStyle(i3);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, r1, i2);
                            Intrinsics.checkNotNullParameter(context, "context");
                            this.c = true;
                        }
                    };
                    c08ut.E1(message, i);
                    r1 = c08ut;
                    break;
                }
                break;
            case -13828987:
                if (type.equals("suggestion_promote")) {
                    c08ut = new C08UT(context);
                    c08ut.E1(message, i);
                    r1 = c08ut;
                    break;
                }
                break;
            case 3641990:
                if (type.equals("warn")) {
                    c08ut = new BaseMessageView(context) { // from class: X.08UJ
                        public TextView a;
                        public TextView b;
                        public ConstraintLayout c;
                        public View d;

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public int getLayoutId() {
                            return R.layout.__res_0x7f0d3c0e;
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public final void D1() {
                            this.c = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
                            this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_content);
                            this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1lv_res_0x7f0ab39c);
                            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1lx_res_0x7f0ab39f);
                            TextView textView = this.a;
                            if (textView != null) {
                                textView.setTypeface(Typeface.DEFAULT_BOLD);
                            }
                            TextView textView2 = this.b;
                            if (textView2 != null) {
                                textView2.setTypeface(Typeface.DEFAULT_BOLD);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, null, 0);
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.mes.WarnMessageView", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_message_WarnMessageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        private final void setStyle(int i3) {
                            if (i3 != 1 && i3 != 2) {
                                if (i3 == 3) {
                                    if (FloatWindowSetting.LJFF()) {
                                        ConstraintLayout constraintLayout = this.c;
                                        if (constraintLayout != null) {
                                            constraintLayout.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861fb));
                                            return;
                                        }
                                        return;
                                    }
                                    ConstraintLayout constraintLayout2 = this.c;
                                    if (constraintLayout2 == null) {
                                        return;
                                    }
                                    constraintLayout2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861fa));
                                    return;
                                }
                                return;
                            }
                            ConstraintLayout constraintLayout3 = this.c;
                            if (constraintLayout3 != null) {
                                constraintLayout3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861f4));
                            }
                            BaseMessageView.H1(C1621630sBy.LIZJ(240.0f), this.c);
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public final void E1(AbstractC1456330ntM message2, int i3) {
                            Intrinsics.checkNotNullParameter(message2, "message");
                            if (!(message2 instanceof C08UR)) {
                                return;
                            }
                            setStyle(i3);
                            TextView textView = this.a;
                            if (textView != null) {
                                textView.setText(((C08UR) message2).LIZLLL);
                            }
                            TextView textView2 = this.b;
                            if (textView2 != null) {
                                textView2.setText(((C08UR) message2).LJ);
                            }
                            View view = this.d;
                            if (view != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(message2, 647));
                            }
                        }
                    };
                    c08ut.E1(message, i);
                    r1 = c08ut;
                    break;
                }
                break;
            case 96784904:
                if (type.equals("error")) {
                    c08ut = new C08UL(context);
                    c08ut.E1(message, i);
                    r1 = c08ut;
                    break;
                }
                break;
            case 1231256097:
                if (type.equals("info_gift")) {
                    c08ut = new BaseMessageView(context) { // from class: X.0nwP
                        public TextView a;
                        public TextView b;
                        public HSImageView c;
                        public TextView d;
                        public TextView e;
                        public ConstraintLayout f;
                        public int g;

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public int getLayoutId() {
                            return R.layout.__res_0x7f0d3c09;
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public int getTopMargin() {
                            if (this.g == 1) {
                                return C1621630sBy.LIZJ(6.0f);
                            }
                            return 0;
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public final void D1() {
                            this.f = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k46);
                            this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_user_name);
                            this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2ch_res_0x7f0ab86e);
                            this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.loh);
                            this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._11e_res_0x7f0ab611);
                            this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3ls_res_0x7f0ac037);
                            TextView textView = this.a;
                            if (textView != null) {
                                textView.setTypeface(Typeface.DEFAULT_BOLD);
                            }
                            TextView textView2 = this.b;
                            if (textView2 != null) {
                                textView2.setTypeface(Typeface.DEFAULT_BOLD);
                            }
                            try {
                                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(C442650HHg.LIZ().getAssets(), "font/ttlive_base_gift_combo_font.ttf");
                                TextView textView3 = this.e;
                                if (textView3 != null) {
                                    textView3.setTypeface(typefaceCreateFromAsset, 1);
                                }
                                TextView textView4 = this.d;
                                if (textView4 != null) {
                                    textView4.setTypeface(typefaceCreateFromAsset, 1);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.mes.gif36", "inv", "java/lang/Exception", ProfileManager.VERSION);
                                ALogger.e("GameGiftViewHolder", String.valueOf(e));
                                TextView textView5 = this.e;
                                if (textView5 != null) {
                                    textView5.setTypeface(Typeface.DEFAULT_BOLD);
                                }
                                TextView textView6 = this.d;
                                if (textView6 != null) {
                                    textView6.setTypeface(Typeface.DEFAULT_BOLD);
                                }
                            }
                        }

                        private final void setStyle(int i3) {
                            this.g = i3;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, null, 0);
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        public final CharSequence L1(String str) {
                            if (FloatWindowSetting.LJI() && str != null) {
                                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f061f67));
                                SpannableString spannableString = new SpannableString(str);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, str.length(), 33);
                                return spannableString;
                            }
                            return str;
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.mes.gif36", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_message_GiftMessageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        public final int I1(long j) {
                            if (FloatWindowSetting.LJI()) {
                                return R.drawable.__res_0x7f0861f4;
                            }
                            if (1 <= j && j < 100) {
                                return R.drawable.__res_0x7f086200;
                            }
                            if (100 <= j && j < 500) {
                                return R.drawable.__res_0x7f0861ff;
                            }
                            if (500 <= j && j < 1001) {
                                return R.drawable.__res_0x7f0861fe;
                            }
                            if (1000 <= j && j < 10001) {
                                return R.drawable.__res_0x7f0861fd;
                            }
                            return R.drawable.__res_0x7f0861fc;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:107:0x01ab  */
                        /* JADX WARN: Removed duplicated region for block: B:70:0x0105  */
                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void E1(X.AbstractC1456330ntM r16, int r17) {
                            /*
                                Method dump skipped, instructions count: 436
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1458220nwP.E1(X.0ntM, int):void");
                        }
                    };
                    c08ut.E1(message, i);
                    r1 = c08ut;
                    break;
                }
                break;
            case 1231405291:
                if (type.equals("info_link")) {
                    c08ut = new C08UN(context);
                    c08ut.E1(message, i);
                    r1 = c08ut;
                    break;
                }
                break;
            case 1840186118:
                if (type.equals("suggestion_default")) {
                    c08ut = new BaseMessageView(context) { // from class: X.08UI
                        public TextView a;
                        public ConstraintLayout b;
                        public View c;

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public int getLayoutId() {
                            return R.layout.__res_0x7f0d3c0c;
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public final void D1() {
                            this.b = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
                            this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_content);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ln4);
                            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ln5);
                            TextView textView = this.a;
                            if (textView != null) {
                                textView.setTypeface(Typeface.DEFAULT_BOLD);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, null, 0);
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.mes.SuggestionMessageView", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_message_SuggestionMessageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        private final void setStyle(int i3) {
                            if (i3 != 1 && i3 != 2) {
                                if (i3 == 3) {
                                    if (FloatWindowSetting.LJFF()) {
                                        ConstraintLayout constraintLayout = this.b;
                                        if (constraintLayout != null) {
                                            constraintLayout.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861fb));
                                            return;
                                        }
                                        return;
                                    }
                                    ConstraintLayout constraintLayout2 = this.b;
                                    if (constraintLayout2 == null) {
                                        return;
                                    }
                                    constraintLayout2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861fa));
                                    return;
                                }
                                return;
                            }
                            ConstraintLayout constraintLayout3 = this.b;
                            if (constraintLayout3 != null) {
                                constraintLayout3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861f4));
                            }
                            BaseMessageView.H1(C1621630sBy.LIZJ(240.0f), this.b);
                        }

                        @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
                        public final void E1(AbstractC1456330ntM message2, int i3) {
                            Intrinsics.checkNotNullParameter(message2, "message");
                            if (!(message2 instanceof C1456530ntg)) {
                                return;
                            }
                            setStyle(i3);
                            TextView textView = this.a;
                            if (textView != null) {
                                textView.setText(((C1456530ntg) message2).LIZLLL);
                            }
                            View view = this.c;
                            if (view != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(message2, 646));
                            }
                        }
                    };
                    c08ut.E1(message, i);
                    r1 = c08ut;
                    break;
                }
                break;
        }
        message.LIZJ();
        return r1;
    }
}
