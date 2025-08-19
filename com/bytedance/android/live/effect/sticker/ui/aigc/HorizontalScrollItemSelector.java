package com.bytedance.android.live.effect.sticker.ui.aigc;

import X.C0XNL;
import X.InterfaceC1661006Vp;
import Y.ACListenerS17S0200000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class HorizontalScrollItemSelector extends HorizontalScrollView {
    public final Lazy a;
    public final Lazy b;
    public final List<String> c;
    public int d;
    public InterfaceC1661006Vp e;
    public final Lazy f;
    public final Lazy g;

    public final int getCurrentSelectItemIndex() {
        return this.d;
    }

    private final LinearLayout.LayoutParams getContainerLinearLayoutLayoutParams() {
        return (LinearLayout.LayoutParams) this.a.getValue();
    }

    private final int getFirstItemLeftMargin() {
        return ((Number) this.f.getValue()).intValue();
    }

    private final int getNormalItemLeftMargin() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final LinearLayout getContainerLinearLayout() {
        return (LinearLayout) this.b.getValue();
    }

    public final String getCurrentSelectKeyword() {
        int i = this.d;
        if (i >= 0 && i <= ((ArrayList) this.c).size()) {
            return (String) ((ArrayList) this.c).get(this.d);
        }
        return "";
    }

    public final void setItemSelectListener(InterfaceC1661006Vp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.aig.HorizontalScrollItemSelector", "com_bytedance_android_live_effect_sticker_ui_aigc_HorizontalScrollItemSelector_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setKeywordList(List<String> list) {
        int normalItemLeftMargin;
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.c).clear();
        this.d = -1;
        scrollTo(0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getContainerLinearLayout());
        ((ArrayList) this.c).addAll(list);
        Iterator it = ((ArrayList) this.c).iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            String str = (String) it.next();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AigcKeywordItemView aigcKeywordItemView = new AigcKeywordItemView(context, null, 0);
            aigcKeywordItemView.setText(str);
            aigcKeywordItemView.setPosition(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(aigcKeywordItemView, new ACListenerS17S0200000_3(this, aigcKeywordItemView, 20));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i == 0) {
                normalItemLeftMargin = getFirstItemLeftMargin();
            } else {
                normalItemLeftMargin = getNormalItemLeftMargin();
            }
            layoutParams.leftMargin = normalItemLeftMargin;
            getContainerLinearLayout().addView(aigcKeywordItemView, layoutParams);
            i = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalScrollItemSelector(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(33));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 40));
        this.c = new ArrayList();
        this.d = -1;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(28));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(29));
        setBackground(null);
        setOverScrollMode(2);
        addView(getContainerLinearLayout(), getContainerLinearLayoutLayoutParams());
    }
}
