package com.bytedance.android.live.search.impl.search;

import X.C0BBB;
import X.C0BBI;
import X.C0XNL;
import Y.AObjectS146S0100000_6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.search.impl.search.viewmodel.LiveSearchIntermediateViewModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveSearchIntermediateView extends FrameLayout {
    public LiveSearchIntermediateViewModel a;
    public C0BBI b;
    public FragmentManager c;
    public LiveSearchIntermediateFragment d;
    public int e;
    public final AObjectS146S0100000_6 f;
    public C0BBB g;

    public final void LIZ() {
        FragmentManager fragmentManager = this.c;
        FragmentManager fragmentManager2 = null;
        if (fragmentManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentManager");
            fragmentManager = null;
        }
        if (!(fragmentManager.findFragmentByTag("tag_intermediate") instanceof LiveSearchIntermediateFragment)) {
            this.d = new LiveSearchIntermediateFragment();
            FragmentManager fragmentManager3 = this.c;
            if (fragmentManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentManager");
            } else {
                fragmentManager2 = fragmentManager3;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager2.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            LiveSearchIntermediateFragment liveSearchIntermediateFragment = this.d;
            if (liveSearchIntermediateFragment != null) {
                fragmentTransactionBeginTransaction.replace(R.id.w_2_res_0x7f0a97f6, liveSearchIntermediateFragment, "tag_intermediate");
                fragmentTransactionBeginTransaction.show(liveSearchIntermediateFragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
            return;
        }
        FragmentManager fragmentManager4 = this.c;
        if (fragmentManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentManager");
        } else {
            fragmentManager2 = fragmentManager4;
        }
        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager2.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "beginTransaction(...)");
        LiveSearchIntermediateFragment liveSearchIntermediateFragment2 = this.d;
        if (liveSearchIntermediateFragment2 == null) {
            return;
        }
        fragmentTransactionBeginTransaction2.show(liveSearchIntermediateFragment2);
        fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
    }

    public final void setOnDispatchTouchEventListener(C0BBB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        C0BBB c0bbb = this.g;
        if (c0bbb != null) {
            c0bbb.onDispatchTouchEvent(ev);
        }
        return zDispatchTouchEvent;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.sea.im.sea.LiveSearchIntermediateView", "com_bytedance_android_live_search_impl_search_LiveSearchIntermediateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveSearchIntermediateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setVisibility(0);
        this.e = 0;
        this.f = new AObjectS146S0100000_6(this, 63);
    }
}
