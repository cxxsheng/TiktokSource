package com.bytedance.android.live.liveinteract.linkpanel.view;

import X.C048N;
import X.C05F3;
import X.C0XNL;
import X.C1621630sBy;
import Y.ACListenerS4S0400000_6;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.bubble.LiveBubbleView;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.viewbinder.ApplyTitlePanelType;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class PaidQueueTabView extends ConstraintLayout {
    public LiveBubbleView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final View e;
    public final TextView f;
    public final ImageView g;
    public Function1<? super Integer, Unit> h;
    public Function1<? super Integer, Unit> i;
    public ApplyTitlePanelType j;
    public Integer k;

    private final int getSortValueAb() {
        return R.string.__res_0x7f113611;
    }

    public final void setDefaultTab(int i) {
        setCurrentTab(i);
    }

    public final void setSortOnClickListener(Function1<? super Integer, Unit> function1) {
        this.i = function1;
    }

    public final void setPanelType(ApplyTitlePanelType panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        this.j = panelType;
    }

    public final void setTabOnClickListener(Function1<? super Integer, Unit> tabOnClickListener) {
        Intrinsics.checkNotNullParameter(tabOnClickListener, "tabOnClickListener");
        this.h = tabOnClickListener;
    }

    public final int D1(int i) {
        switch (i) {
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return getSortValueAb();
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                if (this.j == ApplyTitlePanelType.GUEST_APPLY) {
                    return R.string.__res_0x7f11659d;
                }
                return R.string.__res_0x7f11659c;
            default:
                return R.string.__res_0x7f1165a0;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.v.PaidQueueTabView", "com_bytedance_android_live_liveinteract_linkpanel_view_PaidQueueTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setQueueSortTypeVisibility(boolean z) {
        int i;
        this.k = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE.LIZ();
        TextView textView = this.d;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSortType");
            textView = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        ImageView imageView2 = this.g;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSortRuleIv");
        } else {
            imageView = imageView2;
        }
        imageView.setVisibility(8);
    }

    public final void setApplyUserCount(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        TextView textView = this.c;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCommonTab");
            textView = null;
        }
        textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a974, pair.getFirst()));
        TextView textView3 = this.b;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaidTab");
        } else {
            textView2 = textView3;
        }
        textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a99f, pair.getSecond()));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setCurrentTab(int r9) {
        /*
            r8 = this;
            r5 = 2
            java.lang.String r2 = "#FF161823"
            java.lang.String r1 = "#7F161823"
            if (r9 != r5) goto La3
            r3 = r2
        L8:
            r2 = r1
        L9:
            android.widget.TextView r1 = r8.b
            java.lang.String r7 = "mPaidTab"
            r6 = 0
            if (r1 != 0) goto L14
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r1 = r6
        L14:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r3)
            r1.setTextColor(r0)
            android.widget.TextView r1 = r8.c
            java.lang.String r4 = "mCommonTab"
            if (r1 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r1 = r6
        L25:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r2)
            r1.setTextColor(r0)
            if (r9 != r5) goto L8d
            r2 = 2131863964(0x7f11a99c, float:1.9361872E38)
        L31:
            android.widget.TextView r1 = r8.d
            if (r1 != 0) goto L3b
            java.lang.String r0 = "mSortType"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r6
        L3b:
            java.lang.String r0 = X.C1621630sBy.LJJIII(r2)
            r1.setText(r0)
            r3 = 2131858476(0x7f11942c, float:1.9350741E38)
            if (r5 != r9) goto La9
            android.widget.TextView r2 = r8.b
            if (r2 != 0) goto L4f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r2 = r6
        L4f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = X.C1621630sBy.LJJIII(r3)
            r1.append(r0)
            android.widget.TextView r0 = r8.b
            if (r0 != 0) goto L62
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r6
        L62:
            java.lang.CharSequence r0 = r0.getText()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.livesdk.LiveAccessibilityHelper.LIZ(r2, r0)
            android.widget.TextView r1 = r8.c
            if (r1 != 0) goto L78
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r1 = r6
        L78:
            android.widget.TextView r0 = r8.c
            if (r0 != 0) goto L8b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
        L7f:
            java.lang.CharSequence r0 = r6.getText()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            com.bytedance.android.livesdk.LiveAccessibilityHelper.LIZ(r1, r0)
            return
        L8b:
            r6 = r0
            goto L7f
        L8d:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r0 = com.bytedance.android.live.core.setting.LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE
            java.lang.Object r1 = r0.LIZ()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
            int r2 = r8.D1(r0)
            goto L31
        La3:
            r3 = r1
            r0 = 1
            if (r9 != r0) goto L8
            goto L9
        La9:
            android.widget.TextView r1 = r8.b
            if (r1 != 0) goto Lb1
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r1 = r6
        Lb1:
            android.widget.TextView r0 = r8.b
            if (r0 != 0) goto Lb9
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r6
        Lb9:
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            com.bytedance.android.livesdk.LiveAccessibilityHelper.LIZ(r1, r0)
            android.widget.TextView r2 = r8.c
            if (r2 != 0) goto Lcc
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r2 = r6
        Lcc:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = X.C1621630sBy.LJJIII(r3)
            r1.append(r0)
            android.widget.TextView r0 = r8.c
            if (r0 != 0) goto Led
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
        Lde:
            java.lang.CharSequence r0 = r6.getText()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.livesdk.LiveAccessibilityHelper.LIZ(r2, r0)
            return
        Led:
            r6 = r0
            goto Lde
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.linkpanel.view.PaidQueueTabView.setCurrentTab(int):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaidQueueTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void I1(TextView textView, boolean z) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (z) {
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f0869e8, 0);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [T, android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r9v3, types: [T, android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r9v4, types: [T, android.view.View, android.widget.TextView] */
    public final LiveBubbleView E1(int i, View view) {
        LiveBubbleView liveBubbleView = this.a;
        if (liveBubbleView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(liveBubbleView);
        }
        int iLIZJ = C1621630sBy.LIZJ(10.0f);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        LiveBubbleView.Builder builder = new LiveBubbleView.Builder((Activity) context);
        builder.LJI = false;
        builder.LJIJI = true;
        builder.LJFF = -1L;
        builder.LIZJ = false;
        builder.LJIJJ = true;
        builder.LJ = -C1621630sBy.LIZJ(10.0f);
        builder.LIZLLL = -C1621630sBy.LIZJ(10.0f);
        builder.setPadding(0.1f);
        builder.setNeedArrow(false);
        builder.LIZ(C1621630sBy.LIZJ(110.0f));
        builder.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C048N c048n = new C048N(context2);
        c048n.setOrientation(1);
        c048n.setPadding(0, iLIZJ, 0, 0);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c048n, new ViewGroup.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(110), -2));
        if (LinkPanelUtilKt.LJIIIZ()) {
            ?? textView = new TextView(c048n.getContext());
            objectRef3.element = textView;
            textView.setText(R.string.__res_0x7f11659c);
            textView.setGravity(8388611);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(100), -2);
            textView.setGravity(8388611);
            textView.setPadding(iLIZJ, iLIZJ, iLIZJ, iLIZJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            textView.setLines(1);
            textView.setCompoundDrawablePadding(C1621630sBy.LIZJ(5.0f));
            H1(objectRef2, this, objectRef, objectRef3, i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS4S0400000_6(this, objectRef2, objectRef, objectRef3, 3));
            c048n.addView(textView);
            View view2 = new View(c048n.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new ViewGroup.LayoutParams(-1, UtilityKotlinExtentionsKt.LJIIJ(1)));
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E3E3E5"));
            c048n.addView(view2);
        }
        final ?? textView2 = new TextView(c048n.getContext());
        textView2.setText(getSortValueAb());
        objectRef.element = textView2;
        textView2.setGravity(8388611);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        textView2.setTextSize(1, 14.0f);
        textView2.setCompoundDrawablePadding(C1621630sBy.LIZJ(5.0f));
        H1(objectRef2, this, objectRef, objectRef3, i);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(100), -2);
        textView2.setGravity(8388611);
        textView2.setPadding(iLIZJ, iLIZJ, iLIZJ, iLIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
        textView2.setLines(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS4S0400000_6(this, objectRef2, objectRef, objectRef3, 4));
        TimonTransmit.android_view_View_postDelayed(textView2, new Runnable() { // from class: X.0BYl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LiveAccessibilityHelper.LJIILIIL(textView2);
            }
        }, 500L);
        c048n.addView(textView2);
        View view3 = new View(c048n.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, new ViewGroup.LayoutParams(-1, UtilityKotlinExtentionsKt.LJIIJ(1)));
        view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E3E3E5"));
        c048n.addView(view3);
        ?? textView3 = new TextView(c048n.getContext());
        objectRef2.element = textView3;
        textView3.setText(R.string.__res_0x7f1165a0);
        textView3.setGravity(8388611);
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        ViewGroup.LayoutParams layoutParams3 = new ViewGroup.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(100), -2);
        textView3.setGravity(8388611);
        textView3.setPadding(iLIZJ, iLIZJ, iLIZJ, iLIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams3);
        textView3.setLines(1);
        textView3.setCompoundDrawablePadding(C1621630sBy.LIZJ(5.0f));
        Integer currentSortMode = this.k;
        Intrinsics.checkNotNullExpressionValue(currentSortMode, "currentSortMode");
        H1(objectRef2, this, objectRef, objectRef3, currentSortMode.intValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS4S0400000_6(this, objectRef2, objectRef, objectRef3, 5));
        c048n.addView(textView3);
        builder.LJII = c048n;
        LiveBubbleView liveBubbleView2 = new LiveBubbleView(builder);
        liveBubbleView2.setPriorityLevel(10);
        liveBubbleView2.LJIIJJI(view, 80, true);
        return liveBubbleView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidQueueTabView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = ApplyTitlePanelType.UNKNOWN;
        this.k = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d41f9, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s0g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.es2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a2p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zrn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2_w_res_0x7f0abe54);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ngm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaidTab");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 229)));
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCommonTab");
            textView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 230)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 231)));
    }

    public static final void H1(Ref.ObjectRef<TextView> objectRef, PaidQueueTabView paidQueueTabView, Ref.ObjectRef<TextView> objectRef2, Ref.ObjectRef<TextView> objectRef3, int i) {
        switch (i) {
            case 40:
                TextView textView = objectRef.element;
                if (textView != null) {
                    paidQueueTabView.I1(textView, true);
                }
                TextView textView2 = objectRef2.element;
                if (textView2 != null) {
                    paidQueueTabView.I1(textView2, false);
                }
                TextView textView3 = objectRef3.element;
                if (textView3 != null) {
                    paidQueueTabView.I1(textView3, false);
                    break;
                }
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                TextView textView4 = objectRef.element;
                if (textView4 != null) {
                    paidQueueTabView.I1(textView4, false);
                }
                TextView textView5 = objectRef2.element;
                if (textView5 != null) {
                    paidQueueTabView.I1(textView5, true);
                }
                TextView textView6 = objectRef3.element;
                if (textView6 != null) {
                    paidQueueTabView.I1(textView6, false);
                    break;
                }
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                TextView textView7 = objectRef.element;
                if (textView7 != null) {
                    paidQueueTabView.I1(textView7, false);
                }
                TextView textView8 = objectRef2.element;
                if (textView8 != null) {
                    paidQueueTabView.I1(textView8, false);
                }
                TextView textView9 = objectRef3.element;
                if (textView9 != null) {
                    paidQueueTabView.I1(textView9, true);
                    break;
                }
                break;
        }
    }
}
