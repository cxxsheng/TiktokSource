package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337480D4t extends FrameLayout implements InterfaceC339800DDr {
    public String a;
    public Float b;
    public int c;
    public Function0<Unit> d;

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    public final void setOnClickCallBack(Function0<Unit> function0) {
        this.d = function0;
    }

    public final void setTextSize(Float f) {
        this.b = f;
    }

    public final void setTextStyle(int i) {
        this.c = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C337480D4t(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0df7, this, true);
        } else {
            C2162908Sq.LIZ(context, R.layout.__res_0x7f0d0df7, this, true);
        }
    }

    public final void LIZ(TextView textView) {
        float fFloatValue;
        Float f = this.b;
        if (f != null) {
            textView.setTextSize(f.floatValue());
        }
        Integer numValueOf = Integer.valueOf(this.c);
        if (numValueOf.intValue() >= 0) {
            C337470D4s.LJFF(textView, textView.getPaint(), numValueOf.intValue());
        }
        float f2 = C0D55.LIZ;
        Float f3 = this.b;
        if (f3 != null) {
            fFloatValue = f3.floatValue();
        } else {
            fFloatValue = 13.0f;
        }
        C0D55.LIZJ(textView, 2, fFloatValue);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.v.InFlowRankLayout", "com_bytedance_android_shopping_inflow_view_InFlowRankLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
