package com.bytedance.android.livesdk.interactivity.publicscreen.ui;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenTopLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class PublicScreenTopLayout extends LinearLayout {
    public final int a;
    public boolean b;
    public int c;

    public final void LIZ() {
        int iLJII = LayoutParamExtensionsKt.LJII(this);
        boolean z = this.b;
        if (!z || this.c <= 0) {
            if (iLJII > 0) {
                LIZIZ(0, iLJII, this.c, z);
                TimonTransmit.android_view_View_postOnAnimation(this, new Runnable() { // from class: X.0WTs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LayoutParamExtensionsKt.LJIILJJIL(0, this.a);
                    }
                });
                return;
            } else if (!z) {
                return;
            }
        }
        int i = this.c;
        if (i <= 0 || iLJII == i) {
            return;
        }
        LIZIZ(i, iLJII, i, z);
        TimonTransmit.android_view_View_postOnAnimation(this, new Runnable() { // from class: X.0WTr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PublicScreenTopLayout publicScreenTopLayout = this.a;
                LayoutParamExtensionsKt.LJIILJJIL(publicScreenTopLayout.c, publicScreenTopLayout);
            }
        });
    }

    public final void setTopMarginWhenShowing(int i) {
        this.c = i;
        LIZ();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ui.PublicScreenTopLayout", "com_bytedance_android_livesdk_interactivity_publicscreen_ui_PublicScreenTopLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicScreenTopLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C1621630sBy.LIZJ(5.0f);
    }

    public static void LIZIZ(int i, int i2, int i3, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newTopMargin:");
        sb.append(i);
        sb.append(", children showing:");
        sb.append(z);
        sb.append(", topMarginWhenShowing:");
        sb.append(i3);
        sb.append(", oldTopMargin:");
        sb.append(i2);
        ALogger.i("PublicScreenTopLayout", StringBuilderCache.release(sb));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = this.a;
        if (i4 < i5 && i2 > i5) {
            this.b = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has showing children, old h:");
            sb.append(i4);
            sb.append(", new h:");
            sb.append(i2);
            sb.append(' ');
            ALogger.i("PublicScreenTopLayout", StringBuilderCache.release(sb));
            LIZ();
            return;
        }
        if (i4 <= i5 || i2 >= i5) {
            return;
        }
        this.b = false;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("children all dismiss, old h:");
        sb2.append(i4);
        sb2.append(", new h:");
        sb2.append(i2);
        sb2.append(' ');
        ALogger.i("PublicScreenTopLayout", StringBuilderCache.release(sb2));
        LIZ();
    }
}
