package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.list.UIList;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ebe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2288831Ebe<T extends UIList> extends RecyclerView {
    public WeakReference<LynxContext> a;
    public WeakReference<T> b;

    public final WeakReference<LynxContext> getMWeakContext() {
        return this.a;
    }

    public final WeakReference<T> getMWeakLynxUI() {
        return this.b;
    }

    public final void setMWeakContext(WeakReference<LynxContext> weakReference) {
        this.a = weakReference;
    }

    public final void setMWeakLynxUI(WeakReference<T> weakReference) {
        this.b = weakReference;
    }

    public final void detectNestedScroll(boolean z) {
        WeakReference<LynxContext> weakReference = this.a;
        if (weakReference != null && this.b != null) {
            T t2 = null;
            LynxContext lynxContext = weakReference.get();
            WeakReference<T> weakReference2 = this.b;
            if (weakReference2 != null) {
                t2 = weakReference2.get();
            }
            if (z && lynxContext != null && t2 != null) {
                lynxContext.onGestureRecognized(t2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.ba.BaseLynxListRecyclerview", "com_ss_android_ugc_aweme_xsearch_base_BaseLynxListRecyclerview_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2288831Ebe(Context context, T ui) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ui, "ui");
        if (context instanceof LynxContext) {
            this.a = new WeakReference<>(context);
            this.b = new WeakReference<>(ui);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View child, Rect rect, boolean z) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(rect, "rect");
        WeakReference<LynxContext> weakReference = this.a;
        if (weakReference != null) {
            Intrinsics.checkNotNull(weakReference);
            if (weakReference.get() != null) {
                WeakReference<LynxContext> weakReference2 = this.a;
                Intrinsics.checkNotNull(weakReference2);
                LynxContext lynxContext = weakReference2.get();
                Intrinsics.checkNotNull(lynxContext);
                if (lynxContext.getUIBody() != null) {
                    WeakReference<LynxContext> weakReference3 = this.a;
                    Intrinsics.checkNotNull(weakReference3);
                    LynxContext lynxContext2 = weakReference3.get();
                    Intrinsics.checkNotNull(lynxContext2);
                    if (lynxContext2.getUIBody().enableNewAccessibility()) {
                        return super.requestChildRectangleOnScreen(child, rect, false);
                    }
                }
            }
        }
        return super.requestChildRectangleOnScreen(child, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2);
        detectNestedScroll(zDispatchNestedPreScroll);
        return zDispatchNestedPreScroll;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
        detectNestedScroll(zDispatchNestedPreScroll);
        return zDispatchNestedPreScroll;
    }
}
