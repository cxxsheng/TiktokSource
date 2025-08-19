package X;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WsB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC841000WsB extends ConstraintLayout {
    public static final DuxComponent g = DuxComponent.FORM_ITEMS;
    public boolean a;
    public ArrayList<WeakReference<TextWatcher>> b;
    public float c;
    public float d;
    public boolean e;
    public boolean f;

    public abstract EditText getInterEditText();

    public final boolean getAdaptLargeFont() {
        return this.f;
    }

    public final boolean getLimitLargeFontScale() {
        return this.a;
    }

    public final ArrayList<WeakReference<TextWatcher>> getTextWatchers() {
        return this.b;
    }

    public final void setAdaptLargeFont(boolean z) {
        this.f = z;
    }

    public final void setInScrollView(boolean z) {
        this.e = z;
    }

    public final void setInScrollView1(boolean z) {
        this.e = z;
    }

    public final void setLimitLargeFontScale(boolean z) {
        this.a = z;
    }

    public final void setTextWatchers(ArrayList<WeakReference<TextWatcher>> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.b = arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC841000WsB(Context context) {
        this(context, null, 0, null, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setAdaptLargeFontInternal(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.f = DuxLargeFontHelper.LIZ(g, bool);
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
                CatcherTrace.reportThrowable(e, "c.b.du.forms.AbsDuxForm", "com_bytedance_dux_forms_AbsDuxForm_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.e) {
            float x = ev.getX();
            float y = ev.getY();
            int action = ev.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            super.requestDisallowInterceptTouchEvent(false);
                        }
                    } else {
                        EditText interEditText = getInterEditText();
                        Intrinsics.checkNotNull(interEditText);
                        if ((x > this.d && interEditText.canScrollHorizontally(-1)) || ((x < this.d && interEditText.canScrollHorizontally(1)) || ((y < this.c && interEditText.canScrollVertically(1)) || (y > this.c && interEditText.canScrollVertically(-1))))) {
                            super.requestDisallowInterceptTouchEvent(true);
                        }
                        this.d = x;
                        this.c = y;
                    }
                } else {
                    super.requestDisallowInterceptTouchEvent(false);
                }
            } else {
                this.c = y;
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC841000WsB(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC841000WsB(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC841000WsB(Context context, AttributeSet attributeSet, int i, Boolean bool) {
        this(context, attributeSet, i, bool, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC841000WsB(Context context, AttributeSet attributeSet, int i, Boolean bool, boolean z) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        this.b = new ArrayList<>();
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.f = DuxLargeFontHelper.LIZ(g, bool);
    }
}
