package com.bytedance.android.ec.window.base.dynamicview.provider;

import X.C1059903yU;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class CommonViewFactory$typedViewMakers$4 extends FunctionReferenceImpl implements Function1<Context, C1059903yU> {
    public static final CommonViewFactory$typedViewMakers$4 INSTANCE = new CommonViewFactory$typedViewMakers$4();

    public CommonViewFactory$typedViewMakers$4() {
        super(1, C1059903yU.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.03yU] */
    @Override // kotlin.jvm.functions.Function1
    public final C1059903yU invoke(final Context p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new View(p0) { // from class: X.03yU
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(p0);
                Intrinsics.checkNotNullParameter(p0, "context");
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
                        CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.dyn8.im.linear.LinearExpanderView", "com_bytedance_android_ec_window_base_dynamicview_impl_linear_LinearExpanderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }
}
