package X;

import Y.ACListenerS40S0100000_2;
import Y.ATListenerS615S0100000_4;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDC, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDC extends BubblePopupWindow {
    public final View LJIJI;
    public boolean LJIJJ;
    public int LJIJJLI;

    @Override // com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow, android.widget.PopupWindow
    public final void dismiss() {
        StackTraceElement[] stackTrace = new Exception().getStackTrace();
        if (stackTrace.length >= 2 && Intrinsics.areEqual("dispatchKeyEvent", stackTrace[1].getMethodName())) {
            if (this.LJIJI.isAttachedToWindow() && isShowing()) {
                LJ(this);
            } else {
                if (!isShowing()) {
                    return;
                }
                LJ(this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DDC(View view) {
        super(ExtKt.getActivity(view), false, false);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJIJI = view;
    }

    public static void LJ(BubblePopupWindow bubblePopupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(bubblePopupWindow);
        }
        super.dismiss();
    }

    public final void LJFF(View parent, String str, Function0<Unit> addCartListener, Function0<Unit> stopRemindListener, final Function0<Unit> closeFragmentListener) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(addCartListener, "addCartListener");
        Intrinsics.checkNotNullParameter(stopRemindListener, "stopRemindListener");
        Intrinsics.checkNotNullParameter(closeFragmentListener, "closeFragmentListener");
        setFocusable(true);
        setOutsideTouchable(false);
        setBackgroundDrawable(new ColorDrawable(0));
        LinearLayout linearLayout = new LinearLayout(this.LJIJI.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, DimensUtilKt.getDp(74)));
        TextView textView = new TextView(this.LJIJI.getContext());
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextSize(13.0f);
        textView.setTextColor(-1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        Integer numValueOf = Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
        C048J.LIZJ(textView, numValueOf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
        textView.setMaxWidth(UIUtils.getScreenWidth(textView.getContext()) - ((int) UIUtils.dip2Px(textView.getContext(), 42.0f)));
        linearLayout.addView(textView);
        LinearLayout linearLayout2 = new LinearLayout(this.LJIJI.getContext());
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = DimensUtilKt.getDp(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams);
        }
        TextView textView2 = new TextView(this.LJIJI.getContext());
        textView2.setText("不再提醒");
        textView2.setTextSize(12.0f);
        textView2.setGravity(17);
        textView2.setTextColor(-1);
        C048J.LIZJ(textView2, numValueOf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new ViewGroup.LayoutParams(DimensUtilKt.getDp(78), DimensUtilKt.getDp(23)));
        textView2.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(16)));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView2, new ATListenerS615S0100000_4(textView2, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(stopRemindListener, 55));
        TextView textView3 = new TextView(this.LJIJI.getContext());
        textView3.setText("加入购物车");
        textView3.setTextSize(12.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        C048J.LIZJ(textView3, numValueOf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, new ViewGroup.LayoutParams(DimensUtilKt.getDp(78), DimensUtilKt.getDp(24)));
        textView3.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(14)));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView3, new ATListenerS615S0100000_4(textView3, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(addCartListener, 56));
        linearLayout2.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.LJIJI.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new LinearLayout.LayoutParams(DimensUtilKt.getDp(8), -2));
        linearLayout2.addView(frameLayout);
        linearLayout2.addView(textView3);
        linearLayout.addView(linearLayout2);
        try {
            setBubbleView(linearLayout, Boolean.TRUE);
            setArrowVerticalSize(7);
            setArrowLongSize(20);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.sk.v.sku36", "s", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        setAutoDismissDelayMillis(0L);
        this.LJIJJLI = linearLayout.getMeasuredWidth();
        setTouchInterceptor(new View.OnTouchListener() { // from class: X.0DDE
            /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
                /*
                    r8 = this;
                    X.0DDC r0 = r8.a
                    boolean r0 = r0.isOutsideTouchable()
                    r7 = 1
                    r2 = 0
                    if (r0 != 0) goto L52
                    r6 = 0
                    if (r10 == 0) goto L6b
                    X.0DDC r5 = r8.a
                    float r4 = r10.getX(r2)
                    float r3 = r10.getY(r2)
                    int r1 = r5.LJIJJLI
                    r0 = 26
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    int r0 = com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(r0)
                    int r1 = r1 + r0
                    float r0 = (float) r1
                    int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                    if (r0 > 0) goto L63
                    int r1 = r5.LJIJJLI
                    r0 = 4
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    int r0 = com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(r0)
                    int r1 = r1 - r0
                    float r0 = (float) r1
                    int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                    if (r0 < 0) goto L63
                    int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                    if (r0 > 0) goto L63
                    r0 = -28
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    int r0 = com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(r0)
                    float r0 = (float) r0
                    int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                    if (r0 < 0) goto L63
                    kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r2
                    r0.invoke()
                L52:
                    X.0DDC r0 = r8.a
                    boolean r0 = r0.isFocusable()
                    if (r0 == 0) goto L77
                    X.0DDC r0 = r8.a
                    boolean r0 = r0.isOutsideTouchable()
                    if (r0 != 0) goto L77
                    return r7
                L63:
                    float r0 = r10.getY(r2)
                    int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
                    if (r0 < 0) goto L52
                L6b:
                    X.0DDC r0 = r8.a
                    android.view.View r0 = r0.getContentView()
                    if (r0 == 0) goto L52
                    r0.dispatchTouchEvent(r10)
                    goto L52
                L77:
                    r7 = 0
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0DDE.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
        setNeedPath(false);
        setInAnimTime(100L);
        setShadowLayerYOffset(4);
        setShowOutAnim(false);
        setShadowLayerColor(0);
        setHorizontalPadding(12);
        show(parent, (int) ((linearLayout.getMeasuredWidth() / 2.0f) + DimensUtilKt.getDp(Double.valueOf(3.5d))), -((int) ((linearLayout.getMeasuredWidth() / 2.0f) + DimensUtilKt.getDp(4))), 0, 80);
        this.LJIJJ = true;
    }
}
