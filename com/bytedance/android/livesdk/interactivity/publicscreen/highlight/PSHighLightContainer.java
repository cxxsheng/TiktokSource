package com.bytedance.android.livesdk.interactivity.publicscreen.highlight;

import X.C1589730rMW;
import X.InterfaceC1594190rTi;
import X.InterfaceC1594630rUQ;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.FailReason;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.IPSHighlightCompLifecycle$State;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.InterruptReason;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PSHighLightContainer implements InterfaceC1594630rUQ {
    public final ViewGroup LIZ;
    public final InterfaceC1594190rTi LIZIZ;
    public final Lazy LIZJ;

    public final PriorityQueue<AbsPSHighlightComp> LIZLLL() {
        return (PriorityQueue) this.LIZJ.getValue();
    }

    public final void LJ() {
        this.LIZIZ.Wo0().LIZIZ();
        List list = CollectionsKt___CollectionsKt.toList(LIZLLL());
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((AbsPSHighlightComp) obj).LIZJ("extra_key_keep_show_when_rotation"), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbsPSHighlightComp) it.next()).LIZIZ();
        }
        LIZLLL().clear();
    }

    @Override // X.InterfaceC1594630rUQ
    public final void LIZIZ(AbsPSHighlightComp comp) {
        Intrinsics.checkNotNullParameter(comp, "comp");
        LIZLLL().remove(comp);
        comp.LJIIIIZZ(IPSHighlightCompLifecycle$State.Hidden);
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, comp.getView());
        }
    }

    @Override // X.InterfaceC1594630rUQ
    public final boolean LIZ(Function1<? super AbsPSHighlightComp, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        PriorityQueue<AbsPSHighlightComp> priorityQueueLIZLLL = LIZLLL();
        if ((priorityQueueLIZLLL instanceof Collection) && priorityQueueLIZLLL.isEmpty()) {
            return false;
        }
        Iterator<AbsPSHighlightComp> it = priorityQueueLIZLLL.iterator();
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1594630rUQ
    public final void LIZJ(AbsPSHighlightComp comp) {
        ViewGroup.LayoutParams layoutParams;
        long jLIZJ;
        AbsPSHighlightComp absPSHighlightComp;
        View childAt;
        Intrinsics.checkNotNullParameter(comp, "comp");
        if (!LIZLLL().contains(comp)) {
            PriorityQueue<AbsPSHighlightComp> priorityQueueLIZLLL = LIZLLL();
            int i = 0;
            if (!(priorityQueueLIZLLL instanceof Collection) || !priorityQueueLIZLLL.isEmpty()) {
                Iterator<AbsPSHighlightComp> it = priorityQueueLIZLLL.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().LJ(), comp.LJ())) {
                    }
                }
            }
            PriorityQueue<AbsPSHighlightComp> priorityQueueLIZLLL2 = LIZLLL();
            ArrayList arrayList = new ArrayList();
            Iterator<AbsPSHighlightComp> it2 = priorityQueueLIZLLL2.iterator();
            while (it2.hasNext()) {
                AbsPSHighlightComp next = it2.next();
                if (next.LJI().LIZ(comp.LJI())) {
                    arrayList.add(next);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                AbsPSHighlightComp absPSHighlightComp2 = (AbsPSHighlightComp) it3.next();
                absPSHighlightComp2.LJIILJJIL(InterruptReason.TheSameTypeCompWannaShow);
                absPSHighlightComp2.LIZIZ();
            }
            AbsPSHighlightComp absPSHighlightComp3 = null;
            if (LIZLLL().size() == C1589730rMW.LIZIZ().LJII()) {
                Iterator<AbsPSHighlightComp> it4 = LIZLLL().iterator();
                while (it4.hasNext()) {
                    AbsPSHighlightComp next2 = it4.next();
                    if (next2.LJI().LIZIZ() <= comp.LJI().LIZIZ()) {
                        absPSHighlightComp3 = next2;
                    }
                }
                AbsPSHighlightComp absPSHighlightComp4 = absPSHighlightComp3;
                if (absPSHighlightComp4 != null) {
                    absPSHighlightComp4.LJIILJJIL(InterruptReason.OtherHighPriorityCompShow);
                    absPSHighlightComp4.LIZIZ();
                } else {
                    comp.LJIILIIL(FailReason.PriorityLower);
                    return;
                }
            } else {
                LIZLLL().size();
            }
            View view = comp.getView();
            view.setTag(R.id._1gg_res_0x7f0ab2c4, comp);
            LIZLLL().add(comp);
            comp.LJIILLIIL("comp_load_time", Long.valueOf(System.currentTimeMillis()));
            if (!Intrinsics.areEqual(view.getParent(), this.LIZ)) {
                UtilityKotlinExtentionsKt.removeFromParent(view);
                long jLIZJ2 = comp.LJI().LIZJ();
                ArrayList arrayList2 = new ArrayList();
                ViewGroup viewGroup = this.LIZ;
                if (viewGroup != null) {
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        ViewGroup viewGroup2 = this.LIZ;
                        if (viewGroup2 != null && (childAt = viewGroup2.getChildAt(i2)) != null) {
                            arrayList2.add(childAt);
                        }
                    }
                }
                Iterator it5 = arrayList2.iterator();
                int i3 = 0;
                while (it5.hasNext()) {
                    Object next3 = it5.next();
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Object tag = ((View) next3).getTag(R.id._1gg_res_0x7f0ab2c4);
                    if (tag != null && (tag instanceof AbsPSHighlightComp) && (absPSHighlightComp = (AbsPSHighlightComp) tag) != null) {
                        jLIZJ = absPSHighlightComp.LJI().LIZJ();
                    } else {
                        jLIZJ = -1;
                    }
                    if (jLIZJ2 >= jLIZJ) {
                        i3 = i;
                    } else {
                        i3 = i4;
                    }
                    i = i4;
                }
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    boolean z = layoutParams2 instanceof ViewGroup.MarginLayoutParams;
                    layoutParams = layoutParams2;
                    if (z) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                        layoutParams = layoutParams2;
                        if (marginLayoutParams != null) {
                            marginLayoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
                            layoutParams = layoutParams2;
                        }
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
                    marginLayoutParams2.topMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
                    layoutParams = marginLayoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                ViewGroup viewGroup3 = this.LIZ;
                if (viewGroup3 != null) {
                    viewGroup3.addView(view, i3);
                }
            }
            comp.LJIIIIZZ(IPSHighlightCompLifecycle$State.Showed);
            return;
        }
        comp.LJIILIIL(FailReason.AlreadyShowing);
    }

    public PSHighLightContainer(ViewGroup viewGroup, InterfaceC1594190rTi highlightContext) {
        Intrinsics.checkNotNullParameter(highlightContext, "highlightContext");
        this.LIZ = viewGroup;
        this.LIZIZ = highlightContext;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 292));
    }
}
