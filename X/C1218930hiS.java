package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hiS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218930hiS extends LinearLayout {
    public final ConstraintLayout a;
    public final EditText b;
    public final ImageView c;
    public final C1D2S d;
    public final C1218940hiT e;

    public final ImageView getBubbleArrow() {
        return this.c;
    }

    public final C1D2S getController() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        if (lifecycleOwner == null) {
            return;
        }
        KeyboardUtils.LIZ(lifecycleOwner, this.b, this.e);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.b.setOnFocusChangeListener(onFocusChangeListener);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, onClickListener);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.notebubble.NoteBubbleInputView", "com_ss_android_ugc_aweme_familiar_notebubble_NoteBubbleInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0hiT] */
    public C1218930hiS(Context context, C1D2H c1d2h, C1D2J c1d2j, C1D2L c1d2l) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout.inflate(context, R.layout.__res_0x7f0d270c, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f0402db, R.attr.__res_0x7f0402dc, R.attr.__res_0x7f0402dd, R.attr.__res_0x7f0402de, R.attr.__res_0x7f0402df, R.attr.__res_0x7f0402e0, R.attr.__res_0x7f0402e1, R.attr.__res_0x7f0402e2, R.attr.__res_0x7f0402e4, R.attr.__res_0x7f0402e5, R.attr.__res_0x7f0402e6, R.attr.__res_0x7f0402e7, R.attr.__res_0x7f0402e8, R.attr.__res_0x7f0402ed, R.attr.__res_0x7f040946});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f0408e3, R.attr.__res_0x7f040924, R.attr.__res_0x7f040925, R.attr.__res_0x7f040c5b, R.attr.__res_0x7f040c5c});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f0402ef, R.attr.__res_0x7f04064e, R.attr.__res_0x7f040652, R.attr.__res_0x7f040715, R.attr.__res_0x7f0408d8});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes3, "obtainStyledAttributes(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wav);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mol);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cq__res_0x7f0a1643);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.a = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1ti_res_0x7f0ab4d3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.b = editText;
        this.d = new C1D2S(context, this, c1d2h, c1d2j, c1d2l, typedArrayObtainStyledAttributes, typedArrayObtainStyledAttributes2, typedArrayObtainStyledAttributes3, editText, (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, imageView);
        typedArrayObtainStyledAttributes.recycle();
        typedArrayObtainStyledAttributes3.recycle();
        this.e = new C0XDY() { // from class: X.0hiT
            public Boolean LIZ;

            @Override // X.C0XDY
            public final void onHide() {
                if (Intrinsics.areEqual(this.LIZ, Boolean.TRUE)) {
                    this.LIZIZ.d.LJI.LJIIIIZZ.invoke();
                }
                this.LIZ = Boolean.FALSE;
            }

            @Override // X.C0XDY
            public final void onShow() {
                Boolean bool = this.LIZ;
                Boolean bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(bool, bool2)) {
                    this.LIZIZ.d.LJI.LJII.invoke();
                }
                this.LIZ = bool2;
            }
        };
    }
}
