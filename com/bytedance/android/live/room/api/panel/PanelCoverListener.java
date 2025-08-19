package com.bytedance.android.live.room.api.panel;

import X.C1596670rXi;
import X.InterfaceC1596740rXp;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class PanelCoverListener implements InterfaceC1596740rXp {
    public List<C1596670rXi> LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(44));

    public final int LJFF() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Number) value).intValue();
    }

    public void LJI() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide, listener = ");
        sb.append(getName());
        ALogger.i("PanelCoverListener", StringBuilderCache.release(sb));
        if (LJFF() == 1) {
            ALogger.i("PanelCoverListener", "hide, opt type = 1, GONE");
            View viewLIZIZ = LIZIZ();
            if (viewLIZIZ != null) {
                viewLIZIZ.setVisibility(8);
                return;
            }
            return;
        }
        View viewLIZIZ2 = LIZIZ();
        if (viewLIZIZ2 != null && (viewPropertyAnimatorAnimate = viewLIZIZ2.animate()) != null) {
            if (LJFF() == 2) {
                ALogger.i("PanelCoverListener", "opt type = 2, call withLayer");
                viewPropertyAnimatorAnimate.withLayer();
            }
            ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f);
            if (viewPropertyAnimatorAlpha != null && (duration = viewPropertyAnimatorAlpha.setDuration(200L)) != null && (listener = duration.setListener(new AnimatorListenerAdapter() { // from class: X.0rXk
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("listener = ");
                    sb2.append(this.a.getName());
                    sb2.append(", onAnimationEnd GONE");
                    ALogger.i("PanelCoverListener", StringBuilderCache.release(sb2));
                    View viewLIZIZ3 = this.a.LIZIZ();
                    if (viewLIZIZ3 != null) {
                        viewLIZIZ3.setVisibility(8);
                    }
                }
            })) != null) {
                listener.start();
            }
        }
    }

    public void LJII() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show, listener = ");
        sb.append(getName());
        ALogger.i("PanelCoverListener", StringBuilderCache.release(sb));
        if (LJFF() == 1) {
            ALogger.i("PanelCoverListener", "show, opt type = 1, VISIBLE");
            View viewLIZIZ = LIZIZ();
            if (viewLIZIZ != null) {
                viewLIZIZ.setVisibility(0);
                return;
            }
            return;
        }
        View viewLIZIZ2 = LIZIZ();
        if (viewLIZIZ2 != null && (viewPropertyAnimatorAnimate = viewLIZIZ2.animate()) != null) {
            if (LJFF() == 2) {
                ALogger.i("PanelCoverListener", "opt type = 2, call withLayer");
                viewPropertyAnimatorAnimate.withLayer();
            }
            ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f);
            if (viewPropertyAnimatorAlpha != null && (duration = viewPropertyAnimatorAlpha.setDuration(200L)) != null && (listener = duration.setListener(new AnimatorListenerAdapter() { // from class: X.0rXn
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("listener = ");
                    sb2.append(this.a.getName());
                    sb2.append(", onAnimationStart VISIBLE");
                    ALogger.i("PanelCoverListener", StringBuilderCache.release(sb2));
                    View viewLIZIZ3 = this.a.LIZIZ();
                    if (viewLIZIZ3 != null) {
                        viewLIZIZ3.setVisibility(0);
                    }
                }
            })) != null) {
                listener.start();
            }
        }
    }

    @Override // X.InterfaceC1596740rXp
    public final void LJ(C1596670rXi panelInfo) {
        Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
        if (LIZJ(panelInfo)) {
            if (this.LIZ == null) {
                this.LIZ = new ArrayList();
            }
            List<C1596670rXi> list = this.LIZ;
            if (list != null && ((ArrayList) list).size() == 0) {
                LJI();
            }
            List<C1596670rXi> list2 = this.LIZ;
            if (list2 != null) {
                ((ArrayList) list2).add(panelInfo);
            }
        }
    }

    @Override // X.InterfaceC1596740rXp
    public final void LIZ(RemoveReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getName());
        sb.append(" remove, reason = ");
        sb.append(reason.getReason());
        ALogger.i("PanelCoverListener", StringBuilderCache.release(sb));
        List<C1596670rXi> list = this.LIZ;
        if (list != null && ((ArrayList) list).size() > 0) {
            ALogger.i("PanelCoverListener", "hidePanelInfoList size > 0");
            View viewLIZIZ = LIZIZ();
            if (viewLIZIZ != null) {
                viewLIZIZ.setVisibility(0);
            }
            View viewLIZIZ2 = LIZIZ();
            if (viewLIZIZ2 != null) {
                viewLIZIZ2.setAlpha(1.0f);
            }
        }
        List<C1596670rXi> list2 = this.LIZ;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
    }

    @Override // X.InterfaceC1596740rXp
    public final void LIZLLL(C1596670rXi panelInfo) {
        Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
        List<C1596670rXi> list = this.LIZ;
        if (list != null && !((ArrayList) list).isEmpty()) {
            ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(panelInfo, 69);
            ArrayList arrayList = (ArrayList) list;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((Boolean) aLambdaS916S0100000_32.invoke(it.next())).booleanValue()) {
                    it.remove();
                }
            }
            if (arrayList.isEmpty()) {
                LJII();
                return;
            }
            return;
        }
        ALogger.i("PanelCoverListener", "onPanelClose, hidePanelInfoList is null or empty");
    }
}
