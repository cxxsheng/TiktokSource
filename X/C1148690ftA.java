package X;

import Y.ACListenerS42S0100000_4;
import Y.AObjectS163S0100000_25;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.guide.viewmodel.CommentGiftGuideViewModel;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ftA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148690ftA extends AbstractC281020At7 implements InterfaceC1429805bx {
    public Map<Integer, View> a;
    public final LifecycleRegistry b;
    public final CommentGiftGuideViewModel c;
    public Animator d;
    public Disposable e;
    public boolean f;
    public long g;
    public boolean h;

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.b;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.markState(Lifecycle.State.STARTED);
        this.c.a.observe(this, new AObjectS163S0100000_25(this, 3));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.markState(Lifecycle.State.DESTROYED);
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        C1148720ftD value = this.c.a.getValue();
        if (value != null && value.LIZ) {
            LJ("user_pack_up");
        }
        this.c.a.removeObservers(this);
    }

    @Override // X.AbstractC281020At7
    public final void LIZIZ(Runnable runnable) {
        this.c.b = runnable;
    }

    @Override // X.AbstractC281020At7
    public final void LIZ(String str) {
        if (this.f && str != null) {
            this.c.Yk1(str);
        }
    }

    @Override // X.AbstractC281020At7
    public void setGuideEnable(boolean z) {
        this.f = z;
        if (!z) {
            Disposable disposable = this.e;
            if (disposable != null) {
                disposable.dispose();
            }
            LJ("unmatched");
        }
    }

    public final View LIZLLL(int i) {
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

    @Override // X.AbstractC281020At7, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.gu.v.CommentGiftGuideView", "com_bytedance_android_livesdk_gift_guide_view_CommentGiftGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1148690ftA(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.c = (CommentGiftGuideViewModel) ViewModelProviders.of((FragmentActivity) context).get(CommentGiftGuideViewModel.class);
        this.f = true;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d38e5, this);
        this.b = new LifecycleRegistry(this);
        this.b.markState(Lifecycle.State.CREATED);
        View viewLIZLLL = LIZLLL(R.id.j0q);
        if (viewLIZLLL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZLLL, new ACListenerS42S0100000_4(this, 28));
        }
    }

    public final void LJ(String str) {
        long j;
        Object objValueOf;
        if (!this.h) {
            return;
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = false;
        Animator animator = this.d;
        if (animator != null && animator.isRunning()) {
            animator.removeAllListeners();
            animator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationX", 0.0f, getWidth());
        this.d = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.4f, 0.8f, 0.74f, 1.0f));
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new C040M() { // from class: X.0ftC
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z);
                    View viewLIZLLL = this.a.LIZLLL(R.id.d_q_res_0x7f0a2034);
                    if (viewLIZLLL != null) {
                        viewLIZLLL.setVisibility(4);
                    }
                }
            });
            objectAnimatorOfFloat.start();
        }
        C1148720ftD value = this.c.a.getValue();
        if (value != null) {
            value.LIZ = false;
        }
        HashMap map = new HashMap();
        C1148720ftD value2 = this.c.a.getValue();
        if (value2 != null) {
            j = value2.LJI;
        } else {
            j = 0;
        }
        map.put("gift_id", String.valueOf(j));
        C1148720ftD value3 = this.c.a.getValue();
        if (value3 != null) {
            objValueOf = Integer.valueOf(value3.LJFF);
        } else {
            objValueOf = 0L;
        }
        map.put("gift_price", objValueOf.toString());
        map.put("duration", String.valueOf((System.currentTimeMillis() - this.g) / 1000.0f));
        map.put("end_type", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("gift_guide_end", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
