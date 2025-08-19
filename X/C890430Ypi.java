package X;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ypi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890430Ypi extends FrameLayout {
    public final DynamicCardContext a;
    public AnnieXLynxView b;
    public InterfaceC889950Yow c;

    public final AnnieXLynxView getAnnieXLynxView() {
        return this.b;
    }

    public final DynamicCardContext getCardContext() {
        return this.a;
    }

    public final InterfaceC889950Yow getLayoutCostInspect() {
        return this.c;
    }

    public final void setAnnieXLynxView(AnnieXLynxView annieXLynxView) {
        this.b = annieXLynxView;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
    }

    public final void setLayoutCostInspect(InterfaceC889950Yow interfaceC889950Yow) {
        this.c = interfaceC889950Yow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C890430Ypi(DynamicCardContext cardContext) {
        super(cardContext.a);
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.a = cardContext;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.co.ui.v.DynamicWrapperView", "com_ss_android_ugc_aweme_search_dynamic_core_ui_view_DynamicWrapperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onMeasure(i, i2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        InterfaceC889950Yow interfaceC889950Yow = this.c;
        if (interfaceC889950Yow != null) {
            interfaceC889950Yow.LIZ(jCurrentTimeMillis2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onLayout(z, i, i2, i3, i4);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        InterfaceC889950Yow interfaceC889950Yow = this.c;
        if (interfaceC889950Yow != null) {
            interfaceC889950Yow.LJI(jCurrentTimeMillis2);
        }
    }
}
