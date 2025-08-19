package X;

import Y.AConsumerS120S0100000_33;
import Y.AConsumerS283S0200000_32;
import Y.AConsumerS285S0200000_37;
import Y.ARunnableS168S0200000_37;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.ComboEffectAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.ComboIconAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.ComboProgressAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.RoundWaveAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import t.TimonTransmit;

/* renamed from: X.0syy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652010syy extends FrameLayout {
    public static final /* synthetic */ int r = 0;
    public View a;
    public TextView b;
    public View c;
    public AnimatorSet d;
    public int e;
    public long f;
    public long g;
    public int h;
    public AbsPanel i;
    public int j;
    public RoundWaveAnimationView k;
    public ComboEffectAnimationView l;

    /* renamed from: m, reason: collision with root package name */
    public ComboProgressAnimationView f3543m;
    public ComboIconAnimationView n;
    public Disposable o;
    public Disposable p;
    public long q;

    public int getComboCount() {
        return this.h;
    }

    public final boolean LIZ() {
        int i;
        if (!(this.i instanceof C1648220ssr) || ((i = this.j) > 0 && i > this.h)) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.d.removeAllListeners();
            this.d.cancel();
        }
        this.d = null;
        View view = this.a;
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void LJ() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.c;
        if (view != null && (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.c.getLayoutParams();
            layoutParams.topToTop = 0;
            layoutParams.topToBottom = -1;
            layoutParams.bottomToBottom = 0;
            layoutParams.bottomToTop = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
        }
    }

    public final void LIZLLL() {
        this.h = 0;
        LIZIZ();
        setScaleX(1.0f);
        setScaleY(1.0f);
        View view = this.a;
        if (view != null) {
            view.setRotation(0.0f);
        }
        this.q = 0L;
        this.e = 0;
        RoundWaveAnimationView roundWaveAnimationView = this.k;
        if (roundWaveAnimationView != null) {
            Disposable disposable = roundWaveAnimationView.a;
            if (disposable != null) {
                disposable.dispose();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(roundWaveAnimationView);
        }
        ComboIconAnimationView comboIconAnimationView = this.n;
        Long lValueOf = null;
        if (comboIconAnimationView != null) {
            Bitmap bitmap = comboIconAnimationView.d;
            if (bitmap != null) {
                bitmap.recycle();
            }
            comboIconAnimationView.d = null;
            Disposable disposable2 = comboIconAnimationView.b;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Disposable disposable3 = comboIconAnimationView.c;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(comboIconAnimationView);
        }
        ComboEffectAnimationView comboEffectAnimationView = this.l;
        if (comboEffectAnimationView != null) {
            Disposable disposable4 = comboEffectAnimationView.b;
            if (disposable4 != null) {
                disposable4.dispose();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(comboEffectAnimationView);
        }
        ComboProgressAnimationView comboProgressAnimationView = this.f3543m;
        if (comboProgressAnimationView != null) {
            comboProgressAnimationView.b = 0;
            comboProgressAnimationView.f = false;
            comboProgressAnimationView.h = false;
            comboProgressAnimationView.j = false;
            HSImageView hSImageView = comboProgressAnimationView.w;
            if (hSImageView != null) {
                hSImageView.setScaleX(0.0f);
            }
            HSImageView hSImageView2 = comboProgressAnimationView.w;
            if (hSImageView2 != null) {
                hSImageView2.setScaleY(0.0f);
            }
            comboProgressAnimationView.LIZJ();
            comboProgressAnimationView.LIZIZ();
            comboProgressAnimationView.LIZLLL();
            ((LinkedHashMap) comboProgressAnimationView.s).clear();
            ILiteGiftProtocol iLiteGiftProtocol = comboProgressAnimationView.n;
            if (iLiteGiftProtocol != null) {
                lValueOf = Long.valueOf(iLiteGiftProtocol.getId());
            }
            comboProgressAnimationView.LJIILLIIL(lValueOf);
        }
        Disposable disposable5 = this.p;
        if (disposable5 != null && !disposable5.isDisposed()) {
            this.p.dispose();
        }
        Disposable disposable6 = this.o;
        if (disposable6 != null && !disposable6.isDisposed()) {
            this.o.dispose();
        }
    }

    public void setPropId(long j) {
        this.g = j;
    }

    public void setGiftId(long j) {
        this.f = j;
        ComboIconAnimationView comboIconAnimationView = this.n;
        if (comboIconAnimationView != null) {
            comboIconAnimationView.setGiftId(j);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.v.com123.LiveGiftComboViewNew", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_view_combo_LiveGiftComboViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setPanel(AbsPanel absPanel) {
        ComboProgressAnimationView comboProgressAnimationView;
        this.i = absPanel;
        if (absPanel != null) {
            T t2 = absPanel.LJII;
            if (t2 instanceof IProp) {
                this.j = ((IProp) t2).getCount();
            }
            T t3 = absPanel.LJII;
            if ((t3 instanceof IGift) && (comboProgressAnimationView = this.f3543m) != null) {
                comboProgressAnimationView.setGift((ILiteGiftProtocol) t3);
            }
        }
    }

    public C1652010syy(Context context) {
        super(context, null, 0);
        View.inflate(context, R.layout.__res_0x7f0d3811, this);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d8v);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d9q);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d9r);
        this.k = (RoundWaveAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d9m);
        this.l = (ComboEffectAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d9b);
        this.f3543m = (ComboProgressAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d9e);
        this.n = (ComboIconAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d9d);
    }

    public final void LJI(final Runnable runnable) {
        LIZIZ();
        this.d = new AnimatorSet();
        this.d.playTogether(ObjectAnimator.ofFloat(this.a, "rotation", 0.0f, 360.0f));
        this.d.setDuration(2000L);
        TimonTransmit.android_animation_Animator_addListener(this.d, new C040M() { // from class: X.0szS
            public DelegateAnimatorListener _d_p;

            @Override // X.C040M, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                C1652010syy c1652010syy = this.b;
                c1652010syy.e = 0;
                c1652010syy.h = 0;
                ComboEffectAnimationView comboEffectAnimationView = c1652010syy.l;
                if (comboEffectAnimationView != null) {
                    comboEffectAnimationView.LIZ(0);
                }
                C1652010syy c1652010syy2 = this.b;
                ComboIconAnimationView comboIconAnimationView = c1652010syy2.n;
                if (comboIconAnimationView != null) {
                    comboIconAnimationView.LIZJ(c1652010syy2.h);
                }
                C1652010syy c1652010syy3 = this.b;
                ComboProgressAnimationView comboProgressAnimationView = c1652010syy3.f3543m;
                if (comboProgressAnimationView != null) {
                    comboProgressAnimationView.LJII(c1652010syy3.h, 0);
                }
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        this.d.start();
    }

    public final void LJIIIIZZ(Runnable runnable) {
        int i = (((int) (this.q / 1000)) * 3) + 5;
        if (i > 50) {
            Disposable disposable = this.p;
            if (disposable != null && !disposable.isDisposed()) {
                this.p.dispose();
            }
            i = 50;
        }
        int i2 = 1000 / i;
        Disposable disposable2 = this.o;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.o.dispose();
        }
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        observableCompat.getClass();
        this.o = ObservableCompat.LIZ(0L, i2, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS283S0200000_32(this, runnable, 0), new C1655550t4g(), new C1655560t4h());
    }

    public final void LJFF(final Runnable runnable) {
        LIZIZ();
        this.d = new AnimatorSet();
        this.d.playTogether(ObjectAnimator.ofFloat(this.a, "scaleX", 1.0f, 0.95f, 1.0f), ObjectAnimator.ofFloat(this.a, "scaleY", 1.0f, 0.95f, 1.0f), ObjectAnimator.ofFloat(this.b, "scaleX", 1.0f, 0.95f, 1.0f), ObjectAnimator.ofFloat(this.b, "scaleY", 1.0f, 0.95f, 1.0f), ObjectAnimator.ofFloat(this.c, "scaleX", 1.0f, 0.95f, 1.0f), ObjectAnimator.ofFloat(this.c, "scaleY", 1.0f, 0.95f, 1.0f));
        this.d.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(this.d, new C040M() { // from class: X.0ZSi
            public DelegateAnimatorListener _d_p;

            @Override // X.C040M, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        ViewPropertyAnimator duration = this.a.animate().rotation(0.0f).setDuration(150L);
        PathInterpolator pathInterpolator = new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f);
        duration.setInterpolator(pathInterpolator);
        this.d.setInterpolator(pathInterpolator);
        duration.start();
        this.d.start();
    }

    public final void LJII(Runnable runnable, boolean z) {
        if (!z) {
            this.q = 0L;
        }
        Disposable disposable = this.p;
        if (disposable != null && !disposable.isDisposed()) {
            this.p.dispose();
        }
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        observableCompat.getClass();
        this.p = ObservableCompat.LIZ(0L, 1000L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS285S0200000_37(this, runnable, 0), new C1655550t4g(), new C1655560t4h());
    }

    public final void LIZJ(Runnable runnable, boolean z, boolean z2) {
        if (z2) {
            long j = this.g;
            if (j == -1) {
                C1645650soi.LJJIJIL(this.f, true);
            } else {
                C1645650soi.LJJIJIL(j, false);
            }
        }
        if (this.e == 0) {
            return;
        }
        if (!LIZ()) {
            runnable.run();
            this.j = 0;
            C21198317qk.LIZ(R.string.__res_0x7f11a3f3, 0);
            return;
        }
        this.e = 1;
        LJFF(new ARunnableS168S0200000_37(this, runnable, 2));
        if (z) {
            LJII(runnable, false);
            LJIIIIZZ(runnable);
            RoundWaveAnimationView roundWaveAnimationView = this.k;
            if (roundWaveAnimationView != null) {
                roundWaveAnimationView.LIZ();
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                observableCompat.getClass();
                roundWaveAnimationView.a = ObservableCompat.LIZ(0L, 500L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS906S0100000_22(roundWaveAnimationView, 230), 10), new AConsumerS120S0100000_33((Function1) AFLambdaS383S0000000_25.get$arr$(130), 10), new Action() { // from class: X.0t4i
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                    }
                });
            }
        }
    }
}
