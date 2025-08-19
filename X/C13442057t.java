package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.057t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13442057t extends FrameLayout {
    public final Lazy a;
    public final Lazy b;

    public final View getRoot() {
        return (View) this.b.getValue();
    }

    public final TextView getTvNumber() {
        return (TextView) this.a.getValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fac1.gr.ui.F2fGroupCommandInputDeleteView", "com_ss_android_ugc_aweme_im_face2face_group_ui_F2fGroupCommandInputDeleteView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13442057t(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 282));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 281));
        View.inflate(context, R.layout.__res_0x7f0d1312, this);
        TextView tvNumber = getTvNumber();
        if (tvNumber != null) {
            tvNumber.setText(context.getString(R.string.__res_0x7f11230c));
        }
        String string = context.getString(R.string.__res_0x7f11230c);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C05AE.LIZ(this, string);
    }
}
