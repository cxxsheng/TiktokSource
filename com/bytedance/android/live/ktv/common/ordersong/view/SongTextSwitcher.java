package com.bytedance.android.live.ktv.common.ordersong.view;

import X.C05F3;
import X.C0OA0;
import X.C0XNL;
import X.C1295704vQ;
import X.C1621630sBy;
import X.InterfaceC619120O9z;
import Y.ACListenerS29S1100000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.widget.bubble.LiveBubbleView;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.ordersong.view.SongTextSwitcher;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class SongTextSwitcher extends AppCompatTextView {
    public List<String> a;
    public final int b;
    public final float c;
    public LiveBubbleView d;
    public Function1<? super String, Unit> e;
    public Function1<? super Boolean, Unit> f;
    public boolean g;
    public boolean h;

    public final Function1<String, Unit> getOnTextSelectedListener() {
        return this.e;
    }

    public final Function1<Boolean, Unit> getOnWindowStateListener() {
        return this.f;
    }

    private final LinearLayout getBubbleContentView() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        KtvOrderSongThemeManager.LIZIZ(1, linearLayout);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-2, -2));
        linearLayout.setGravity(17);
        List<String> list = this.a;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                List<String> list2 = this.a;
                Intrinsics.checkNotNull(list2);
                String str = list2.get(i);
                TextView textView = new TextView(linearLayout.getContext());
                textView.setGravity(19);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, C1621630sBy.LIZJ(37.0f)));
                textView.setText(str);
                textView.setMinWidth(C1621630sBy.LIZJ(107.0f));
                textView.setLines(1);
                textView.setTextSize(this.c);
                textView.setTextColor(this.b);
                if (Intrinsics.areEqual(getText(), str)) {
                    Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086cdf);
                    drawableLJIIJJI.setBounds(0, 0, C1621630sBy.LIZJ(13.0f), C1621630sBy.LIZJ(12.0f));
                    textView.setCompoundDrawables(null, null, drawableLJIIJJI, null);
                    textView.setCompoundDrawablePadding(C1621630sBy.LIZJ(8.0f));
                } else {
                    textView.setCompoundDrawables(null, null, null, null);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS29S1100000_2(this, str, 4));
                textView.setPadding(C1621630sBy.LIZJ(12.0f), 0, C1621630sBy.LIZJ(12.0f), 0);
                linearLayout.addView(textView);
                List<String> list3 = this.a;
                Intrinsics.checkNotNull(list3);
                if (i < list3.size() - 1) {
                    View view = new View(linearLayout.getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, C1621630sBy.LIZJ(0.5f)));
                    view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1f161823"));
                    linearLayout.addView(view);
                }
            }
        }
        LayoutParamExtensionsKt.LJIIJJI(linearLayout, C1621630sBy.LIZJ(10.0f));
        return linearLayout;
    }

    public final void LJIJJLI() {
        Activity activityLIZ;
        if (this.g || (activityLIZ = C1295704vQ.LIZ(getContext())) == null) {
            return;
        }
        LiveBubbleView.Builder builder = new LiveBubbleView.Builder(activityLIZ);
        LinearLayout view = getBubbleContentView();
        Intrinsics.checkNotNullParameter(view, "view");
        builder.LJII = view;
        builder.LJI = false;
        builder.LJIJI = true;
        builder.LJFF = -1L;
        builder.LIZ(C1621630sBy.LIZJ(112.0f));
        builder.LJIIIZ = C1621630sBy.LIZJ(89.0f) + ((int) UIUtils.dip2Px(builder.LIZ, 14.0f));
        builder.LIZIZ = -1;
        builder.LIZJ = false;
        builder.LJIJJ = true;
        builder.LJIILL = new InterfaceC619120O9z() { // from class: X.0PmX
            @Override // X.InterfaceC619120O9z
            public final void bubbleDismiss() {
                Function1<Boolean, Unit> onWindowStateListener = this.LIZ.getOnWindowStateListener();
                if (onWindowStateListener != null) {
                    onWindowStateListener.invoke(Boolean.TRUE);
                }
                SongTextSwitcher songTextSwitcher = this.LIZ;
                songTextSwitcher.g = false;
                songTextSwitcher.h = false;
            }
        };
        builder.LJIILLIIL = new C0OA0() { // from class: X.0PmY
            @Override // X.C0OA0
            public final void bubbleShow() {
                this.LIZ.h = true;
            }
        };
        LiveBubbleView liveBubbleView = new LiveBubbleView(builder);
        Lazy lazy = KtvSettingHelper.LJJ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            liveBubbleView.setPriorityLevel(10);
        }
        this.d = liveBubbleView;
        liveBubbleView.LJIIJJI(this, 80, true);
        Function1<? super Boolean, Unit> function1 = this.f;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        this.g = true;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0PmW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SongTextSwitcher songTextSwitcher = this.a;
                    if (songTextSwitcher.g && !songTextSwitcher.h) {
                        LiveBubbleView liveBubbleView2 = songTextSwitcher.d;
                        if (liveBubbleView2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(liveBubbleView2);
                        }
                        LiveBubbleView liveBubbleView3 = this.a.d;
                        if (liveBubbleView3 != null) {
                            liveBubbleView3.LJIIIIZZ();
                        }
                        SongTextSwitcher songTextSwitcher2 = this.a;
                        songTextSwitcher2.g = false;
                        songTextSwitcher2.h = false;
                        Function1<Boolean, Unit> onWindowStateListener = songTextSwitcher2.getOnWindowStateListener();
                        if (onWindowStateListener != null) {
                            onWindowStateListener.invoke(Boolean.TRUE);
                        }
                    }
                }
            }, 2000L);
        }
    }

    public final void setOnTextSelectedListener(Function1<? super String, Unit> function1) {
        this.e = function1;
    }

    public final void setOnWindowStateListener(Function1<? super Boolean, Unit> function1) {
        this.f = function1;
    }

    public final void setSwitcherTextList(List<String> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        this.a = datas;
    }

    public final void LJIJJ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        setText(str);
        Function1<? super String, Unit> function1 = this.e;
        if (function1 != null) {
            function1.invoke(str);
        }
        LiveBubbleView liveBubbleView = this.d;
        if (liveBubbleView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(liveBubbleView);
        }
        this.g = false;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.ordersong.v.SongTextSwitcher", "com_bytedance_android_live_ktv_common_ordersong_view_SongTextSwitcher_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SongTextSwitcher(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        int iLIZ = KtvOrderSongThemeManager.LIZ(10);
        this.b = iLIZ;
        float fLIZIZ = C1621630sBy.LIZIZ(4.5f);
        this.c = fLIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 93)));
        setGravity(17);
        setTextColor(iLIZ);
        setTextSize(fLIZIZ);
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086cde);
        drawableLJIIJJI.setBounds(0, 0, C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(11.0f));
        setCompoundDrawables(null, null, drawableLJIIJJI, null);
        setCompoundDrawablePadding(C1621630sBy.LIZJ(6.0f));
    }
}
