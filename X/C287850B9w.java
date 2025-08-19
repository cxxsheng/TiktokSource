package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287850B9w extends FrameLayout implements InterfaceC1031370cpw, InterfaceC1552440qON {
    public static final /* synthetic */ int f = 0;
    public BottomSheetBehavior<FrameLayout> a;
    public Function1<? super Boolean, Unit> b;
    public C287830B9u c;
    public boolean d;
    public final C287870B9y e;

    @Override // X.InterfaceC1031370cpw
    public final void LIZIZ(int i, boolean z) {
    }

    @Override // X.InterfaceC1552440qON
    public final void LIZJ() {
        this.d = true;
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.a;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
    }

    @Override // X.InterfaceC1552440qON
    public final void LIZLLL() {
        this.d = false;
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.a;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(5);
        }
    }

    @Override // X.InterfaceC1552440qON
    public final void LIZ() {
        this.d = true;
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.a;
        if (bottomSheetBehavior != null && bottomSheetBehavior.getState() == 5) {
            Function1<? super Boolean, Unit> function1 = this.b;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(this.d));
                return;
            }
            return;
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = this.a;
        if (bottomSheetBehavior2 == null) {
            return;
        }
        bottomSheetBehavior2.setState(5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0B9y] */
    public C287850B9w(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new C287830B9u(0, 0, false, 15);
        this.d = true;
        this.e = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0B9y
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f2) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i) {
                C287850B9w c287850B9w;
                Function1<? super Boolean, Unit> function1;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i == 5 && (function1 = (c287850B9w = this.LIZ).b) != null) {
                    function1.invoke(Boolean.valueOf(c287850B9w.d));
                }
            }
        };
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.bul.vie3.BottomSheetLayout", "com_bytedance_android_ec_core_bullet_views_BottomSheetLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
