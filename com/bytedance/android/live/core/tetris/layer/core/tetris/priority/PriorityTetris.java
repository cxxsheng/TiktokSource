package com.bytedance.android.live.core.tetris.layer.core.tetris.priority;

import X.C06LK;
import X.C1661106Vq;
import X.C1661306Vs;
import X.C1661806Vx;
import X.C1699506eM;
import X.InterfaceC1661506Vu;
import X.InterfaceC1661706Vw;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.core.tetris.priority.PriorityTetris;
import com.bytedance.common.jato.views.JatoOptFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class PriorityTetris<T extends LayerContext> extends Tetris {
    public C1661806Vx o;
    public HorizontalScrollView p;
    public JatoOptFrameLayout q;
    public final C1661106Vq r = new InterfaceC1661506Vu(this) { // from class: X.06Vq
        public final /* synthetic */ PriorityTetris<T> LIZ;

        {
            this.LIZ = this;
        }

        @Override // X.InterfaceC1661506Vu
        public final void LIZ(List<? extends View> allVisibleChildren, List<? extends View> canToCannotList, List<? extends View> cannotToCanList) {
            Intrinsics.checkNotNullParameter(allVisibleChildren, "allVisibleChildren");
            Intrinsics.checkNotNullParameter(canToCannotList, "canToCannotList");
            Intrinsics.checkNotNullParameter(cannotToCanList, "cannotToCanList");
            Iterator<? extends View> it = allVisibleChildren.iterator();
            while (it.hasNext()) {
                it.next();
            }
            PriorityTetris<T> priorityTetris = this.LIZ;
            Iterator<? extends View> it2 = canToCannotList.iterator();
            while (it2.hasNext()) {
                InterfaceC1661706Vw interfaceC1661706Vw = (InterfaceC1661706Vw) ((LinkedHashMap) priorityTetris.s).get(it2.next());
                if (interfaceC1661706Vw != null) {
                    interfaceC1661706Vw.onShowChange(false);
                }
            }
            PriorityTetris<T> priorityTetris2 = this.LIZ;
            Iterator<? extends View> it3 = cannotToCanList.iterator();
            while (it3.hasNext()) {
                InterfaceC1661706Vw interfaceC1661706Vw2 = (InterfaceC1661706Vw) ((LinkedHashMap) priorityTetris2.s).get(it3.next());
                if (interfaceC1661706Vw2 != null) {
                    interfaceC1661706Vw2.onShowChange(true);
                }
            }
        }
    };
    public final Map<View, InterfaceC1661706Vw> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public final Map<View, String> f5751t = new LinkedHashMap();

    public abstract boolean LJJIZ();

    public abstract boolean LJJJ();

    public abstract boolean LJJJI();

    public abstract boolean LJJJIL();

    public abstract int LJJJJ();

    public abstract void LJJJJI();

    public abstract int LJJJJIZL();

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1661806Vx c1661806Vx = new C1661806Vx(inflater.LIZIZ());
        this.o = c1661806Vx;
        c1661806Vx.setChangeListener(this.r);
        C1661806Vx c1661806Vx2 = this.o;
        C1661806Vx c1661806Vx3 = null;
        if (c1661806Vx2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("priorityLayout");
            c1661806Vx2 = null;
        }
        LJJJJI();
        c1661806Vx2.setOrientation(0);
        C1661806Vx c1661806Vx4 = this.o;
        if (c1661806Vx4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("priorityLayout");
            c1661806Vx4 = null;
        }
        c1661806Vx4.setSpaceMargin(LJJJJ());
        C1661806Vx c1661806Vx5 = this.o;
        if (c1661806Vx5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("priorityLayout");
            c1661806Vx5 = null;
        }
        c1661806Vx5.setMaxVisibleCount(LJJJJIZL());
        C1661806Vx c1661806Vx6 = this.o;
        if (c1661806Vx6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("priorityLayout");
            c1661806Vx6 = null;
        }
        c1661806Vx6.setAutoDismissChildViewWhenWidthLimit(LJJJI());
        C1661806Vx c1661806Vx7 = this.o;
        if (c1661806Vx7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("priorityLayout");
            c1661806Vx7 = null;
        }
        if (LJJIZ()) {
            C1661806Vx c1661806Vx8 = this.o;
            if (c1661806Vx8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("priorityLayout");
                c1661806Vx8 = null;
            }
            c1661806Vx8.setAutoDismissChildViewWhenWidthLimit(false);
            if (LJJJ()) {
                HorizontalScrollView horizontalScrollView = new HorizontalScrollView(inflater.LIZIZ(), null, 0);
                horizontalScrollView.setClipChildren(true);
                horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
                horizontalScrollView.setHorizontalScrollBarEnabled(false);
                horizontalScrollView.setPadding(0, 0, 1, 0);
                C1661806Vx c1661806Vx9 = this.o;
                if (c1661806Vx9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("priorityLayout");
                } else {
                    c1661806Vx3 = c1661806Vx9;
                }
                horizontalScrollView.addView(c1661806Vx3, new ViewGroup.LayoutParams(-2, -2));
                this.p = horizontalScrollView;
            } else {
                HorizontalScrollView horizontalScrollView2 = new HorizontalScrollView(inflater.LIZIZ());
                horizontalScrollView2.setClipChildren(true);
                horizontalScrollView2.setHorizontalFadingEdgeEnabled(true);
                horizontalScrollView2.setHorizontalScrollBarEnabled(false);
                horizontalScrollView2.setPadding(0, 0, 1, 0);
                C1661806Vx c1661806Vx10 = this.o;
                if (c1661806Vx10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("priorityLayout");
                } else {
                    c1661806Vx3 = c1661806Vx10;
                }
                horizontalScrollView2.addView(c1661806Vx3, new ViewGroup.LayoutParams(-2, -2));
                this.p = horizontalScrollView2;
            }
            JatoOptFrameLayout jatoOptFrameLayout = new JatoOptFrameLayout(inflater.LIZIZ());
            jatoOptFrameLayout.setClipChildren(true);
            jatoOptFrameLayout.addView(this.p, new ViewGroup.LayoutParams(-1, -1));
            this.q = jatoOptFrameLayout;
            return jatoOptFrameLayout;
        }
        return c1661806Vx7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Element LJJIL(C06LK elementAttribute, C1661306Vs priorityItemInfo) {
        JatoOptFrameLayout jatoOptFrameLayout;
        Intrinsics.checkNotNullParameter(elementAttribute, "elementAttribute");
        Intrinsics.checkNotNullParameter(priorityItemInfo, "priorityItemInfo");
        Element<?> elementLIZ = getElementFactory$tetris_release().LIZ(ElementType.LIZJ, elementAttribute);
        ((ArrayList) this.a).add(elementLIZ);
        C1661806Vx c1661806Vx = null;
        View viewLIZLLL = elementLIZ.LIZLLL(LJJIJIIJI().LIZ, null);
        if (viewLIZLLL != null) {
            elementLIZ.c = viewLIZLLL;
            getLifecycle().addObserver(elementLIZ);
            getElementGroup$tetris_release().LIZIZ(elementLIZ);
            C1661806Vx c1661806Vx2 = this.o;
            if (c1661806Vx2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("priorityLayout");
                c1661806Vx2 = null;
            }
            c1661806Vx2.getPriorityMap().put(viewLIZLLL, Integer.valueOf(priorityItemInfo.LIZ));
            C1661806Vx c1661806Vx3 = this.o;
            if (c1661806Vx3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("priorityLayout");
                c1661806Vx3 = null;
            }
            c1661806Vx3.getViewToIdentifyMap().put(viewLIZLLL, priorityItemInfo.LIZIZ);
            C1661806Vx c1661806Vx4 = this.o;
            if (c1661806Vx4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("priorityLayout");
                c1661806Vx4 = null;
            }
            c1661806Vx4.getIdentifyToViewMap().put(priorityItemInfo.LIZIZ, viewLIZLLL);
            C1661806Vx c1661806Vx5 = this.o;
            if (c1661806Vx5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("priorityLayout");
            } else {
                c1661806Vx = c1661806Vx5;
            }
            c1661806Vx.addView(viewLIZLLL);
            Object objLJFF = elementLIZ.LJFF(InterfaceC1661706Vw.class);
            if (objLJFF != null) {
                this.s.put(viewLIZLLL, objLJFF);
            }
            this.f5751t.put(viewLIZLLL, priorityItemInfo.LIZIZ);
            if (LJJJIL() && (jatoOptFrameLayout = this.q) != null) {
                jatoOptFrameLayout.setHasFixSize(true);
            }
            return elementLIZ;
        }
        throw new IllegalStateException("buildView 不能为空");
    }
}
