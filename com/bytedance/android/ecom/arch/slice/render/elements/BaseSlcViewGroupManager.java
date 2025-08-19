package com.bytedance.android.ecom.arch.slice.render.elements;

import X.C1885230z38;
import X.C359450DwK;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcItemView;
import com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS16S0102000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public abstract class BaseSlcViewGroupManager<VType extends ViewGroup> extends BaseSlcViewManager<VType> implements ISlcViewGroupManager {
    public List<SlcElement> H4;
    public final List<BaseSlcViewManager<?>> I4;
    public boolean J4;
    public boolean K4;
    public boolean L4;

    public void LJIJ() {
    }

    public void LJIJI(BaseSlcViewManager<?> baseSlcViewManager) {
    }

    public int getChildOffsetX() {
        return 0;
    }

    public int getChildOffsetY() {
        return 0;
    }

    public final boolean isFlexContainer() {
        return this.J4;
    }

    public ViewGroup onGetRealContainer() {
        return getView();
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewGroupManager
    public final int getChildCount() {
        return ((ArrayList) this.I4).size();
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final String LJFF() {
        String strLJ = LJ();
        if (strLJ.length() == 0) {
            for (BaseSlcViewManager<?> baseSlcViewManager : this.I4) {
                if (!Intrinsics.areEqual(baseSlcViewManager.LJIIJ(), Boolean.TRUE)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLJ);
                    sb.append(baseSlcViewManager.LJFF());
                    strLJ = StringBuilderCache.release(sb);
                }
            }
        }
        return strLJ;
    }

    public final void setFlexContainer(boolean z) {
        this.J4 = z;
    }

    public BaseSlcViewGroupManager(SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext);
        this.I4 = new ArrayList();
        this.J4 = true;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewGroupManager
    public final BaseSlcViewManager<?> getChildAt(final int i) {
        if (i >= 0 && i < getChildCount()) {
            return (BaseSlcViewManager) ((ArrayList) this.I4).get(i);
        }
        SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager.getChildAt.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getChildAt(");
                sb.append(i);
                sb.append("), childCount == ");
                sb.append(BaseSlcViewGroupManager.this.getChildCount());
                return StringBuilderCache.release(sb);
            }
        });
        return null;
    }

    public final void LJIJJLI(ViewGroup viewGroup) {
        for (int childCount = this.f.getChildCount() - 1; childCount <= 0; childCount++) {
            this.f.removeChildAt(childCount);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        Iterator it = ((ArrayList) this.I4).iterator();
        while (it.hasNext()) {
            BaseSlcViewManager baseSlcViewManager = (BaseSlcViewManager) it.next();
            baseSlcViewManager.setParent$slice_render_release(null);
            baseSlcViewManager.dispatchDetachFromParent$slice_render_release();
        }
        ((ArrayList) this.I4).clear();
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public void dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        int actionMasked;
        if (motionEvent != null) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                BaseSlcViewManager<?> childAt = getChildAt(i);
                if (childAt != null && (view = childAt.getView()) != null && (((actionMasked = motionEvent.getActionMasked()) != 0 && actionMasked != 5) || (SlcViewExtensionsKt.LIZ(view) && SlcViewExtensionsKt.LJI(view, motionEvent)))) {
                    childAt.dispatchTouchEvent(motionEvent);
                }
            }
            super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final BaseSlcViewManager<?> findViewManagerBySliceKey$slice_render_release(String str) {
        BaseSlcViewManager<?> baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release = super.findViewManagerBySliceKey$slice_render_release(str);
        if (baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release != null) {
            return baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release;
        }
        int size = this.I4.size();
        for (int i = 0; i < size; i++) {
            BaseSlcViewManager<?> baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release2 = ((BaseSlcViewManager) ((ArrayList) this.I4).get(i)).findViewManagerBySliceKey$slice_render_release(str);
            if (baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release2 != null) {
                return baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release2;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public void onAfterInitView(SlcElement slcElement) {
        List<SlcElement> elements;
        super.onAfterInitView(slcElement);
        if (slcElement != null && (elements = slcElement.getElements()) != null && !elements.isEmpty()) {
            if (getTemplateContext().isPreloading || !getTemplateContext().getRenderContext().getEnableLazyAddChildren()) {
                onAddChildren(elements, false);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.util.ArrayList] */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C1885230z38 LIZIZ(MotionEvent motionEvent) {
        boolean z;
        ISlcViewManager slcViewManager;
        int childCount = getChildCount();
        if (childCount > 0) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = null;
            int i = 0;
            if (getView() instanceof SlcYogaLayout) {
                VType view = getView();
                if (view != null) {
                    ArrayList<View> arrayListLIZIZ = ((SlcYogaLayout) view).LIZIZ();
                    if (arrayListLIZIZ != null) {
                        int size = arrayListLIZIZ.size();
                        ?? arrayList = new ArrayList(size);
                        for (int i2 = 0; i2 < size; i2++) {
                            View view2 = (View) CollectionsKt___CollectionsKt.getOrNull(arrayListLIZIZ, i2);
                            if (view2 != null) {
                                slcViewManager = SlcViewExtensionsKt.getSlcViewManager(view2);
                            } else {
                                slcViewManager = null;
                            }
                            if ((slcViewManager instanceof BaseSlcViewManager) && slcViewManager != null) {
                                arrayList.add(slcViewManager);
                            }
                        }
                        objectRef.element = arrayList;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout");
                }
            }
            if (objectRef.element == 0) {
                int childCount2 = getChildCount();
                ?? arrayList2 = new ArrayList(childCount2);
                for (int i3 = childCount2 - 1; i3 >= 0; i3--) {
                    BaseSlcViewManager<?> childAt = getChildAt(i3);
                    if (childAt != null) {
                        arrayList2.add(childAt);
                    }
                }
                objectRef.element = arrayList2;
            }
            if (((List) objectRef.element).size() == getChildCount()) {
                z = true;
            } else {
                z = false;
            }
            SlcDebug.LIZ(z, null, new ALambdaS532S0200000_7(this, objectRef, 18));
            List list = (List) objectRef.element;
            do {
                BaseSlcViewManager baseSlcViewManager = (BaseSlcViewManager) CollectionsKt___CollectionsKt.getOrNull(list, i);
                if (baseSlcViewManager != null) {
                    if ((!Intrinsics.areEqual(baseSlcViewManager.LJIIJ(), Boolean.TRUE)) && SlcViewExtensionsKt.LIZ(baseSlcViewManager.getView()) && SlcViewExtensionsKt.LJFF(motionEvent.getRawX(), motionEvent.getRawY(), baseSlcViewManager.getView())) {
                        float scrollX = getView().getScrollX() - baseSlcViewManager.f.getLayoutX();
                        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(getView()) - baseSlcViewManager.f.getLayoutY();
                        motionEvent.offsetLocation(scrollX, fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                        C1885230z38 c1885230z38LIZIZ = baseSlcViewManager.LIZIZ(motionEvent);
                        motionEvent.offsetLocation(-scrollX, -fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                        if (c1885230z38LIZIZ != null) {
                            return c1885230z38LIZIZ;
                        }
                    }
                } else {
                    SlcDebug.assertNotPossible(null, new ALambdaS16S0102000_7(this, i, childCount, 0));
                }
                i++;
            } while (i < childCount);
        }
        return super.LIZIZ(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0113 A[PHI: r4
      0x0113: PHI (r4v2 java.util.List<com.bytedance.android.ecom.arch.slice.render.SlcElement>) = 
      (r4v1 java.util.List<com.bytedance.android.ecom.arch.slice.render.SlcElement>)
      (r4v6 java.util.List<com.bytedance.android.ecom.arch.slice.render.SlcElement>)
     binds: [B:55:0x00ad, B:21:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015b  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAfterBindSelf(java.util.Map<java.lang.String, ? extends java.lang.Object> r10) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager.onAfterBindSelf(java.util.Map):void");
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager, com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager
    public void collectStorageWithKey(String str, ArrayList<Object> arrayList) {
        super.collectStorageWithKey(str, arrayList);
        if (isHidden()) {
            return;
        }
        Iterator<BaseSlcViewManager<?>> it = this.I4.iterator();
        while (it.hasNext()) {
            it.next().collectStorageWithKey(str, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void removeChildAtInternal(android.view.ViewGroup r5, int r6) {
        /*
            r4 = this;
            java.util.List<com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?>> r0 = r4.I4
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r2 = r0.get(r6)
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager r2 = (com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager) r2
            boolean r0 = r4.K4
            r3 = 0
            if (r0 != 0) goto L4b
            android.view.View r1 = r2.getView()
            android.view.View r0 = r5.getChildAt(r6)
            if (r0 == 0) goto L49
            if (r1 == 0) goto L5f
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L49
            r0 = 1
        L22:
            com.bytedance.android.ecom.arch.slice.debug.SlcDebug.LIZ(r0, r3, r3)
        L25:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(r5, r6)
            java.util.List<com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?>> r0 = r4.I4
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r6)
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager r0 = (com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager) r0
            r0.setParent$slice_render_release(r3)
            java.util.List<com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?>> r0 = r4.I4
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.remove(r6)
            boolean r0 = r4.J4
            if (r0 == 0) goto L45
            com.facebook.yoga.YogaNode r0 = r4.f
            r0.removeChildAt(r6)
        L45:
            r2.dispatchDetachFromParent$slice_render_release()
            return
        L49:
            r0 = 0
            goto L22
        L4b:
            android.view.View r0 = r2.getView()
            android.view.ViewParent r1 = r0.getParent()
            android.view.View r0 = r5.getChildAt(r6)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            com.bytedance.android.ecom.arch.slice.debug.SlcDebug.LIZ(r0, r3, r3)
            goto L25
        L5f:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.Object"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager.removeChildAtInternal(android.view.ViewGroup, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAddChildren(final java.util.List<com.bytedance.android.ecom.arch.slice.render.SlcElement> r10, boolean r11) {
        /*
            r9 = this;
            android.view.ViewGroup r5 = r9.onGetRealContainer()
            java.util.List<com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?>> r0 = r9.I4
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            int r0 = r5.getChildCount()
            r6 = 0
            if (r1 == r0) goto L2c
            com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext r0 = r9.getTemplateContext()
            com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext r0 = r0.getRenderContext()
            boolean r0 = r0.fixForceFilterDisplayNone
            if (r0 == 0) goto L2c
            kotlin.jvm.internal.ALambdaS532S0200000_7 r1 = new kotlin.jvm.internal.ALambdaS532S0200000_7
            r0 = 19
            r1.<init>(r9, r5, r0)
            com.bytedance.android.ecom.arch.slice.debug.SlcDebug.assertNotPossible(r6, r1)
            r9.LJIJJLI(r5)
        L2c:
            java.util.List<com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?>> r0 = r9.I4
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L45
            r2 = 0
            if (r11 != 0) goto L69
            java.util.List<com.bytedance.android.ecom.arch.slice.render.SlcElement> r0 = r9.H4
            if (r0 == 0) goto L69
            if (r10 == 0) goto Lb6
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L69
        L45:
            r9.LJIIZILJ(r10, r5)
        L48:
            java.util.List<com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?>> r0 = r9.I4
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            int r0 = r10.size()
            if (r1 == r0) goto L5f
            kotlin.jvm.internal.ALambdaS281S0300000_7 r1 = new kotlin.jvm.internal.ALambdaS281S0300000_7
            r0 = 5
            r1.<init>(r9, r5, r10, r0)
            com.bytedance.android.ecom.arch.slice.debug.SlcDebug.assertNotPossible(r6, r1)
        L5f:
            r9.H4 = r10
            boolean r0 = r9.L4
            if (r0 == 0) goto L68
            r9.LJIJ()
        L68:
            return
        L69:
            java.util.List<com.bytedance.android.ecom.arch.slice.render.SlcElement> r1 = r9.H4     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            long r7 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            X.0CiY r0 = new X.0CiY     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            if (r1 != 0) goto L77
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
        L77:
            r0.<init>(r1, r10)     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            androidx.recyclerview.widget.DiffUtil$DiffResult r1 = androidx.recyclerview.widget.DiffUtil.calculateDiff(r0, r2)     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            X.0Cbe r0 = new X.0Cbe     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            r0.<init>(r9, r5, r10)     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            X.C321130Cbc.LIZ(r1, r0)     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext r0 = r9.getTemplateContext()     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            com.bytedance.android.ecom.arch.slice.render.event.SlcPerfManager r0 = r0._perfManager     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            long r3 = r3 - r7
            X.0zKt r2 = r0.LIZIZ     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            long r0 = r2.LJIIIIZZ     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            long r0 = r0 + r3
            r2.LJIIIIZZ = r0     // Catch: java.lang.IndexOutOfBoundsException -> L99 java.lang.Throwable -> Lbe
            goto Lb2
        L99:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.eco.arc.sl.ren.ele.BaseSlcViewGroupManager"
            java.lang.String r2 = "onAddChildren"
            java.lang.String r1 = "java/lang/IndexOutOfBoundsException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lbe
            kotlin.jvm.internal.ALambdaS532S0200000_7 r1 = new kotlin.jvm.internal.ALambdaS532S0200000_7     // Catch: java.lang.Throwable -> Lbe
            r0 = 20
            r1.<init>(r9, r4, r0)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.android.ecom.arch.slice.debug.SlcDebug.assertNotPossible(r4, r1)     // Catch: java.lang.Throwable -> Lbe
            r9.LJIJJLI(r5)     // Catch: java.lang.Throwable -> Lbe
        Lb2:
            r9.LJIIZILJ(r10, r5)
            goto L48
        Lb6:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.Object"
            r1.<init>(r0)
            throw r1
        Lbe:
            r0 = move-exception
            r9.LJIIZILJ(r10, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager.onAddChildren(java.util.List, boolean):void");
    }

    public final void LJIIZILJ(List list, ViewGroup viewGroup) {
        String type;
        Integer numValueOf;
        Boolean boolValueOf;
        String type2;
        SlcElement element;
        List<SlcElement> elements;
        SlcElement element2;
        List<SlcElement> elements2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Integer numValueOf2 = null;
        if (((ArrayList) this.I4).isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                try {
                    LJIILLIIL(viewGroup, getTemplateContext().createByType(((SlcElement) list.get(i)).getType(), true), -1);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.ele.BaseSlcViewGroupManager", "initSlcElements", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OutOfBounds:");
                    sb.append(th);
                    sb.append(':');
                    sb.append(getTemplateContext().getTemplateName());
                    sb.append(',');
                    SlcElement element3 = getElement();
                    if (element3 != null) {
                        type = element3.getType();
                    } else {
                        type = null;
                    }
                    sb.append(type);
                    sb.append(',');
                    SlcElement element4 = getElement();
                    if (element4 != null && (elements2 = element4.getElements()) != null) {
                        numValueOf = Integer.valueOf(elements2.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(",bindCount:");
                    sb.append(getTemplateContext().getBindCount$slice_render_release());
                    sb.append(",failCount:");
                    sb.append(getTemplateContext().getBindFailCount$slice_render_release());
                    sb.append(",hitViewCache:");
                    sb.append(getTemplateContext().isCreateByPreload);
                    sb.append(",childCount:");
                    sb.append(list.size());
                    sb.append(",childHasFor:");
                    SlcElement element5 = getElement();
                    if (element5 != null) {
                        boolValueOf = Boolean.valueOf(element5.childrenHasFor);
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    sb.append(",parent:");
                    BaseSlcViewGroupManager<?> parent = getParent();
                    if (parent != null && (element2 = parent.getElement()) != null) {
                        type2 = element2.getType();
                    } else {
                        type2 = null;
                    }
                    sb.append(type2);
                    sb.append(',');
                    BaseSlcViewGroupManager<?> parent2 = getParent();
                    if (parent2 != null && (element = parent2.getElement()) != null && (elements = element.getElements()) != null) {
                        numValueOf2 = Integer.valueOf(elements.size());
                    }
                    sb.append(numValueOf2);
                    SlcDebug.ensureNotReachHere(th, StringBuilderCache.release(sb));
                    throw th;
                }
            }
        }
        if (viewGroup.getChildCount() != getChildCount() || getChildCount() != list.size()) {
            SlcDebug.assertNotPossible(null, new ALambdaS281S0300000_7(this, viewGroup, list, 4));
        }
        int size2 = ((ArrayList) this.I4).size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((BaseSlcViewManager) ((ArrayList) this.I4).get(i2)).initView$slice_render_release((SlcElement) list.get(i2));
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        getTemplateContext()._perfManager.LIZIZ.LJIIIZ += jElapsedRealtime2 - jElapsedRealtime;
    }

    public final void LJIILLIIL(ViewGroup viewGroup, BaseSlcViewManager<?> baseSlcViewManager, int i) {
        if (i < 0) {
            i = getChildCount();
        }
        ((ArrayList) this.I4).add(i, baseSlcViewManager);
        if (this.J4) {
            this.f.setMeasureFunction(null);
            this.f.addChildAt(baseSlcViewManager.f, i);
        }
        baseSlcViewManager.setParent$slice_render_release(this);
        if (!this.K4) {
            View view = baseSlcViewManager.getView();
            if (!C359450DwK.LIZ.booleanValue()) {
                viewGroup.addView(view, i);
                return;
            }
            long jNanoTime = System.nanoTime();
            viewGroup.addView(view, i);
            getTemplateContext()._perfManager.LIZIZ.LJI += System.nanoTime() - jNanoTime;
            return;
        }
        SlcItemView slcItemView = new SlcItemView(viewGroup.getContext(), null);
        slcItemView.setRootViewManager(baseSlcViewManager);
        if (!C359450DwK.LIZ.booleanValue()) {
            viewGroup.addView(slcItemView, i);
            return;
        }
        long jNanoTime2 = System.nanoTime();
        viewGroup.addView(slcItemView, i);
        getTemplateContext()._perfManager.LIZIZ.LJI += System.nanoTime() - jNanoTime2;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public void applyLayout(int i, int i2, int i3, int i4) {
        super.applyLayout(i, i2, i3, i4);
        if (getView().getVisibility() != 8 && this.J4) {
            int childOffsetX = getChildOffsetX();
            int childOffsetY = getChildOffsetY();
            int size = this.I4.size();
            for (int i5 = 0; i5 < size; i5++) {
                BaseSlcViewManager<?> baseSlcViewManager = (BaseSlcViewManager) ((ArrayList) this.I4).get(i5);
                int iRound = Math.round(childOffsetX + baseSlcViewManager.f.getLayoutX());
                int iRound2 = Math.round(childOffsetY + baseSlcViewManager.f.getLayoutY());
                LJIJJ(baseSlcViewManager, iRound, iRound2, iRound + Math.round(baseSlcViewManager.f.getLayoutWidth()), iRound2 + Math.round(baseSlcViewManager.f.getLayoutHeight()));
            }
        }
    }

    public void LJIJJ(BaseSlcViewManager<?> baseSlcViewManager, int i, int i2, int i3, int i4) {
        baseSlcViewManager.applyLayout(i, i2, i3, i4);
    }
}
