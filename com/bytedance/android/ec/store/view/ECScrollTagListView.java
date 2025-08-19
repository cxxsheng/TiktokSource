package com.bytedance.android.ec.store.view;

import X.C0XNL;
import X.ViewOnScrollChangeListenerC602950Ne6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.store.view.ECTagListView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECScrollTagListView extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public boolean a;
    public boolean b;
    public ECTagListView c;
    public ECAutoScrollHorizontalScrollView d;
    public long e;
    public final TransmitHandler f;
    public final ViewOnScrollChangeListenerC602950Ne6 g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECScrollTagListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getHasShopNameScrollEnd() {
        return this.a;
    }

    public final void LIZ() {
        ECAutoScrollHorizontalScrollView eCAutoScrollHorizontalScrollView;
        if (getVisibility() == 0 && this.b && this.a && (eCAutoScrollHorizontalScrollView = this.d) != null && !eCAutoScrollHorizontalScrollView.b) {
            int currX = eCAutoScrollHorizontalScrollView.a.getCurrX();
            int iMax = 0;
            if (eCAutoScrollHorizontalScrollView.getChildCount() > 0) {
                View childAt = eCAutoScrollHorizontalScrollView.getChildAt(0);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                iMax = Math.max(0, childAt.getWidth() - ((eCAutoScrollHorizontalScrollView.getWidth() - eCAutoScrollHorizontalScrollView.getPaddingLeft()) - eCAutoScrollHorizontalScrollView.getPaddingRight()));
            }
            int i = iMax - currX;
            if (i > 0) {
                eCAutoScrollHorizontalScrollView.a.startScroll(currX, 0, i, 0, (i * 1000) / eCAutoScrollHorizontalScrollView.d);
                eCAutoScrollHorizontalScrollView.invalidate();
            }
        }
    }

    public final void setHasShopNameScrollEnd(boolean z) {
        this.a = z;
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECScrollTagListView", "com_bytedance_android_ec_store_view_ECScrollTagListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Ne6] */
    public ECScrollTagListView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.e = 2000L;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECScrollTagListView_<init>_mHandle");
        this.f = transmitHandler;
        this.g = new View.OnScrollChangeListener() { // from class: X.0Ne6
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i2, int i3, int i4, int i5) {
                List<View> children;
                C0O21 c0o21;
                ECTagListView eCTagListView = this.LIZ.c;
                if (eCTagListView != null && (children = ViewKt.getChildren(eCTagListView)) != null) {
                    for (View view2 : children) {
                        if ((view2 instanceof C0O21) && (c0o21 = (C0O21) view2) != null) {
                            c0o21.LJ();
                        }
                    }
                }
            }
        };
    }
}
