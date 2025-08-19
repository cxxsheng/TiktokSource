package com.bytedance.android.livesdk.announcement.instruction;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ImageDescView extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final int c;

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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.instruction.ImageDescView", "com_bytedance_android_livesdk_announcement_instruction_ImageDescView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDescView(Context ctx, boolean z) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(ctx, 16));
        this.a = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 15));
        this.b = lazy2;
        int iLIZJ = C1621630sBy.LIZJ(16.0f);
        this.c = C1621630sBy.LJJI() - (iLIZJ * 2);
        setPadding(iLIZJ, C1621630sBy.LIZJ(20.0f), iLIZJ, C1621630sBy.LIZJ(16.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
        addView((View) lazy.getValue());
        addView((View) lazy2.getValue());
        if (z) {
            ((TextView) lazy.getValue()).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061ebd));
        } else {
            ((TextView) lazy.getValue()).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061eb1));
        }
    }
}
