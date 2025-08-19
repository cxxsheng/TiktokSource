package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651330PZw extends ConstraintLayout implements InterfaceC1429805bx {
    public final C652020Pb3 a;
    public final InterfaceC651310PZu b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final LifecycleRegistry l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f1955m;

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.l;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    public final TextView getCurPlayTime() {
        return (TextView) this.d.getValue();
    }

    public final TextView getCutMusicTv() {
        return (TextView) this.g.getValue();
    }

    public final ConstraintLayout getCutSongContainer() {
        return (ConstraintLayout) this.e.getValue();
    }

    public final View getCutSongImg() {
        return (View) this.f.getValue();
    }

    public final View getDivider2() {
        return (View) this.c.getValue();
    }

    public final Button getGoKtvDialog() {
        return (Button) this.k.getValue();
    }

    public final ConstraintLayout getPauseRestartContainer() {
        return (ConstraintLayout) this.h.getValue();
    }

    public final View getPauseRestartImg() {
        return (View) this.i.getValue();
    }

    public final TextView getPauseRestartTv() {
        return (TextView) this.j.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.l.setCurrentState(Lifecycle.State.STARTED);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.l.setCurrentState(Lifecycle.State.DESTROYED);
        InterfaceC651340PZx interfaceC651340PZx = this.a.LJII;
        if (interfaceC651340PZx != null) {
            interfaceC651340PZx.onClear();
        }
        this.f1955m.clear();
    }

    public final void E1() {
        InterfaceC651310PZu interfaceC651310PZu = this.b;
        if (interfaceC651310PZu != null && interfaceC651310PZu.LJIIIIZZ()) {
            TextView pauseRestartTv = getPauseRestartTv();
            if (pauseRestartTv != null) {
                pauseRestartTv.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f13));
            }
            View pauseRestartImg = getPauseRestartImg();
            if (pauseRestartImg != null) {
                pauseRestartImg.setSelected(false);
                return;
            }
            return;
        }
        TextView pauseRestartTv2 = getPauseRestartTv();
        if (pauseRestartTv2 != null) {
            pauseRestartTv2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f12));
        }
        View pauseRestartImg2 = getPauseRestartImg();
        if (pauseRestartImg2 == null) {
            return;
        }
        pauseRestartImg2.setSelected(true);
    }

    public final void D1() {
        long jLJIILL;
        InterfaceC651310PZu interfaceC651310PZu = this.b;
        long jLIZIZ = 0;
        if (interfaceC651310PZu != null) {
            jLJIILL = interfaceC651310PZu.LJIILL();
        } else {
            jLJIILL = 0;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("mm:ss", Locale.US);
        InterfaceC651310PZu interfaceC651310PZu2 = this.b;
        if (interfaceC651310PZu2 != null) {
            jLIZIZ = interfaceC651310PZu2.LIZIZ();
        }
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119f1b, simpleDateFormat.format(Long.valueOf(jLJIILL)), simpleDateFormat.format(Long.valueOf(jLIZIZ)));
        SpannableString spannableString = new SpannableString(strLJJIIJ);
        Intrinsics.checkNotNull(strLJJIIJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(KtvOrderSongThemeManager.LIZ(KtvOrderSongThemeManager.LJJI)), 0, StringsKt__StringsKt.indexOf$default((CharSequence) strLJJIIJ, "/", 0, false, 6, (Object) null), 34);
        TextView curPlayTime = getCurPlayTime();
        if (curPlayTime != null) {
            curPlayTime.setText(spannableString);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.tun.tuningmusiccontrol.v.TuningMusicControlContainer", "com_bytedance_android_live_ktv_common_tuningpanel_tuningmusiccontrol_view_TuningMusicControlContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C651330PZw(C652020Pb3 config, Context context) throws Throwable {
        Disposable disposableLJII;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = config;
        InterfaceC651310PZu interfaceC651310PZu = config.LJIIJJI;
        this.b = interfaceC651310PZu;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 124));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 120));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 122));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 123));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, BuildConfig.VERSION_CODE));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 126));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, NitaOptAB.OPEN_ALL));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 128));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 125));
        this.l = new LifecycleRegistry(this);
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f1955m = compositeDisposable;
        this.l.setCurrentState(Lifecycle.State.CREATED);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3dbe, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -2));
        setPadding(C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(15.0f));
        InterfaceC651340PZx interfaceC651340PZx = config.LJII;
        if (interfaceC651340PZx != null) {
            interfaceC651340PZx.LIZ(this);
        } else {
            TextView curPlayTime = getCurPlayTime();
            if (curPlayTime != null) {
                curPlayTime.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B2B2B2"));
            }
            View pauseRestartImg = getPauseRestartImg();
            if (pauseRestartImg != null) {
                KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJJIFFI, pauseRestartImg);
            }
            ConstraintLayout cutSongContainer = getCutSongContainer();
            if (cutSongContainer != null) {
                cutSongContainer.setVisibility(0);
            }
            ConstraintLayout pauseRestartContainer = getPauseRestartContainer();
            if (pauseRestartContainer != null) {
                pauseRestartContainer.setVisibility(0);
            }
        }
        InterfaceC651340PZx interfaceC651340PZx2 = config.LJII;
        if (interfaceC651340PZx2 != null) {
            interfaceC651340PZx2.LIZIZ(this);
            return;
        }
        if (interfaceC651310PZu != null) {
            interfaceC651310PZu.LJIILIIL();
        }
        E1();
        if (interfaceC651310PZu != null) {
            interfaceC651310PZu.LJIIIZ(this, new AObjectS153S0100000_15(this, 31));
        }
        ConstraintLayout cutSongContainer2 = getCutSongContainer();
        if (cutSongContainer2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cutSongContainer2, new ACListenerS41S0100000_3(this, 42));
        }
        ConstraintLayout pauseRestartContainer2 = getPauseRestartContainer();
        if (pauseRestartContainer2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(pauseRestartContainer2, new ViewOnClickListenerC1235404lh(new ALambdaS899S0100000_15(this, 102), AFLambdaS369S0000000_15.get$arr$(43)));
        }
        Button goKtvDialog = getGoKtvDialog();
        if (goKtvDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(goKtvDialog, new ACListenerS41S0100000_3(this, 43));
        }
        D1();
        if (interfaceC651310PZu == null || (disposableLJII = interfaceC651310PZu.LJII(new AConsumerS102S0100000_15(this, 63))) == null) {
            return;
        }
        RxUtilKt.LIZIZ(disposableLJII, compositeDisposable);
    }
}
