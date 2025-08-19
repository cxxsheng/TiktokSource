package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.tetris.layer.LayerLog;
import com.bytedance.android.live.core.tetris.utils.TetrisOptABHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Mn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1637406Mn extends ConstraintLayout {
    public final boolean a;
    public final Set<View> b;
    public final Set<View> c;

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1637406Mn(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        TetrisOptABHelper.INSTANCE.getClass();
        this.a = (TetrisOptABHelper.LIZ & 1) > 0;
        this.b = new HashSet();
        this.c = new HashSet();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        super.addView(view);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.lay1.v.staticlayout.StaticFullScreenViewLayer", "com_bytedance_android_live_core_tetris_layer_view_staticlayout_StaticFullScreenViewLayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, layoutParams);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.a) {
            LayerLog.LIZ.trace("in layer view opt");
            int size = View.MeasureSpec.getSize(i2);
            int size2 = View.MeasureSpec.getSize(i);
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    if (marginLayoutParams.width == -1 && marginLayoutParams.height == -1) {
                        Set<View> set = this.c;
                        Intrinsics.checkNotNull(childAt);
                        ((HashSet) set).add(childAt);
                        marginLayoutParams.width = (size2 - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
                        marginLayoutParams.height = (size - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin;
                        LayerLog.LIZ.trace("on change lp");
                    } else if (((HashSet) this.b).contains(childAt)) {
                        int i4 = marginLayoutParams.width;
                        int i5 = marginLayoutParams.leftMargin;
                        int i6 = marginLayoutParams.rightMargin;
                        if (i4 == (size2 - i5) - i6 && marginLayoutParams.height == (size - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin) {
                            Set<View> set2 = this.c;
                            Intrinsics.checkNotNull(childAt);
                            ((HashSet) set2).add(childAt);
                        } else {
                            marginLayoutParams.width = (size2 - i5) - i6;
                            marginLayoutParams.height = (size - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin;
                            Set<View> set3 = this.c;
                            Intrinsics.checkNotNull(childAt);
                            ((HashSet) set3).add(childAt);
                        }
                    }
                }
            }
            ((HashSet) this.b).clear();
            this.b.addAll(this.c);
            ((HashSet) this.c).clear();
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        super.addView(view, i, i2);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
    }
}
