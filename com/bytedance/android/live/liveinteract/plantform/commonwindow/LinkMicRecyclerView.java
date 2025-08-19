package com.bytedance.android.live.liveinteract.plantform.commonwindow;

import X.C0XNL;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class LinkMicRecyclerView extends RecyclerView {
    public static final /* synthetic */ int e = 0;
    public boolean a;
    public Rect b;
    public int c;
    public final List<Function1<Rect, Unit>> d;

    public final void setNoTouch(boolean z) {
        this.a = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.a) {
            zOnTouchEvent = false;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.pla4.com29.LinkMicRecyclerView", "com_bytedance_android_live_liveinteract_plantform_commonwindow_LinkMicRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        int i = (int) f;
        LJIJJLI(getLeft() + i, getTop() + ((int) getTranslationY()), getRight() + i, getBottom() + ((int) getTranslationY()));
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        int i = (int) f;
        LJIJJLI(getLeft() + ((int) getTranslationX()), getTop() + i, getRight() + ((int) getTranslationX()), getBottom() + i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkMicRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new Rect(0, 0, 0, 0);
        this.d = new ArrayList();
    }

    public final void LJIJJLI(int i, int i2, int i3, int i4) {
        Rect rect = this.b;
        Intrinsics.checkNotNullParameter(rect, "<this>");
        if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4 || (getChildCount() != this.c && getChildCount() != 0)) {
            this.b = new Rect(i, i2, i3, i4);
            this.c = getChildCount();
            List<Function1<Rect, Unit>> list = this.d;
            if (list != null) {
                Iterator<Function1<Rect, Unit>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().invoke(this.b);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        LJIJJLI(getLeft() + ((int) getTranslationX()), getTop() + ((int) getTranslationY()), getRight() + ((int) getTranslationX()), getBottom() + ((int) getTranslationY()));
    }
}
