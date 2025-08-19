package X;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.bytedance.android.live.base.model.message.CombinedText;
import com.bytedance.android.live.base.model.message.ComboInfo;
import com.bytedance.android.live.base.model.message.IDynamicConfig;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rk5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1604340rk5 {
    public final View LIZ;
    public final AbstractC1599830rco LIZIZ;
    public final InterfaceC1604530rkO LIZJ;
    public final AccelerateDecelerateInterpolator LIZLLL;
    public long LJ;
    public final Lazy LJFF;
    public final C1604330rk4 LJI;
    public final C1604370rk8 LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final C1604360rk7 LJIIJ;

    public abstract Function1<AnAnimator, Unit> LIZ();

    public abstract Function1<AnAnimator, Unit> LIZIZ();

    public abstract Function1<AnAnimator, Unit> LIZJ();

    public final void LIZLLL() {
        long maxStayTime;
        LinkedList<C1599860rcr> linkedList;
        INotifyEffectMessage iNotifyEffectMessage;
        ComboInfo comboInfo = this.LIZIZ.getComboInfo();
        if (comboInfo == null) {
            ((ManyAnimator.Controller) this.LJIIIZ.getValue()).LIZJ();
            return;
        }
        C1604350rk6 c1604350rk6 = (C1604350rk6) this.LIZJ;
        c1604350rk6.LIZIZ.getScenePriority();
        InterfaceC1604510rkM interfaceC1604510rkM = c1604350rk6.LIZ;
        long jLongValue = comboInfo.getComboSeq().longValue();
        C1603740rj7 c1603740rj7 = ((C1603750rj8) interfaceC1604510rkM).LIZ.e;
        CombinedText combinedText = null;
        if (c1603740rj7 != null && (linkedList = c1603740rj7.LIZ.get(Long.valueOf(jLongValue))) != null) {
            if (linkedList.isEmpty()) {
                c1603740rj7.LIZ.remove(Long.valueOf(jLongValue));
            } else {
                C1599860rcr c1599860rcrRemoveFirst = linkedList.removeFirst();
                if (c1599860rcrRemoveFirst != null && c1599860rcrRemoveFirst.LIZ() && (iNotifyEffectMessage = c1599860rcrRemoveFirst.LJIJ) != null) {
                    combinedText = iNotifyEffectMessage.getCombinedText();
                }
            }
        }
        IDynamicConfig iDynamicConfig = ((C1604350rk6) this.LIZJ).LIZJ;
        if (iDynamicConfig != null) {
            maxStayTime = iDynamicConfig.getMaxStayTime();
        } else {
            maxStayTime = 0;
        }
        if (combinedText != null && this.LJ < maxStayTime) {
            this.LIZIZ.E1(combinedText, this.LJI);
        } else {
            ((ManyAnimator.Controller) this.LJIIIZ.getValue()).LIZJ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0rk7] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0rk8] */
    public AbstractC1604340rk5(AbstractC1599830rco animView, AbstractC1599830rco comboView, C1604350rk6 comboAnimBridge) {
        Intrinsics.checkNotNullParameter(animView, "animView");
        Intrinsics.checkNotNullParameter(comboView, "comboView");
        Intrinsics.checkNotNullParameter(comboAnimBridge, "comboAnimBridge");
        this.LIZ = animView;
        this.LIZIZ = comboView;
        this.LIZJ = comboAnimBridge;
        this.LIZLLL = new AccelerateDecelerateInterpolator();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 260));
        this.LJI = new C1604330rk4(this);
        this.LJII = new InterfaceC1599790rck() { // from class: X.0rk8
            @Override // X.InterfaceC1599790rck
            public final void LIZ() {
            }

            @Override // X.InterfaceC1599790rck
            public final void LIZIZ() {
                ((ManyAnimator.Controller) this.LIZ.LJIIIIZZ.getValue()).LIZJ();
            }
        };
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 264));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 262));
        this.LJIIJ = new Animator() { // from class: X.0rk7
            @Override // android.animation.Animator
            public final long getDuration() {
                return 0L;
            }

            @Override // android.animation.Animator
            public final long getStartDelay() {
                return 0L;
            }

            @Override // android.animation.Animator
            public final boolean isRunning() {
                return false;
            }

            @Override // android.animation.Animator
            public final Animator setDuration(long j) {
                return this;
            }

            @Override // android.animation.Animator
            public final void setInterpolator(TimeInterpolator timeInterpolator) {
            }

            @Override // android.animation.Animator
            public final void setStartDelay(long j) {
            }

            @Override // android.animation.Animator
            public final void cancel() {
                super.cancel();
                ((ManyAnimator.Controller) this.a.LJFF.getValue()).LIZ();
                ((ManyAnimator.Controller) this.a.LJIIIIZZ.getValue()).LIZ();
                ((ManyAnimator.Controller) this.a.LJIIIZ.getValue()).LIZ();
            }
        };
    }
}
