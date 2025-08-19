package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ui.AsyncImageView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885650z3o extends FrameLayout {
    public FrameLayout a;
    public AsyncImageView b;
    public DuxTextView c;
    public DuxTextView d;
    public Function0<Unit> e;
    public Function0<Unit> f;
    public final GestureDetector g;

    public final void setActionTextColor(int i) {
        DuxTextView duxTextView = this.d;
        if (duxTextView != null) {
            duxTextView.setTextColor(i);
        }
    }

    public final void setOnFlingDownListener(Function0<Unit> onFlingDown) {
        Intrinsics.checkNotNullParameter(onFlingDown, "onFlingDown");
        this.e = onFlingDown;
    }

    public final void setOnTouchOutsideListener(Function0<Unit> onTouchOutside) {
        Intrinsics.checkNotNullParameter(onTouchOutside, "onTouchOutside");
        this.f = onTouchOutside;
    }

    public final void setActionClickListener(Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        DuxTextView duxTextView = this.d;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(onClick, 3157));
        }
    }

    public final void setActionText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        DuxTextView duxTextView = this.d;
        if (duxTextView != null) {
            duxTextView.setText(text);
            C1900440zRf.LJIIIIZZ(duxTextView, !TextUtils.isEmpty(text));
        }
    }

    public final void setImage(int i) {
        AsyncImageView asyncImageView = this.b;
        if (asyncImageView != null) {
            asyncImageView.setActualImageResource(i);
        }
        AsyncImageView asyncImageView2 = this.b;
        if (asyncImageView2 != null) {
            C1900440zRf.LJII(asyncImageView2);
        }
        FrameLayout frameLayout = this.a;
        if (frameLayout != null) {
            C1900440zRf.LJII(frameLayout);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1885650z3o(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0z3p
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Function0<Unit> function0;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (f2 > 0.0f && (function0 = this.a.e) != null) {
                    function0.invoke();
                    return true;
                }
                return true;
            }
        });
        FrameLayout.inflate(context, R.layout.__res_0x7f0d43ef, this);
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3q1_res_0x7f0ac10b);
        this.b = (AsyncImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3qz_res_0x7f0ac109);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3q3_res_0x7f0ac10d);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3q2_res_0x7f0ac10c);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2 = true;
        if (motionEvent != null && motionEvent.getAction() == 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Function0<Unit> function0 = this.f;
            if (function0 != null) {
                function0.invoke();
            }
            z2 = false;
        } else {
            try {
                GestureDetector gestureDetector = this.g;
                Intrinsics.checkNotNull(motionEvent);
                gestureDetector.onTouchEvent(motionEvent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.vip.v.com342", "com_ss_android_ugc_aweme_miniluna_vip_view_CommonSnackBarView__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min4.vip.v.com342", "com_ss_android_ugc_aweme_miniluna_vip_view_CommonSnackBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
