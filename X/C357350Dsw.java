package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import androidx.core.view.NestedScrollingParent3;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Dsw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357350Dsw extends C283300Awn implements NestedScrollingParent3 {
    public final SlcTemplateContext e;
    public final C357360Dsx f;
    public final Scroller g;
    public int h;
    public int i;
    public int j;
    public int k;
    public List<String> l;

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    public final C357360Dsx getActions() {
        return this.f;
    }

    public final SlcTemplateContext getSlcTemplateContext() {
        return this.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        if (this.g.computeScrollOffset()) {
            setTranslationX(this.g.getCurrX());
            invalidate();
        }
    }

    public final void LJII() {
        C357360Dsx c357360Dsx = this.f;
        if (c357360Dsx != null && c357360Dsx.LIZ != null && Intrinsics.areEqual(c357360Dsx.LIZ.invoke(), this)) {
            this.f.LIZIZ.invoke(null);
        }
        this.g.forceFinished(true);
        setTranslationX(0.0f);
    }

    @Override // X.C283300Awn, com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.col.sl.wid.ProductCardContainerView", "com_bytedance_android_shopping_collect_slice_widgets_ProductCardContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c7  */
    @Override // com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C357350Dsw.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public static void LJI(C357350Dsw c357350Dsw, boolean z) {
        Function1<C357350Dsw, Unit> function1;
        int translationX = (int) c357350Dsw.getTranslationX();
        if (z) {
            C357360Dsx c357360Dsx = c357350Dsw.f;
            if (c357360Dsx != null && (function1 = c357360Dsx.LIZIZ) != null) {
                function1.invoke(c357350Dsw);
            }
            c357350Dsw.g.startScroll(translationX, 0, (-c357350Dsw.i) - translationX, 0, CameraPositionSearchWaitTime.DEFAULT);
            ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(c357350Dsw);
            if (slcViewManager != null) {
                slcViewManager.getTemplateContext().dispatchAction(new SlcCommonAction("collectListDeleteShow", null), c357350Dsw, slcViewManager.getDataCtx(), null);
            }
        } else {
            c357350Dsw.g.startScroll(translationX, 0, -translationX, 0, CameraPositionSearchWaitTime.DEFAULT);
            C357360Dsx c357360Dsx2 = c357350Dsw.f;
            if (c357360Dsx2 != null && c357360Dsx2.LIZ != null && Intrinsics.areEqual(c357360Dsx2.LIZ.invoke(), c357350Dsw)) {
                c357350Dsw.f.LIZIZ.invoke(null);
            }
        }
        c357350Dsw.invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C357350Dsw(Context context, SlcTemplateContext slcTemplateContext, C357360Dsx c357360Dsx) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(slcTemplateContext, "slcTemplateContext");
        this.e = slcTemplateContext;
        this.f = c357360Dsx;
        this.g = new Scroller(context);
        this.i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 210, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.l = CollectionsKt__CollectionsKt.emptyList();
    }
}
