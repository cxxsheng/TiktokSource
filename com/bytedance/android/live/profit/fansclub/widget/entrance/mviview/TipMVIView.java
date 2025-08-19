package com.bytedance.android.live.profit.fansclub.widget.entrance.mviview;

import X.AbstractC21084817Wh;
import X.AbstractC21106817bz;
import X.C15OF;
import X.C1637050saq;
import X.C17YF;
import X.C17YK;
import X.C17Z5;
import X.C17ZI;
import X.C21068617Qb;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC1479650oUy;
import X.InterfaceC21117017dd;
import Y.AConsumerS128S0100000_41;
import Y.AUListenerS213S0100000_29;
import Y.AUListenerS226S0100000_43;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class TipMVIView extends AbstractC21106817bz<C17ZI, C17Z5, AbstractC21084817Wh> {
    public static final float LJIILJJIL = UtilityKotlinExtentionsKt.LJIIIZ(131);
    public static final float LJIILL = UtilityKotlinExtentionsKt.LJIIIZ(BalanceExecutionNormalLow.ID);
    public final Context LJII;
    public final ViewGroup LJIIIIZZ;
    public final CompositeDisposable LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public Disposable LJIILIIL;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        this.LJIIIZ.clear();
    }

    public final ViewGroup LJIILL() {
        Object value = this.LJIIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final TextView LJIILLIIL() {
        Object value = this.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LJII), R.layout.__res_0x7f0d41cc, this.LJIIIIZZ, true);
        UtilityKotlinExtentionsKt.LJIJI(this.LJIIIIZZ);
    }

    public static float LJIIZILJ() {
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return LJIILJJIL;
        }
        if (!entranceDataSourceLIZ.LJIL()) {
            return LJIILJJIL;
        }
        if (!entranceDataSourceLIZ.LJJI() && !(true ^ entranceDataSourceLIZ.LJIILL())) {
            return LJIILL;
        }
        return LJIILJJIL;
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<C17ZI> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(12);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof C17YK) {
            ALogger.w("FansClubTipMVIView", "ShowTipEffect");
            Disposable disposable = this.LJIILIIL;
            if (disposable != null) {
                disposable.dispose();
            }
            C17YK c17yk = (C17YK) e;
            LJIILJJIL(new C17YF(true, c17yk.LIZ));
            Observable<Long> observableTimer = Observable.timer(c17yk.LIZIZ, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            Disposable disposableSubscribe = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS516S0200000_43(this, e, 15), 5));
            RxUtilKt.LIZIZ(disposableSubscribe, this.LJIIIZ);
            this.LJIILIIL = disposableSubscribe;
            return true;
        }
        return false;
    }

    public TipMVIView(Context context, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJII = context;
        this.LJIIIIZZ = containerView;
        this.LJIIIZ = new CompositeDisposable();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 30));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 31));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 32));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        char c;
        C17Z5 state = (C17Z5) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        ReadOnlyProperty readOnlyProperty = state.LIZ;
        KProperty<?>[] kPropertyArr = C17Z5.LIZJ;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) readOnlyProperty.getValue(state, kPropertyArr[0]);
        Object objLIZ = c21111217ch.LIZJ.LIZ(interfaceC21117017dd);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd);
            boolean zBooleanValue = ((Boolean) objLIZ).booleanValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show=");
            sb.append(zBooleanValue);
            ALogger.i("FansClubTipMVIView", StringBuilderCache.release(sb));
            if (zBooleanValue) {
                UtilityKotlinExtentionsKt.LJIL(this.LJIIIIZZ);
                AnimatorSet animatorSet = new AnimatorSet();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setStartDelay(200L);
                valueAnimatorOfFloat.setDuration(150L);
                valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.56f, 0.46f, 1.0f));
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 8));
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, LJIIZILJ());
                valueAnimatorOfFloat2.setDuration(250L);
                valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f));
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS226S0100000_43(this, 3));
                animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                AnimatorSet animatorSetLIZJ = C15OF.LIZJ(LJIILLIIL(), 1.0f, 1.2f);
                animatorSetLIZJ.setStartDelay(150L);
                animatorSetLIZJ.setDuration(150L);
                animatorSetLIZJ.setInterpolator(PathInterpolatorCompat.create(0.29f, 0.22f, 0.21f, 1.51f));
                AnimatorSet animatorSetLIZJ2 = C15OF.LIZJ(LJIILLIIL(), 1.2f, 1.0f);
                animatorSetLIZJ2.setDuration(200L);
                animatorSetLIZJ2.setInterpolator(PathInterpolatorCompat.create(0.29f, 0.22f, 0.21f, 1.51f));
                animatorSet.playSequentially(animatorSetLIZJ, animatorSetLIZJ2);
                C15OF.LIZIZ(animatorSet, AFLambdaS402S0000000_43.get$arr$(25));
                animatorSet.start();
                c = 1;
            } else {
                AnimatorSet animatorSet2 = new AnimatorSet();
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat3.setDuration(150L);
                valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.56f, 0.46f, 1.0f));
                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS213S0100000_29(this, 7));
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(LJIIZILJ(), 0.0f);
                valueAnimatorOfFloat4.setDuration(250L);
                valueAnimatorOfFloat4.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.68f, 0.06f));
                valueAnimatorOfFloat4.addUpdateListener(new AUListenerS226S0100000_43(this, 2));
                c = 1;
                animatorSet2.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                C15OF.LIZIZ(animatorSet2, new ALambdaS927S0100000_43(this, 125));
                animatorSet2.start();
            }
        } else {
            c = 1;
        }
        InterfaceC21117017dd interfaceC21117017dd2 = (InterfaceC21117017dd) state.LIZIZ.getValue(state, kPropertyArr[c]);
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(interfaceC21117017dd2);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd2);
            C1637050saq c1637050saq = (C1637050saq) objLIZ2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tip=");
            sb2.append(c1637050saq);
            ALogger.i("FansClubTipMVIView", StringBuilderCache.release(sb2));
            Object value = this.LJIIJJI.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setText(c1637050saq.LIZ);
            LJIILLIIL().setText(c1637050saq.LIZIZ);
        }
    }
}
