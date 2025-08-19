package X;

import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294510BZm extends FrameLayout {
    public Map<Integer, View> a;
    public IBaseUser b;
    public boolean c;
    public boolean d;
    public final String e;
    public CompositeDisposable f;
    public View.OnClickListener g;

    public final CompositeDisposable getCompositeDisposable() {
        return this.f;
    }

    public final boolean getHasAnim() {
        return this.c;
    }

    public final IBaseUser getUser() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.clear();
    }

    public final void LIZIZ() {
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        duration.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 28));
        duration.setInterpolator(new C1604450rkG(0.0f, 0.0f, 0.58f, 1.0f));
        duration.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ImageView imageView = (ImageView) LIZ(R.id.b3b);
        String str = this.e;
        if (!TextUtils.isEmpty(str) && ImageUtil.LIZIZ(imageView.getContext())) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
            c1615680s2NLJIIJJI.LJII(str);
            c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
            c1615680s2NLJIIJJI.LJIIIIZZ(R.color.transparent);
            c1615680s2NLJIIJJI.LJIIZILJ = true;
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, null, false);
            c1615680s2NLJIIJJI.LJFF(imageView);
        }
    }

    public final void setHasAnim(boolean z) {
        this.c = z;
    }

    public final void setLoading(boolean z) {
        this.d = z;
    }

    public final void setUser(IBaseUser iBaseUser) {
        this.b = iBaseUser;
    }

    public final void setAcceptClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.f = compositeDisposable;
    }

    public final void setCloseListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.close), listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C294510BZm(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.e = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/interact_alert_bg.webp";
        this.f = new CompositeDisposable();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d4269, this);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.ui.InteractAudienceAlertWindow", "com_bytedance_android_live_liveinteract_interact_audience_ui_InteractAudienceAlertWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(int i) {
        if (getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        int i2 = ((FrameLayout.LayoutParams) layoutParams).bottomMargin;
        ValueAnimator duration = ValueAnimator.ofInt(i2, i2 + i).setDuration(300L);
        duration.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 29));
        duration.setInterpolator(new C1604450rkG(0.25f, 0.1f, 0.25f, 0.1f));
        duration.start();
    }
}
