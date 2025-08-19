package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0bqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC993540bqv<T extends ViewGroup> extends AbstractC1002860c5x<T> {
    public final List<AbsElement<? extends View>> LJIIZILJ = new ArrayList();
    public final List<AbsElement<? extends View>> LJIJ = new ArrayList();

    @Override // X.AbstractC1002860c5x, com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    public final void LJIJ() {
        super.LJIJ();
    }

    @Override // X.AbstractC1002860c5x, com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    public final void LJIJI() {
        super.LJIJI();
        Iterator<AbsElement<? extends View>> it = this.LJIIZILJ.iterator();
        while (it.hasNext()) {
            it.next().LJIJI();
        }
        Iterator<AbsElement<? extends View>> it2 = this.LJIJ.iterator();
        while (it2.hasNext()) {
            it2.next().LJIJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    public final String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("element count ======= direct ");
        sb2.append(((ArrayList) this.LJIIZILJ).size());
        sb2.append(" absolute ");
        sb2.append(((ArrayList) this.LJIJ).size());
        sb2.append('\n');
        sb.append(StringBuilderCache.release(sb2));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.AbstractC1002860c5x
    /* renamed from: LJJIIZI, reason: merged with bridge method [inline-methods] */
    public void LJJ(final T view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJ(view);
        LJJIJ(view);
        if (!((ArrayList) this.LJIJ).isEmpty()) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0c47
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    ViewGroup viewGroup;
                    CoordinatorLayout.LayoutParams layoutParams;
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        ViewGroup viewGroup2 = view;
                        AbstractC993540bqv<ViewGroup> abstractC993540bqv = this;
                        int iIndexOfChild = viewGroup.indexOfChild(viewGroup2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGroup2);
                        viewGroup2.setId(View.generateViewId());
                        SceneContextHookUtil.setViewInvokePoint(viewGroup2, "com.ss.android.ugc.aweme.basicmodule.shark.api.model.ContainerElement$createAbsoluteChildView$1.run()");
                        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(viewGroup.getContext());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(coordinatorLayout, viewGroup2.getLayoutParams());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, new CoordinatorLayout.LayoutParams(abstractC993540bqv.LJIILJJIL(), abstractC993540bqv.LJIIJ()));
                        coordinatorLayout.addView(viewGroup2);
                        for (AbsElement<? extends View> absElement : abstractC993540bqv.LJIJ) {
                            Context context = viewGroup.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            View viewLIZJ = absElement.LIZJ(context);
                            ViewGroup.LayoutParams layoutParams2 = viewLIZJ.getLayoutParams();
                            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                                layoutParams.setAnchorId(viewGroup2.getId());
                            }
                            coordinatorLayout.addView(viewLIZJ);
                        }
                        viewGroup.addView(coordinatorLayout, iIndexOfChild);
                    }
                }
            });
        }
    }

    public void LJJIJ(T view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(view);
        for (AbsElement<? extends View> absElement : this.LJIIZILJ) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.addView(absElement.LIZJ(context));
        }
    }

    public final void LJJIIZ(AbsElement<? extends View> element, boolean z) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (z) {
            ((ArrayList) this.LJIJ).add(element);
        } else {
            ((ArrayList) this.LJIIZILJ).add(element);
        }
        element.LIZJ = this;
    }
}
