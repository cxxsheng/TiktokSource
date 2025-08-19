package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.base.VHWidgetGroup;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ZrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916810ZrA {
    public static final /* synthetic */ int LIZJ = 0;
    public final C920680ZxP LIZ;
    public final HashMap<AbstractC916820ZrB, AbstractC916820ZrB> LIZIZ;

    public C916810ZrA(C920680ZxP widgetsCache) {
        Intrinsics.checkNotNullParameter(widgetsCache, "widgetsCache");
        this.LIZ = widgetsCache;
        this.LIZIZ = new HashMap<>();
    }

    public final AbstractC916820ZrB LIZ(VHWidgetGroup vHWidgetGroup) {
        ViewGroup viewGroup;
        AbstractC916820ZrB abstractC916820ZrB = null;
        if (vHWidgetGroup == VHWidgetGroup.NO_GROUP_ID) {
            return null;
        }
        Iterator<AbstractC916820ZrB> it = this.LIZ.LIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC916820ZrB next = it.next();
            AbstractC916820ZrB abstractC916820ZrB2 = next;
            if (abstractC916820ZrB2.ui().getGroup().equals(vHWidgetGroup) && (viewGroup = abstractC916820ZrB2.containerView) != null && viewGroup.getVisibility() == 0 && !abstractC916820ZrB2.s) {
                abstractC916820ZrB = next;
                break;
            }
        }
        return abstractC916820ZrB;
    }

    public static void LJI(AbstractC916820ZrB abstractC916820ZrB, C916610Zqq c916610Zqq) {
        LayoutTransition layoutTransition;
        if (c916610Zqq != null && (layoutTransition = c916610Zqq.LIZIZ) != null) {
            ViewGroup viewGroup = c916610Zqq.LIZ;
            if (viewGroup != null) {
                viewGroup.setLayoutTransition(layoutTransition);
            }
            ViewGroup viewGroup2 = c916610Zqq.LIZ;
            if (viewGroup2 != null && !abstractC916820ZrB.b.contains(viewGroup2)) {
                abstractC916820ZrB.b.add(viewGroup2);
            }
        }
    }

    public static void LJ(final AbstractC916820ZrB abstractC916820ZrB, final InterfaceC942420aWT interfaceC942420aWT, String str) {
        AnimatorListenerAdapter animatorListenerAdapterInvoke;
        if (interfaceC942420aWT instanceof C916790Zr8) {
            C916790Zr8 c916790Zr8 = (C916790Zr8) interfaceC942420aWT;
            Function1<View, Unit> function1 = c916790Zr8.f;
            if (function1 != null) {
                function1.invoke(abstractC916820ZrB.containerView);
            }
            ViewGroup viewGroup = abstractC916820ZrB.containerView;
            if (viewGroup != null) {
                abstractC916820ZrB.s = true;
                ViewPropertyAnimator startDelay = viewGroup.animate().setDuration(c916790Zr8.b).setStartDelay(c916790Zr8.a);
                Float f = c916790Zr8.c;
                if (f != null) {
                    startDelay.alpha(f.floatValue());
                }
                Float f2 = c916790Zr8.d;
                if (f2 != null) {
                    startDelay.translationY(f2.floatValue());
                }
                Float f3 = c916790Zr8.e;
                if (f3 != null) {
                    startDelay.translationX(f3.floatValue());
                }
                Function1<View, AnimatorListenerAdapter> function12 = c916790Zr8.h;
                if (function12 != null) {
                    animatorListenerAdapterInvoke = function12.invoke(abstractC916820ZrB.containerView);
                } else {
                    animatorListenerAdapterInvoke = null;
                }
                startDelay.setListener(animatorListenerAdapterInvoke).withEndAction(new Runnable() { // from class: X.0ZrC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function1<View, Unit> function13 = ((C916790Zr8) interfaceC942420aWT).g;
                        if (function13 != null) {
                            function13.invoke(abstractC916820ZrB.containerView);
                        }
                        ViewGroup viewGroup2 = abstractC916820ZrB.containerView;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(8);
                        }
                        abstractC916820ZrB.s = false;
                    }
                }).start();
            }
        } else if (interfaceC942420aWT != null) {
            ViewGroup viewGroup2 = abstractC916820ZrB.containerView;
            if (viewGroup2 != null) {
                AnimatorSet animatorSetInvoke = interfaceC942420aWT.invoke(viewGroup2);
                abstractC916820ZrB.s = true;
                TimonTransmit.android_animation_Animator_addListener(animatorSetInvoke, new AnimatorListenerAdapter() { // from class: X.0ZrD
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        ViewGroup viewGroup3 = abstractC916820ZrB.containerView;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(8);
                        }
                        abstractC916820ZrB.s = false;
                    }
                });
                animatorSetInvoke.start();
            }
        } else {
            ViewGroup viewGroup3 = abstractC916820ZrB.containerView;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
        }
        abstractC916820ZrB.yi(str, false);
        VHPreviewContext vHPreviewContextEh = abstractC916820ZrB.Eh();
        ((InterfaceC1616790s4A) vHPreviewContextEh.i.LIZ(vHPreviewContextEh, MergeDataContext.y[3])).LIZ(new C916850ZrE(false, str, abstractC916820ZrB.getMergeTag()));
    }

    public static void LJFF(final AbstractC916820ZrB abstractC916820ZrB, final InterfaceC942420aWT interfaceC942420aWT, String str) {
        AnimatorListenerAdapter animatorListenerAdapterInvoke;
        if (interfaceC942420aWT instanceof C916790Zr8) {
            C916790Zr8 c916790Zr8 = (C916790Zr8) interfaceC942420aWT;
            Function1<View, Unit> function1 = c916790Zr8.f;
            if (function1 != null) {
                function1.invoke(abstractC916820ZrB.containerView);
            }
            ViewGroup viewGroup = abstractC916820ZrB.containerView;
            if (viewGroup != null) {
                ViewPropertyAnimator startDelay = viewGroup.animate().setDuration(c916790Zr8.b).setStartDelay(c916790Zr8.a);
                Float f = c916790Zr8.c;
                if (f != null) {
                    startDelay.alpha(f.floatValue());
                }
                Float f2 = c916790Zr8.d;
                if (f2 != null) {
                    startDelay.translationY(f2.floatValue());
                }
                Float f3 = c916790Zr8.e;
                if (f3 != null) {
                    startDelay.translationX(f3.floatValue());
                }
                Function1<View, AnimatorListenerAdapter> function12 = c916790Zr8.h;
                if (function12 != null) {
                    animatorListenerAdapterInvoke = function12.invoke(abstractC916820ZrB.containerView);
                } else {
                    animatorListenerAdapterInvoke = null;
                }
                startDelay.setListener(animatorListenerAdapterInvoke).withStartAction(new Runnable() { // from class: X.0Zr5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup viewGroup2 = abstractC916820ZrB.containerView;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(0);
                        }
                    }
                }).withEndAction(new Runnable() { // from class: X.0Zr9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function1<View, Unit> function13 = ((C916790Zr8) interfaceC942420aWT).g;
                        if (function13 != null) {
                            function13.invoke(abstractC916820ZrB.containerView);
                        }
                    }
                }).start();
            }
        } else if (interfaceC942420aWT != null) {
            ViewGroup viewGroup2 = abstractC916820ZrB.containerView;
            if (viewGroup2 != null) {
                interfaceC942420aWT.invoke(viewGroup2).start();
            }
        } else {
            ViewGroup viewGroup3 = abstractC916820ZrB.containerView;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            ViewGroup viewGroup4 = abstractC916820ZrB.containerView;
            if (viewGroup4 != null) {
                viewGroup4.setAlpha(1.0f);
            }
        }
        abstractC916820ZrB.yi(str, true);
        VHPreviewContext vHPreviewContextEh = abstractC916820ZrB.Eh();
        ((InterfaceC1616790s4A) vHPreviewContextEh.i.LIZ(vHPreviewContextEh, MergeDataContext.y[3])).LIZ(new C916850ZrE(true, str, abstractC916820ZrB.getMergeTag()));
    }

    public final boolean LIZJ(AbstractC916820ZrB widget, String callWidgetTag, InterfaceC942420aWT interfaceC942420aWT, InterfaceC942420aWT interfaceC942420aWT2, C916610Zqq c916610Zqq) {
        boolean z;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(callWidgetTag, "callWidgetTag");
        ViewGroup viewGroup = widget.containerView;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("priorityShow  false  thisWidget = ");
            sb.append(widget.getMergeTag());
            sb.append("  callWidgetTag = ");
            sb.append(callWidgetTag);
            sb.append("  当前要展示的view正在展示");
            C916860ZrF.LIZ(StringBuilderCache.release(sb));
            return false;
        }
        if (widget.ui().getGroup() != VHWidgetGroup.NO_GROUP_ID) {
            AbstractC916820ZrB abstractC916820ZrBLIZ = LIZ(widget.ui().getGroup());
            if (abstractC916820ZrBLIZ == null) {
                LJI(widget, c916610Zqq);
                LJFF(widget, interfaceC942420aWT, callWidgetTag);
                return true;
            }
            VHWidget vHWidget = abstractC916820ZrBLIZ.h;
            if (vHWidget != null) {
                vHWidget.equals(widget.h);
            }
            if (widget.ui().compareWith(abstractC916820ZrBLIZ.ui()) > 0) {
                LJI(widget, c916610Zqq);
                LJ(abstractC916820ZrBLIZ, interfaceC942420aWT2, callWidgetTag);
                LJFF(widget, interfaceC942420aWT, callWidgetTag);
                this.LIZIZ.put(widget, abstractC916820ZrBLIZ);
                return true;
            }
            if (widget.ui().compareWith(abstractC916820ZrBLIZ.ui()) == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("priorityShow  false  thisWidget = ");
                sb2.append(widget.getMergeTag());
                sb2.append("  callWidgetTag = ");
                sb2.append(callWidgetTag);
                sb2.append("  reason = widget.getPriority().compareWith(showingWidget.getPriority()) == 0");
                C916860ZrF.LIZ(StringBuilderCache.release(sb2));
                return false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("priorityShow  false  thisWidget = ");
            sb3.append(widget.getMergeTag());
            sb3.append("  callWidgetTag = ");
            sb3.append(callWidgetTag);
            sb3.append("  当前要展示的view优先级较小，有较大优先级的view正在展示");
            C916860ZrF.LIZ(StringBuilderCache.release(sb3));
            ViewGroup viewGroup2 = widget.containerView;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            return false;
        }
        LJI(widget, c916610Zqq);
        LJFF(widget, interfaceC942420aWT, callWidgetTag);
        return true;
    }

    public final void LIZIZ(AbstractC916820ZrB widget, String callWidgetTag, InterfaceC942420aWT interfaceC942420aWT, C916610Zqq c916610Zqq, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(callWidgetTag, "callWidgetTag");
        AbstractC916820ZrB key = null;
        for (Map.Entry<AbstractC916820ZrB, AbstractC916820ZrB> entry : this.LIZIZ.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), widget)) {
                key = entry.getKey();
            }
        }
        if (key != null) {
            this.LIZIZ.remove(key);
        }
        ViewGroup viewGroup = widget.containerView;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("priorityHide  false  thisWidget = ");
            sb.append(widget.getMergeTag());
            sb.append("  callWidgetTag = ");
            sb.append(callWidgetTag);
            sb.append("  当前要展示的view本身就不在展示");
            C916860ZrF.LIZ(StringBuilderCache.release(sb));
            return;
        }
        if (widget.ui().getGroup() != VHWidgetGroup.NO_GROUP_ID) {
            AbstractC916820ZrB abstractC916820ZrBLIZ = LIZ(widget.ui().getGroup());
            if (abstractC916820ZrBLIZ == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("priorityHide  false  thisWidget = ");
                sb2.append(widget.getMergeTag());
                sb2.append("  callWidgetTag = ");
                sb2.append(callWidgetTag);
                sb2.append("  当前本身没有正在展示的组件，当前组件本身就没有在展示");
                C916860ZrF.LIZ(StringBuilderCache.release(sb2));
                ViewGroup viewGroup2 = widget.containerView;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
            } else {
                VHWidget vHWidget = abstractC916820ZrBLIZ.h;
                if (vHWidget != null) {
                    vHWidget.equals(widget.h);
                }
                if (Intrinsics.areEqual(abstractC916820ZrBLIZ, widget)) {
                    LJI(widget, c916610Zqq);
                    LJ(widget, interfaceC942420aWT, callWidgetTag);
                    AbstractC916820ZrB abstractC916820ZrB = this.LIZIZ.get(widget);
                    if (z && abstractC916820ZrB != null) {
                        LIZJ(abstractC916820ZrB, widget.getMergeTag(), null, null, null);
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("priorityHide  false  thisWidget = ");
                    sb3.append(widget.getMergeTag());
                    sb3.append("  callWidgetTag = ");
                    sb3.append(callWidgetTag);
                    sb3.append("  当前组件本身就没有在展示,兜底");
                    C916860ZrF.LIZ(StringBuilderCache.release(sb3));
                    ViewGroup viewGroup3 = widget.containerView;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(8);
                    }
                }
            }
            this.LIZIZ.remove(widget);
            return;
        }
        LJI(widget, c916610Zqq);
        LJ(widget, interfaceC942420aWT, callWidgetTag);
    }
}
