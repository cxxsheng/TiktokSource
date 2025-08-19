package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04mO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1239704mO extends FrameLayout {
    public final Lazy a;
    public String b;
    public Function1<? super String, Unit> c;

    public final Function1<String, Unit> getOnCellClick() {
        return this.c;
    }

    public final TextView getTvNumber() {
        return (TextView) this.a.getValue();
    }

    public final void setOnCellClick(Function1<? super String, Unit> function1) {
        this.c = function1;
    }

    public final void setPassword(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        this.b = word;
        TextView tvNumber = getTvNumber();
        if (tvNumber != null) {
            tvNumber.setText(word);
        }
        C05AE.LIZ(this, word);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1239704mO(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 280));
        this.b = "";
        View.inflate(context, R.layout.__res_0x7f0d1312, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 2554));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fac1.gr.ui.F2fGroupCommandInputCharView", "com_ss_android_ugc_aweme_im_face2face_group_ui_F2fGroupCommandInputCharView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
