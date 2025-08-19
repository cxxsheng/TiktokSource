package com.bytedance.android.ec.vlayout;

import X.AbstractC619430OBe;
import X.AbstractC619440OBf;
import X.C0NCH;
import X.C0NGZ;
import X.C0NIH;
import X.C614930NxQ;
import X.C619390OBa;
import X.C619450OBg;
import X.C619460OBh;
import X.C619470OBi;
import X.C619480OBj;
import X.C619490OBk;
import X.C619500OBl;
import X.C619530OBo;
import X.C619540OBp;
import X.C619560OBr;
import X.InterfaceC594240NCh;
import android.content.Context;
import android.graphics.Rect;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.vlayout.LayoutHelper;
import com.bytedance.android.ec.vlayout.Range;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes7.dex */
public class VirtualLayoutManager extends ExposeLinearLayoutManagerEx implements LayoutManagerHelper {
    public static final C0NGZ H = new C619390OBa() { // from class: X.0NGZ
        @Override // com.bytedance.android.ec.vlayout.LayoutHelper
        public final boolean LJIIIIZZ(int i) {
            return false;
        }
    };
    public final C619450OBg A;
    public int B;
    public final C619560OBr C;
    public final List<Pair<Range<Integer>, Integer>> D;
    public final C0NGZ E;
    public InterfaceC594240NCh F;
    public final Rect G;
    public AbstractC619430OBe q;
    public final AbstractC619430OBe r;
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f5331t;
    public final boolean u;
    public final C614930NxQ v;
    public C0NIH w;
    public final C619460OBh x;
    public final HashMap<Integer, LayoutHelper> y;
    public final HashMap<Integer, LayoutHelper> z;

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx, com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final boolean isEnableMarginOverLap() {
        return false;
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        return false;
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final AbstractC619430OBe getMainOrientationHelper() {
        return this.q;
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final AbstractC619430OBe getSecondaryOrientationHelper() {
        return this.r;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (this.f5331t) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        if (this.u) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new C619530OBo(-2);
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final int getContentHeight() {
        return super.getHeight();
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final int getContentWidth() {
        return super.getWidth();
    }

    public List<LayoutHelper> getLayoutHelpers() {
        return this.w.LIZIZ();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public final int getOrientation() {
        return super.getOrientation();
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final boolean isDoLayoutRTL() {
        return isLayoutRTL();
    }

    public List<View> getFixedViews() {
        if (this.s == null) {
            return Collections.emptyList();
        }
        LinkedList linkedList = new LinkedList();
        Iterator<LayoutHelper> it = this.w.LIZIZ().iterator();
        while (it.hasNext()) {
            View fixedView = it.next().getFixedView();
            if (fixedView != null) {
                linkedList.add(fixedView);
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final View generateLayoutView() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        RecyclerView recyclerView = this.s;
        if (recyclerView == null) {
            return null;
        }
        final View viewGenerateLayoutView = this.F.generateLayoutView(recyclerView.getContext());
        C619530OBo c619530OBo = new C619530OBo(-2);
        RecyclerView.ViewHolder viewHolder = new RecyclerView.ViewHolder(viewGenerateLayoutView) { // from class: X.0NTe
            {
                setIsRecyclable(false);
            }
        };
        try {
            if (ExposeLinearLayoutManagerEx.o == null) {
                ExposeLinearLayoutManagerEx.o = RecyclerView.LayoutParams.class.getDeclaredField("mViewHolder");
            }
            ExposeLinearLayoutManagerEx.o.setAccessible(true);
            ExposeLinearLayoutManagerEx.o.set(c619530OBo, viewHolder);
            if (ExposeLinearLayoutManagerEx.p == null) {
                Class cls = Integer.TYPE;
                Method declaredMethod = RecyclerView.ViewHolder.class.getDeclaredMethod("setFlags", cls, cls);
                ExposeLinearLayoutManagerEx.p = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(ExposeLinearLayoutManagerEx.p, viewHolder, new Object[]{4, 4});
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "attachViewHolder", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "attachViewHolder", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "attachViewHolder", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "attachViewHolder", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGenerateLayoutView, c619530OBo);
        return viewGenerateLayoutView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof C619530OBo;
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final void removeChildView(View view) {
        removeView(view);
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        super.scrollToPosition(i);
    }

    public VirtualLayoutManager(Context context) {
        this(context, 0);
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final void addFixedView(View view) {
        addOffFlowView(view, false);
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public LayoutHelper findLayoutHelperByPosition(int i) {
        return this.w.LIZ(i);
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.s = recyclerView;
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager
    public final void setOrientation(int i) {
        this.q = AbstractC619430OBe.LIZ(this, i);
        super.setOrientation(i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void setReverseLayout(boolean z) {
        if (!z) {
            super.setReverseLayout(false);
            return;
        }
        throw new UnsupportedOperationException("VirtualLayoutManager does not support reverse layout in current version.");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void setStackFromEnd(boolean z) {
        if (!z) {
            super.setStackFromEnd(false);
            return;
        }
        throw new UnsupportedOperationException("VirtualLayoutManager does not support stack from end.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        Iterator<LayoutHelper> it = this.w.LIZIZ().iterator();
        while (it.hasNext()) {
            it.next().LJIIJJI(i, this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        Iterator<LayoutHelper> it = this.w.LIZIZ().iterator();
        while (it.hasNext()) {
            it.next().LJIIL(i, this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsChanged(RecyclerView recyclerView) {
        Iterator<LayoutHelper> it = this.w.LIZIZ().iterator();
        while (it.hasNext()) {
            it.next().LJIIJ();
        }
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final void recycleView(View view) {
        ViewParent parent;
        RecyclerView recyclerView;
        if (this.s != null && (parent = view.getParent()) != null && parent == (recyclerView = this.s)) {
            this.s.getRecycledViewPool().putRecycledView(recyclerView.getChildViewHolder(view));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void detachAndScrapAttachedViews(RecyclerView.Recycler recycler) {
        RecyclerView.ViewHolder childViewHolder;
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (childCount >= 0) {
                View childAt = getChildAt(childCount);
                RecyclerView recyclerView = this.s;
                if (recyclerView != null) {
                    childViewHolder = recyclerView.getChildViewHolder(childAt);
                } else {
                    childViewHolder = null;
                }
                if ((childViewHolder instanceof C0NCH) && ((C0NCH) childViewHolder).needCached()) {
                    C619480OBj.LIZ(childViewHolder, 6);
                }
            } else {
                super.detachAndScrapAttachedViews(recycler);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int i) {
        View viewFindViewByPosition = super.findViewByPosition(i);
        if (viewFindViewByPosition != null && getPosition(viewFindViewByPosition) == i) {
            return viewFindViewByPosition;
        }
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt != null && getPosition(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C619530OBo) {
            return new C619530OBo((RecyclerView.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof RecyclerView.LayoutParams) {
            return new C619530OBo((RecyclerView.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C619530OBo((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C619530OBo(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = findLastVisibleItemPosition();
        Iterator<LayoutHelper> it = this.w.LIZIZ().iterator();
        while (it.hasNext()) {
            it.next().LJIILL(i, iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
        }
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final void showView(View view) {
        C619470OBi c619470OBi = this.i;
        c619470OBi.getClass();
        try {
            c619470OBi.LIZ();
            c619470OBi.LJIIIIZZ[0] = Integer.valueOf(c619470OBi.LJIIIZ.l.indexOfChild(view));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(c619470OBi.LJ, c619470OBi.LIZLLL, c619470OBi.LJIIIIZZ);
            List list = c619470OBi.LJI;
            if (list != null) {
                list.remove(view);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ChildHelperWrapper", "s", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final boolean isViewHolderUpdated(View view) {
        RecyclerView.ViewHolder childViewHolder;
        Method method;
        Method method2;
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            childViewHolder = recyclerView.getChildViewHolder(view);
        } else {
            childViewHolder = null;
        }
        if (childViewHolder != null) {
            C619480OBj c619480OBj = new C619480OBj(childViewHolder);
            Method method3 = C619480OBj.LIZIZ;
            if (method3 != null) {
                try {
                    if (!((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, childViewHolder, new Object[0])).booleanValue() && (method = C619480OBj.LIZJ) != null) {
                        try {
                            if (!((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, c619480OBj.LIZ, new Object[0])).booleanValue() && (method2 = C619480OBj.LIZLLL) != null) {
                                try {
                                    if (!((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, c619480OBj.LIZ, new Object[0])).booleanValue()) {
                                        return false;
                                    }
                                } catch (IllegalAccessException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ViewHolderWrapper", "isChanged", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    return true;
                                } catch (InvocationTargetException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ViewHolderWrapper", "isChanged", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    return true;
                                }
                            }
                        } catch (IllegalAccessException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ViewHolderWrapper", "isRemoved", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            return true;
                        } catch (InvocationTargetException e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ViewHolderWrapper", "isRemoved", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            return true;
                        }
                    }
                } catch (IllegalAccessException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ViewHolderWrapper", "isInvalid", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                } catch (InvocationTargetException e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ViewHolderWrapper", "isInvalid", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                    return true;
                }
            }
        }
        return true;
    }

    public final void setLayoutHelpers(List<LayoutHelper> list) {
        for (LayoutHelper layoutHelper : this.w.LIZIZ()) {
            this.z.put(Integer.valueOf(System.identityHashCode(layoutHelper)), layoutHelper);
        }
        Iterator it = ((ArrayList) list).iterator();
        int iLJI = 0;
        while (it.hasNext()) {
            LayoutHelper layoutHelper2 = (LayoutHelper) it.next();
            if (layoutHelper2 instanceof AbstractC619440OBf) {
                ((AbstractC619440OBf) layoutHelper2).LJIILIIL = this.x;
            }
            if (layoutHelper2.LJI() > 0) {
                layoutHelper2.LJIIZILJ(iLJI, (layoutHelper2.LJI() + iLJI) - 1);
            } else {
                layoutHelper2.LJIIZILJ(-1, -1);
            }
            iLJI += layoutHelper2.LJI();
        }
        this.w.LIZLLL(list);
        for (LayoutHelper layoutHelper3 : this.w.LIZIZ()) {
            this.y.put(Integer.valueOf(System.identityHashCode(layoutHelper3)), layoutHelper3);
        }
        Iterator<Map.Entry<Integer, LayoutHelper>> it2 = this.z.entrySet().iterator();
        while (it2.hasNext()) {
            Integer key = it2.next().getKey();
            if (this.y.containsKey(key)) {
                this.y.remove(key);
                it2.remove();
            }
        }
        Iterator<LayoutHelper> it3 = this.z.values().iterator();
        while (it3.hasNext()) {
            it3.next().LIZLLL(this);
        }
        if (this.z.isEmpty()) {
            this.y.isEmpty();
        }
        this.z.clear();
        this.y.clear();
        requestLayout();
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final void addChildView(View view, int i) {
        super.addView(view, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void detachAndScrapView(View view, RecyclerView.Recycler recycler) {
        super.detachAndScrapView(view, recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void moveView(int i, int i2) {
        super.moveView(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int i, int i2) {
        super.scrollToPositionWithOffset(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(final Context context, final AttributeSet attributeSet) {
        return new C619530OBo(context, attributeSet) { // from class: X.0NI9
        };
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final void LJIILIIL(C619560OBr c619560OBr, View view) {
        int i;
        if (c619560OBr.LIZ.LJI == 1) {
            i = -1;
        } else {
            i = 0;
        }
        LJIJJ(c619560OBr, view, i);
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final void addOffFlowView(View view, boolean z) {
        int i;
        showView(view);
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        addView(view, i);
        this.i.LIZIZ(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void detachAndScrapViewAt(int i, RecyclerView.Recycler recycler) {
        RecyclerView.ViewHolder childViewHolder;
        View childAt = getChildAt(i);
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            childViewHolder = recyclerView.getChildViewHolder(childAt);
        } else {
            childViewHolder = null;
        }
        if ((childViewHolder instanceof C0NCH) && ((C0NCH) childViewHolder).needCached()) {
            C619480OBj.LIZ(childViewHolder, 4);
        }
        super.detachAndScrapViewAt(i, recycler);
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        Iterator<LayoutHelper> it = this.w.LIZIZ().iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(this);
        }
        this.s = null;
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Trace.beginSection("VLM onLayoutChildren");
        runPreLayout(recycler, state);
        try {
            try {
                super.onLayoutChildren(recycler, state);
                runPostLayout(recycler, state, UserPublishActiveness.INVALID_VALUE);
                Trace.endSection();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.VirtualLayoutManager", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                throw e;
            }
        } catch (Throwable th) {
            runPostLayout(recycler, state, UserPublishActiveness.INVALID_VALUE);
            throw th;
        }
    }

    public final void runPreLayout(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.B == 0) {
            Iterator<LayoutHelper> it = this.w.LIZJ().iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(recycler, state, this);
            }
        }
        this.B++;
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx
    public final void LJIJ(RecyclerView.State state, C619490OBk c619490OBk) {
        boolean z = true;
        do {
            C619450OBg c619450OBg = this.A;
            int i = c619490OBk.LIZ;
            c619450OBg.LIZ = i;
            c619450OBg.LIZIZ = c619490OBk.LIZIZ;
            c619450OBg.LIZJ = c619490OBk.LIZJ;
            LayoutHelper layoutHelperLIZ = this.w.LIZ(i);
            if (layoutHelperLIZ != null) {
                layoutHelperLIZ.LIZJ(state, this.A, this);
            }
            C619450OBg c619450OBg2 = this.A;
            int i2 = c619450OBg2.LIZ;
            if (i2 == c619490OBk.LIZ) {
                z = false;
            } else {
                c619490OBk.LIZ = i2;
            }
            c619490OBk.LIZIZ = c619450OBg2.LIZIZ;
            c619450OBg2.LIZ = -1;
        } while (z);
        C619450OBg c619450OBg3 = this.A;
        c619450OBg3.LIZ = c619490OBk.LIZ;
        c619450OBg3.LIZIZ = c619490OBk.LIZIZ;
        Iterator<LayoutHelper> it = this.w.LIZIZ().iterator();
        while (it.hasNext()) {
            it.next().LJIILJJIL(this.A);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0NxQ] */
    public VirtualLayoutManager(Context context, int i) {
        super(context);
        this.v = new Comparator<Pair<Range<Integer>, Integer>>() { // from class: X.0NxQ
            @Override // java.util.Comparator
            public final int compare(Pair<Range<Integer>, Integer> pair, Pair<Range<Integer>, Integer> pair2) {
                Pair<Range<Integer>, Integer> pair3 = pair;
                Pair<Range<Integer>, Integer> pair4 = pair2;
                if (pair3 == null) {
                    if (pair4 == null) {
                        return 0;
                    }
                    return -1;
                }
                if (pair4 == null) {
                    return 1;
                }
                return ((Integer) ((Range) pair3.first).LIZ).intValue() - ((Integer) ((Range) pair4.first).LIZ).intValue();
            }
        };
        this.x = C619460OBh.LJ;
        this.y = new HashMap<>();
        this.z = new HashMap<>();
        this.A = new C619450OBg();
        this.B = 0;
        this.C = new C619560OBr();
        this.D = new ArrayList();
        this.E = H;
        this.F = new InterfaceC594240NCh() { // from class: X.0NBw
            @Override // X.InterfaceC594240NCh
            public final View generateLayoutView(Context context2) {
                return new View(context2) { // from class: X.03yW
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
                                CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.LayoutView", "com_bytedance_android_ec_vlayout_LayoutView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
            }
        };
        this.G = new Rect();
        this.q = AbstractC619430OBe.LIZ(this, 1);
        this.r = AbstractC619430OBe.LIZ(this, 0);
        this.u = super.canScrollVertically();
        this.f5331t = super.canScrollHorizontally();
        C0NIH c0nih = new C0NIH() { // from class: X.0NIG
            public final List<C0NIE> LIZ = new LinkedList();
            public final List<LayoutHelper> LIZIZ = new LinkedList();
            public final List<LayoutHelper> LIZJ = new LinkedList();
            public C0NIE[] LIZLLL = null;
            public final C0NIF LJ = new Comparator<C0NIE>() { // from class: X.0NIF
                @Override // java.util.Comparator
                public final int compare(C0NIE c0nie, C0NIE c0nie2) {
                    return c0nie.LIZ() - c0nie2.LIZ();
                }
            };

            @Override // X.C0NIH
            public final List<LayoutHelper> LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.C0NIH
            public final List<LayoutHelper> LIZJ() {
                return this.LIZJ;
            }

            @Override // X.C0NIH
            public final LayoutHelper LIZ(int i2) {
                C0NIE[] c0nieArr = this.LIZLLL;
                if (c0nieArr == null || c0nieArr.length == 0) {
                    return null;
                }
                int length = c0nieArr.length - 1;
                int i3 = 0;
                while (i3 <= length) {
                    int i4 = (i3 + length) / 2;
                    C0NIE c0nie = this.LIZLLL[i4];
                    if (c0nie.LIZ() > i2) {
                        length = i4 - 1;
                    } else if (((Integer) c0nie.LIZ.getRange().LIZIZ).intValue() < i2) {
                        i3 = i4 + 1;
                    } else if (c0nie.LIZ() <= i2 && ((Integer) c0nie.LIZ.getRange().LIZIZ).intValue() >= i2) {
                        return c0nie.LIZ;
                    }
                }
                return null;
            }

            @Override // X.C0NIH
            public final void LIZLLL(List<LayoutHelper> list) {
                ((LinkedList) this.LIZIZ).clear();
                ((LinkedList) this.LIZJ).clear();
                ((LinkedList) this.LIZ).clear();
                ListIterator<LayoutHelper> listIterator = list.listIterator();
                while (listIterator.hasNext()) {
                    LayoutHelper next = listIterator.next();
                    ((LinkedList) this.LIZIZ).add(next);
                    ((LinkedList) this.LIZ).add(new C0NIE(next));
                }
                while (listIterator.hasPrevious()) {
                    ((LinkedList) this.LIZJ).add(listIterator.previous());
                }
                LinkedList linkedList = (LinkedList) this.LIZ;
                C0NIE[] c0nieArr = (C0NIE[]) linkedList.toArray(new C0NIE[linkedList.size()]);
                this.LIZLLL = c0nieArr;
                Arrays.sort(c0nieArr, this.LJ);
            }
        };
        LinkedList linkedList = new LinkedList();
        C0NIH c0nih2 = this.w;
        if (c0nih2 != null) {
            Iterator<LayoutHelper> it = c0nih2.LIZIZ().iterator();
            while (it.hasNext()) {
                linkedList.add(it.next());
            }
        }
        this.w = c0nih;
        if (linkedList.size() > 0) {
            this.w.LIZLLL(linkedList);
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        onItemsChanged(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        onItemsChanged(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        onItemsChanged(recyclerView);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        super.smoothScrollToPosition(recyclerView, state, i);
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutManagerHelper
    public final int getChildMeasureSpec(int i, int i2, boolean z) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(i, 0, i2, z);
    }

    public void LJIJJ(C619560OBr c619560OBr, View view, int i) {
        showView(view);
        if (c619560OBr.LIZ.LJIIJJI != null) {
            addDisappearingView(view, i);
        } else {
            addView(view, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public final void measureChild(View view, int i, int i2) {
        calculateItemDecorationsForChild(view, this.G);
        Rect rect = this.G;
        int iUpdateSpecWithExtra = updateSpecWithExtra(i, rect.left, rect.right);
        Rect rect2 = this.G;
        view.measure(iUpdateSpecWithExtra, updateSpecWithExtra(i2, rect2.top, rect2.bottom));
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx
    public final int computeAlignOffset(View view, boolean z, boolean z2) {
        LayoutHelper layoutHelperLIZ;
        int position = getPosition(view);
        if (position != -1 && (layoutHelperLIZ = this.w.LIZ(position)) != null) {
            return layoutHelperLIZ.LJ(position - ((Integer) layoutHelperLIZ.getRange().LIZ).intValue(), z, z2, this);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public void measureChildWithMargins(View view, int i, int i2) {
        calculateItemDecorationsForChild(view, this.G);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (getOrientation() == 1) {
            int i3 = marginLayoutParams.leftMargin;
            Rect rect = this.G;
            i = updateSpecWithExtra(i, i3 + rect.left, marginLayoutParams.rightMargin + rect.right);
        }
        if (getOrientation() == 0) {
            Rect rect2 = this.G;
            i2 = updateSpecWithExtra(i2, rect2.top, rect2.bottom);
        }
        view.measure(i, i2);
    }

    public final void runPostLayout(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        int i2 = this.B - 1;
        this.B = i2;
        if (i2 <= 0) {
            this.B = 0;
            int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = findLastVisibleItemPosition();
            Iterator<LayoutHelper> it = this.w.LIZIZ().iterator();
            while (it.hasNext()) {
                try {
                    it.next().LIZ(recycler, state, iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition, i, this);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.VirtualLayoutManager", "runPostLayout", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx
    public int scrollInternalBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        Trace.beginSection("VLM scroll");
        runPreLayout(recycler, state);
        int iScrollInternalBy = 0;
        try {
            try {
                iScrollInternalBy = super.scrollInternalBy(i, recycler, state);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.VirtualLayoutManager", "scr1int1b", "java/lang/Exception", ProfileManager.VERSION);
            }
            runPostLayout(recycler, state, iScrollInternalBy);
            Trace.endSection();
            return iScrollInternalBy;
        } catch (Throwable th) {
            runPostLayout(recycler, state, iScrollInternalBy);
            throw th;
        }
    }

    public final int updateSpecWithExtra(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            return i;
        }
        if ((View.MeasureSpec.getSize(i) - i2) - i3 < 0) {
            return View.MeasureSpec.makeMeasureSpec(0, mode);
        }
        return View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - i2) - i3, mode);
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx
    public final void recycleChildren(RecyclerView.Recycler recycler, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 > i) {
            View childAt = getChildAt(i2 - 1);
            getPosition(getChildAt(i));
            getPosition(childAt);
            for (int i3 = i; i3 < i2; i3++) {
                int position = getPosition(getChildAt(i));
                if (position != -1) {
                    LayoutHelper layoutHelperLIZ = this.w.LIZ(position);
                    if (layoutHelperLIZ != null) {
                        layoutHelperLIZ.LJIIIZ(position, this, true);
                    }
                    removeAndRecycleViewAt(i, recycler);
                } else {
                    removeAndRecycleViewAt(i, recycler);
                }
            }
            return;
        }
        View childAt2 = getChildAt(i);
        getPosition(getChildAt(i2 + 1));
        getPosition(childAt2);
        while (i > i2) {
            int position2 = getPosition(getChildAt(i));
            if (position2 != -1) {
                LayoutHelper layoutHelperLIZ2 = this.w.LIZ(position2);
                if (layoutHelperLIZ2 != null) {
                    layoutHelperLIZ2.LJIIIZ(position2, this, false);
                }
                removeAndRecycleViewAt(i, recycler);
            } else {
                removeAndRecycleViewAt(i, recycler);
            }
            i--;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        onItemsChanged(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        super.onMeasure(recycler, state, i, i2);
    }

    @Override // com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx
    public final void LJIIZILJ(RecyclerView.Recycler recycler, RecyclerView.State state, C619500OBl c619500OBl, C619540OBp c619540OBp) {
        LayoutHelper layoutHelperLIZ;
        int i;
        boolean z;
        boolean z2;
        int i2 = c619500OBl.LJFF;
        this.C.LIZ = c619500OBl;
        C0NIH c0nih = this.w;
        if (c0nih == null || (layoutHelperLIZ = c0nih.LIZ(i2)) == null) {
            layoutHelperLIZ = this.E;
        }
        layoutHelperLIZ.LJFF(recycler, state, this.C, c619540OBp, this);
        this.C.LIZ = null;
        int i3 = c619500OBl.LJFF;
        if (i3 == i2) {
            c619540OBp.LIZIZ = true;
            return;
        }
        int i4 = i3 - c619500OBl.LJI;
        if (c619540OBp.LIZJ) {
            i = 0;
        } else {
            i = c619540OBp.LIZ;
        }
        Range range = new Range(Integer.valueOf(Math.min(i2, i4)), Integer.valueOf(Math.max(i2, i4)));
        int size = ((ArrayList) this.D).size();
        if (size != 0) {
            int i5 = size - 1;
            int i6 = 0;
            while (i6 <= i5) {
                int i7 = (i6 + i5) / 2;
                Range range2 = (Range) ((Pair) ((ArrayList) this.D).get(i7)).first;
                if (range2 == null) {
                    break;
                }
                if (!range2.LIZ(range.LIZ) && !range2.LIZ(range.LIZIZ)) {
                    if (range2.LIZ.compareTo(range.LIZ) >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (range2.LIZIZ.compareTo(range.LIZIZ) <= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z || !z2) {
                        if (((Integer) range2.LIZ).intValue() > ((Integer) range.LIZIZ).intValue()) {
                            i5 = i7 - 1;
                        } else if (((Integer) range2.LIZIZ).intValue() < ((Integer) range.LIZ).intValue()) {
                            i6 = i7 + 1;
                        }
                    }
                }
                if (i7 >= 0) {
                    Pair pair = (Pair) ((ArrayList) this.D).get(i7);
                    if (pair != null && ((Range) pair.first).equals(range) && ((Integer) pair.second).intValue() == i) {
                        return;
                    } else {
                        ((ArrayList) this.D).remove(i7);
                    }
                }
            }
        }
        ((ArrayList) this.D).add(Pair.create(range, Integer.valueOf(i)));
        Collections.sort(this.D, this.v);
    }

    public void layoutChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        layoutDecorated(view, i + marginLayoutParams.leftMargin, i2 + marginLayoutParams.topMargin, i3 - marginLayoutParams.rightMargin, i4 - marginLayoutParams.bottomMargin);
    }
}
