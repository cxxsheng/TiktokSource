package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.face2face.F2fAvatarTextHelper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qe4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679370Qe4 extends FrameLayout {
    public F2fAvatarTextHelper a;
    public final Lazy b;

    public final F2fAvatarTextHelper getF2fAvatarHelper() {
        return this.a;
    }

    private final TextView getTvHint() {
        return (TextView) this.b.getValue();
    }

    public final void setF2fAvatarHelper(F2fAvatarTextHelper f2fAvatarTextHelper) {
        this.a = f2fAvatarTextHelper;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.ui.F2fUserGroupHeaderView", "com_ss_android_ugc_aweme_face2face_ui_F2fUserGroupHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C679370Qe4(Context context) {
        FragmentActivity fragmentActivity;
        TextView tvHint;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 300));
        View.inflate(context, R.layout.__res_0x7f0d12fd, this);
        Context context2 = getContext();
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null && this.a == null && (tvHint = getTvHint()) != null) {
            this.a = new F2fAvatarTextHelper(fragmentActivity, tvHint, fragmentActivity);
        }
        if (!(!SimpleLocationHelper.Companion.isLocationEnabled())) {
            F2fAvatarTextHelper f2fAvatarTextHelper = this.a;
            if (f2fAvatarTextHelper != null) {
                f2fAvatarTextHelper.i = "";
            }
            F2fAvatarTextHelper f2fAvatarTextHelper2 = this.a;
            if (f2fAvatarTextHelper2 != null) {
                f2fAvatarTextHelper2.LIZ();
                return;
            }
            return;
        }
        F2fAvatarTextHelper f2fAvatarTextHelper3 = this.a;
        if (f2fAvatarTextHelper3 != null) {
            String string = getContext().getString(R.string.__res_0x7f1133a4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            f2fAvatarTextHelper3.i = string;
        }
        F2fAvatarTextHelper f2fAvatarTextHelper4 = this.a;
        if (f2fAvatarTextHelper4 == null) {
            return;
        }
        f2fAvatarTextHelper4.LIZ();
    }
}
