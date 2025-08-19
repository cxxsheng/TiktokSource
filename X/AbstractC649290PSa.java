package X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.MusicOperateType;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.KtvCommonStackAvatarView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC649290PSa extends FrameLayout implements InterfaceC1429805bx {
    public final InterfaceC649350PSg a;
    public ConstraintLayout b;
    public ConstraintLayout c;
    public HSImageView d;
    public TextView e;
    public ConstraintLayout f;
    public TextView g;
    public FrameLayout h;
    public ConstraintLayout i;
    public LinearLayout j;
    public TextView k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f1946m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    public abstract void LIZIZ();

    public abstract void LIZLLL();

    public abstract void LJ(boolean z);

    public int getLayoutId() {
        return R.layout.__res_0x7f0d3d6b;
    }

    public final TextView getBusinessSwitch() {
        return this.k;
    }

    public final ConstraintLayout getMusicContentContainer() {
        return this.f;
    }

    public final ConstraintLayout getMusicCoverContainer() {
        return this.c;
    }

    public final HSImageView getMusicCoverIv() {
        return this.d;
    }

    public final ConstraintLayout getMusicInfoArea() {
        return this.b;
    }

    public final TextView getMusicNameTv() {
        return this.g;
    }

    public final ConstraintLayout getMusicOperateArea() {
        return this.i;
    }

    public final LinearLayout getMusicOperateContainer() {
        return this.j;
    }

    public final TextView getMusicTimeTv() {
        return this.e;
    }

    public final InterfaceC649350PSg getOuterInjectCallback() {
        return this.a;
    }

    public final FrameLayout getUserInfoContainer() {
        return this.h;
    }

    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return getLifecycleRegistry();
    }

    private final LifecycleRegistry getLifecycleRegistry() {
        return (LifecycleRegistry) this.n.getValue();
    }

    public final CompositeDisposable getCompositeDisposable() {
        return (CompositeDisposable) this.o.getValue();
    }

    public final C1068303zq getKtvCommonSingleAvatarView() {
        return (C1068303zq) this.l.getValue();
    }

    public final KtvCommonStackAvatarView getKtvCommonStackAvatarView() {
        return (KtvCommonStackAvatarView) this.f1946m.getValue();
    }

    public final Map<MusicOperateType, View> getMusicOperateViewMap() {
        return (Map) this.p.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getLifecycleRegistry().setCurrentState(Lifecycle.State.STARTED);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C0PSB c0psb;
        super.onDetachedFromWindow();
        getLifecycleRegistry().setCurrentState(Lifecycle.State.DESTROYED);
        for (KeyEvent.Callback callback : getMusicOperateViewMap().values()) {
            if ((callback instanceof C0PSB) && (c0psb = (C0PSB) callback) != null) {
                c0psb.onRelease();
            }
        }
        getCompositeDisposable().clear();
    }

    public final void setBusinessSwitch(TextView textView) {
        this.k = textView;
    }

    public final void setMusicContentContainer(ConstraintLayout constraintLayout) {
        this.f = constraintLayout;
    }

    public final void setMusicCoverContainer(ConstraintLayout constraintLayout) {
        this.c = constraintLayout;
    }

    public final void setMusicCoverIv(HSImageView hSImageView) {
        this.d = hSImageView;
    }

    public final void setMusicInfoArea(ConstraintLayout constraintLayout) {
        this.b = constraintLayout;
    }

    public final void setMusicNameTv(TextView textView) {
        this.g = textView;
    }

    public final void setMusicOperateArea(ConstraintLayout constraintLayout) {
        this.i = constraintLayout;
    }

    public final void setMusicOperateContainer(LinearLayout linearLayout) {
        this.j = linearLayout;
    }

    public final void setMusicTimeTv(TextView textView) {
        this.e = textView;
    }

    public final void setUserInfoContainer(FrameLayout frameLayout) {
        this.h = frameLayout;
    }

    public final void LJFF(int i) {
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

    public final C0PSB LJI(MusicOperateType musicOperateType) {
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            KeyEvent.Callback childAt = linearLayout.getChildAt(linearLayout.indexOfChild(getMusicOperateViewMap().get(musicOperateType)));
            if (childAt instanceof C0PSB) {
                return (C0PSB) childAt;
            }
            return null;
        }
        return null;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.topcontrolbar.v.KtvCommonTopBarControlContainer", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_topcontrolbar_view_KtvCommonTopBarControlContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(View view, MusicOperateType musicOperateType) {
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, view);
            linearLayout.addView(view);
            getMusicOperateViewMap().put(musicOperateType, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC649290PSa(InterfaceC649350PSg outerInjectCallback, Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(outerInjectCallback, "outerInjectCallback");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = outerInjectCallback;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 22));
        this.f1946m = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(context, 422));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 423));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(176));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(177));
        getLifecycleRegistry().setCurrentState(Lifecycle.State.CREATED);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutId(), this, true);
        this.b = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rsz);
        this.c = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rqu);
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rqz);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ruw);
        this.f = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rqo);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rth);
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0sd_res_0x7f0aae5c);
        this.i = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rtk);
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rtm);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cth);
        LJ(true);
        LIZIZ();
        LIZLLL();
    }
}
