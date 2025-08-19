package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.MusicOperateType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PSA, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0PSA extends RelativeLayout implements C0PSB, InterfaceC1429805bx {
    public String a;
    public final LifecycleRegistry b;
    public LinearLayout c;
    public HSImageView d;
    public View e;

    @Override // X.C0PSB
    public void LIZIZ(boolean z) {
    }

    public void onRelease() {
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.b;
    }

    public final HSImageView getMusicOperateIv() {
        return this.d;
    }

    public final LinearLayout getMusicOperateLl() {
        return this.c;
    }

    public final View getRedDot() {
        return this.e;
    }

    public final String getRequestPage() {
        return this.a;
    }

    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.setCurrentState(Lifecycle.State.STARTED);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.setCurrentState(Lifecycle.State.DESTROYED);
    }

    public final void LJIIJ() {
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.setPadding(0, 0, 0, 0);
        }
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void setMusicOperateIv(HSImageView hSImageView) {
        this.d = hSImageView;
    }

    public final void setMusicOperateLl(LinearLayout linearLayout) {
        this.c = linearLayout;
    }

    public final void setRedDot(View view) {
        this.e = view;
    }

    public final void setRequestPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    public void LJII(MusicOperateType musicOperateType) {
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        UtilityKotlinExtentionsKt.LJI(this);
    }

    public void LJ(int i) {
        if (i != 0) {
            if (i != 8) {
                setVisibility(4);
                return;
            } else {
                setVisibility(8);
                return;
            }
        }
        setVisibility(0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.topcontrolbar.v.MusicOperateView", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_topcontrolbar_view_MusicOperateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PSA(MusicOperateType musicOperateType, Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.b = new LifecycleRegistry(this);
        this.b.setCurrentState(Lifecycle.State.CREATED);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = C1621630sBy.LIZJ(42.0f);
            layoutParams.height = C1621630sBy.LIZJ(32.0f);
        } else {
            layoutParams = new ViewGroup.LayoutParams(C1621630sBy.LIZJ(42.0f), C1621630sBy.LIZJ(32.0f));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3d8c, this, true);
        setPadding(C1621630sBy.LIZJ(10.0f), 0, 0, 0);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rto);
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rtn);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.red_dot);
        LJIIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, C05F3.LIZ(500L, new ALambdaS488S0200000_15(this, musicOperateType, 95)));
        LJII(musicOperateType);
    }
}
