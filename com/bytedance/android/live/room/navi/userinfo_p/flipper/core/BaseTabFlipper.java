package com.bytedance.android.live.room.navi.userinfo_p.flipper.core;

import X.C0XNL;
import X.C1613010ry4;
import X.C1613840rzP;
import X.C1613880rzT;
import X.C1613900rzV;
import X.C1614000rzf;
import X.InterfaceC1612980ry1;
import X.InterfaceC1613350ryc;
import X.InterfaceC1613460ryn;
import X.InterfaceC1613490ryq;
import X.InterfaceC1613910rzW;
import X.InterfaceC1613920rzX;
import X.InterfaceC1613970rzc;
import X.InterfaceC1614010rzg;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.core.BaseTabFlipper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class BaseTabFlipper extends FrameLayout {
    public static final /* synthetic */ int l = 0;
    public int a;
    public boolean b;
    public final C1613900rzV<InterfaceC1613920rzX> c;
    public WeakReference<View> d;
    public InterfaceC1613910rzW e;
    public InterfaceC1612980ry1 f;
    public Disposable g;
    public final Lazy h;
    public final Lazy i;
    public int j;
    public InterfaceC1613460ryn<? extends Object, ? extends InterfaceC1613920rzX> k;

    public InterfaceC1613460ryn<? extends Object, ? extends InterfaceC1613920rzX> getAdapter() {
        return this.k;
    }

    public final int getCurShowPos() {
        return this.a;
    }

    public final WeakReference<View> getDisplayView() {
        return this.d;
    }

    public final InterfaceC1612980ry1 getExecutorCallback() {
        return this.f;
    }

    public final int getExpectAdapterCount() {
        return this.j;
    }

    public final boolean getFlipping() {
        return this.b;
    }

    public final Disposable getNextTabDisposable() {
        return this.g;
    }

    public final InterfaceC1613910rzW getNextTabExecutor() {
        return this.e;
    }

    public final void LIZJ() {
        LIZ();
        this.e = null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new C1613880rzT();
    }

    public InterfaceC1613970rzc getAnimController() {
        return (InterfaceC1613970rzc) this.h.getValue();
    }

    public View getCurDisplayView() {
        WeakReference<View> weakReference = this.d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final InterfaceC1613490ryq<Object> getDataObserver() {
        return (InterfaceC1613490ryq) this.i.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZJ();
        LIZIZ();
    }

    public final boolean LJI() {
        Disposable disposable;
        if (this.e == null || (disposable = this.g) == null || disposable.isDisposed()) {
            return false;
        }
        return true;
    }

    public final void LJII() {
        for (View view : UtilityKotlinExtentionsKt.LJII(this)) {
            LJIIJ(view);
            view.clearAnimation();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    public final void LJIIIIZZ() {
        InterfaceC1613460ryn<? extends Object, ? extends InterfaceC1613920rzX> adapter;
        int i = this.a + 1;
        if (i < 0 || (adapter = getAdapter()) == null || i >= adapter.getItemSize()) {
            i = 0;
        }
        LJIIIZ(i, true);
    }

    public final void LIZIZ() {
        Iterator<View> it = UtilityKotlinExtentionsKt.LJII(this).iterator();
        while (it.hasNext()) {
            try {
                it.next().clearAnimation();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.fli.co.bas104", "clealvieani1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("BaseTabFlipper", e);
            }
        }
    }

    public final void LIZ() {
        InterfaceC1612980ry1 interfaceC1612980ry1;
        InterfaceC1613910rzW interfaceC1613910rzW = this.e;
        if (interfaceC1613910rzW != null) {
            int iLIZ = interfaceC1613910rzW.LIZ();
            if (iLIZ <= 0 || (iLIZ == 1 && (interfaceC1612980ry1 = this.f) != null && interfaceC1613910rzW.LIZJ(interfaceC1612980ry1))) {
                Disposable disposable = this.g;
                if (disposable != null && (!disposable.isDisposed())) {
                    disposable.dispose();
                }
                this.g = null;
            }
            InterfaceC1612980ry1 interfaceC1612980ry12 = this.f;
            if (interfaceC1612980ry12 != null) {
                interfaceC1613910rzW.LJ(interfaceC1612980ry12);
                return;
            }
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null && (true ^ disposable2.isDisposed())) {
            disposable2.dispose();
        }
        this.g = null;
    }

    public void LIZLLL() {
        View view;
        int itemSize;
        C1613880rzT c1613880rzTLIZ;
        Object obj;
        WeakReference<View> weakReference = this.d;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        InterfaceC1613460ryn<? extends Object, ? extends InterfaceC1613920rzX> adapter = getAdapter();
        if (adapter == null) {
            adapter = null;
            itemSize = 0;
        } else {
            itemSize = adapter.getItemSize();
        }
        this.j = itemSize;
        if (view == null || (c1613880rzTLIZ = C1613840rzP.LIZ(view)) == null || (obj = c1613880rzTLIZ.LIZIZ) == 0) {
            return;
        }
        if (adapter == null || adapter.s(obj) < 0) {
            LIZJ();
            if (itemSize <= 0) {
                this.d = null;
                this.a = -1;
                LIZIZ();
                LJII();
                return;
            }
            LJIIIIZZ();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1613880rzT;
    }

    public final void setCurShowPos(int i) {
        this.a = i;
    }

    public final void setDisplayView(WeakReference<View> weakReference) {
        this.d = weakReference;
    }

    public final void setExecutorCallback(InterfaceC1612980ry1 interfaceC1612980ry1) {
        this.f = interfaceC1612980ry1;
    }

    public final void setExpectAdapterCount(int i) {
        this.j = i;
    }

    public final void setFlipping(boolean z) {
        this.b = z;
    }

    public final void setNextTabDisposable(Disposable disposable) {
        this.g = disposable;
    }

    public final void setNextTabExecutor(InterfaceC1613910rzW interfaceC1613910rzW) {
        this.e = interfaceC1613910rzW;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1613880rzT(context, attributeSet);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C1613880rzT) {
            return new C1613880rzT((ViewGroup.MarginLayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C1613880rzT((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new ViewGroup.LayoutParams(layoutParams);
    }

    public final int LJFF(View view) {
        C1613880rzT c1613880rzT;
        Object obj;
        InterfaceC1613460ryn<? extends Object, ? extends InterfaceC1613920rzX> adapter;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof C1613880rzT) && (c1613880rzT = (C1613880rzT) layoutParams) != null && (obj = c1613880rzT.LIZIZ) != 0 && (adapter = getAdapter()) != null && (numValueOf = Integer.valueOf(adapter.s(obj))) != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.fli.co.bas104", "com_bytedance_android_live_room_navi_userinfo_p_flipper_core_BaseTabFlipper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(android.view.View r9) {
        /*
            r8 = this;
            X.0rzT r0 = X.C1613840rzP.LIZ(r9)
            if (r0 == 0) goto L57
            X.0rzX r6 = r0.LIZ
            if (r6 == 0) goto L57
            X.0rzV<X.0rzX> r5 = r8.c
            r5.getClass()
            int r7 = r6.LIZIZ()
            android.view.View r0 = r6.getItemView()
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            boolean r1 = r2 instanceof X.C1613880rzT
            r0 = 0
            if (r1 == 0) goto L28
            X.0rzT r2 = (X.C1613880rzT) r2
            if (r2 == 0) goto L28
            r2.LIZ = r0
            r2.LIZIZ = r0
        L28:
            int r0 = r5.LIZIZ
            r4 = 8
            r3 = 0
            if (r0 <= 0) goto L3c
            r1 = 0
        L30:
            kotlin.Pair<java.lang.Integer, T extends X.0rzX>[] r0 = r5.LIZ
            r0 = r0[r1]
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r0.getSecond()
            if (r0 != r6) goto L5d
        L3c:
            int r0 = r5.LIZIZ
            if (r0 != 0) goto L57
        L40:
            kotlin.Pair<java.lang.Integer, T extends X.0rzX>[] r2 = r5.LIZ
            r0 = r2[r3]
            if (r0 != 0) goto L58
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r1.<init>(r0, r6)
            r2[r3] = r1
            int r0 = r5.LIZIZ
            int r0 = r0 + 1
            r5.LIZIZ = r0
        L57:
            return
        L58:
            int r3 = r3 + 1
            if (r3 >= r4) goto L57
            goto L40
        L5d:
            int r1 = r1 + 1
            if (r1 >= r4) goto L40
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.navi.userinfo_p.flipper.core.BaseTabFlipper.LJIIJ(android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdapter(InterfaceC1613460ryn<? extends Object, ? extends InterfaceC1613920rzX> interfaceC1613460ryn) {
        if (!Intrinsics.areEqual(this.k, interfaceC1613460ryn)) {
            InterfaceC1613460ryn<? extends Object, ? extends InterfaceC1613920rzX> interfaceC1613460ryn2 = this.k;
            if (interfaceC1613460ryn2 != null) {
                interfaceC1613460ryn2.v(null);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            C1613900rzV<InterfaceC1613920rzX> c1613900rzV = this.c;
            c1613900rzV.getClass();
            int i = 0;
            do {
                c1613900rzV.LIZ[i] = 0;
                i++;
            } while (i < 8);
            c1613900rzV.LIZIZ = 0;
            LIZJ();
            this.d = null;
            this.a = -1;
            this.k = interfaceC1613460ryn;
            this.j = 0;
            if (interfaceC1613460ryn == null) {
                return;
            }
            this.j = interfaceC1613460ryn.getItemSize();
            interfaceC1613460ryn.v(getDataObserver());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseTabFlipper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LJ(InterfaceC1613920rzX enterHolder, final View enterView) {
        Intrinsics.checkNotNullParameter(enterHolder, "enterHolder");
        Intrinsics.checkNotNullParameter(enterView, "enterView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start executeNextTabJob,the flipper data is:");
        sb.append(C1613840rzP.LIZIZ(enterView));
        ALogger.i("BaseTabFlipper", StringBuilderCache.release(sb));
        LIZJ();
        if (this.b) {
            final InterfaceC1613910rzW interfaceC1613910rzWLJFF = enterHolder.LJFF();
            InterfaceC1612980ry1 interfaceC1612980ry1 = new InterfaceC1612980ry1() { // from class: X.0rzR
                @Override // X.InterfaceC1612980ry1
                public final void LIZ() {
                    View view;
                    interfaceC1613910rzWLJFF.LIZLLL();
                    InterfaceC1613350ryc interfaceC1613350rycLIZIZ = C1613840rzP.LIZIZ(enterView);
                    if (Intrinsics.areEqual(this.getNextTabExecutor(), interfaceC1613910rzWLJFF)) {
                        WeakReference<View> displayView = this.getDisplayView();
                        if (displayView != null) {
                            view = displayView.get();
                        } else {
                            view = null;
                        }
                        if (Intrinsics.areEqual(view, enterView)) {
                            this.LJIIIIZZ();
                            return;
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("don't execute next because the executor has changed.");
                    sb2.append(interfaceC1613350rycLIZIZ);
                    ALogger.i("BaseTabFlipper", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("curPos:");
                    sb3.append(this.getCurShowPos());
                    sb3.append("\tthe fipperData");
                    sb3.append(interfaceC1613350rycLIZIZ);
                    sb3.append("\tisAutoFlip:");
                    sb3.append(this.getFlipping());
                    sb3.append("\tisExecutingNext:");
                    sb3.append(this.LJI());
                    ALogger.i("BaseTabFlipper", StringBuilderCache.release(sb3));
                }
            };
            interfaceC1613910rzWLJFF.LIZIZ(interfaceC1612980ry1);
            this.f = interfaceC1612980ry1;
            this.e = interfaceC1613910rzWLJFF;
            this.g = interfaceC1613910rzWLJFF.execute();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0rzU] */
    public final void LJIIIZ(int i, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        InterfaceC1613920rzX interfaceC1613920rzX;
        ViewGroup.LayoutParams layoutParams2;
        final InterfaceC1613920rzX interfaceC1613920rzX2;
        InterfaceC1613350ryc interfaceC1613350rycLIZJ;
        View itemView;
        ViewGroup viewGroup;
        C1613880rzT c1613880rzT;
        View view;
        C1613880rzT c1613880rzT2;
        C1613880rzT c1613880rzT3;
        InterfaceC1613920rzX interfaceC1613920rzX3;
        View view2;
        InterfaceC1613460ryn<? extends Object, ? extends InterfaceC1613920rzX> adapter = getAdapter();
        if (adapter == null) {
            return;
        }
        int itemSize = adapter.getItemSize();
        if (itemSize <= 0) {
            ALogger.d("BaseTabFlipper", "当前没有数据要展示");
            return;
        }
        if (itemSize != this.j) {
            ALogger.e("BaseTabFlipper", "数据更新不符合预期");
        }
        this.a = i;
        if (i < 0 || i >= itemSize) {
            ALogger.d("BaseTabFlipper", "wanna show but position is invalidate：" + i);
            this.a = 0;
        }
        InterfaceC1613460ryn<? extends Object, ? extends InterfaceC1613920rzX> adapter2 = getAdapter();
        if (adapter2 != null) {
            int itemSize2 = adapter2.getItemSize();
            int i2 = this.a;
            if (i2 >= 0 && i2 < itemSize2) {
                C1613010ry4 c1613010ry4LJFF = adapter2.LJFF(i2);
                WeakReference<View> weakReference = this.d;
                if (weakReference != null && (view2 = weakReference.get()) != null) {
                    layoutParams = view2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof C1613880rzT) && (c1613880rzT3 = (C1613880rzT) layoutParams) != null && (interfaceC1613920rzX3 = c1613880rzT3.LIZ) != null && interfaceC1613920rzX3.LIZIZ() == adapter2.getItemViewType(i2) && Intrinsics.areEqual(c1613880rzT3.LIZIZ, c1613010ry4LJFF)) {
                    ALogger.d("BaseTabFlipper", "将要轮播的view已经在展示了");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show pos:");
                sb.append(this.a);
                ALogger.d("BaseTabFlipper", StringBuilderCache.release(sb));
                int itemViewType = adapter2.getItemViewType(i2);
                int itemSize3 = adapter2.getItemSize();
                C1613900rzV<InterfaceC1613920rzX> c1613900rzV = this.c;
                c1613900rzV.getClass();
                int i3 = 7;
                while (c1613900rzV.LIZIZ > 0) {
                    Pair pair = c1613900rzV.LIZ[i3];
                    if (pair != null && ((Number) pair.getFirst()).intValue() == itemViewType) {
                        InterfaceC1613920rzX interfaceC1613920rzX4 = (InterfaceC1613920rzX) pair.getSecond();
                        c1613900rzV.LIZ[i3] = 0;
                        c1613900rzV.LIZIZ--;
                        interfaceC1613920rzX = interfaceC1613920rzX4;
                        break;
                    }
                    i3--;
                    if (i3 < 0) {
                        break;
                    }
                }
                interfaceC1613920rzX = null;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("obtainTabHolder from pool.the holder is ");
                sb2.append(interfaceC1613920rzX);
                ALogger.d("BaseTabFlipper", StringBuilderCache.release(sb2));
                final InterfaceC1613920rzX interfaceC1613920rzX5 = interfaceC1613920rzX;
                if (interfaceC1613920rzX == null) {
                    CommonTabHolder commonTabHolderT = adapter2.t(itemViewType, this);
                    commonTabHolderT.LIZJ(itemViewType);
                    commonTabHolderT.c.getParent();
                    commonTabHolderT.LJIIJJI();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("obtainTabHolder from onCreateHolder.the holder is ");
                    sb3.append(commonTabHolderT);
                    ALogger.d("BaseTabFlipper", StringBuilderCache.release(sb3));
                    interfaceC1613920rzX5 = commonTabHolderT;
                }
                View itemView2 = interfaceC1613920rzX5.getItemView();
                ViewGroup.LayoutParams layoutParams3 = itemView2.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = generateDefaultLayoutParams();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView2, layoutParams3);
                } else if (!(layoutParams3 instanceof C1613880rzT)) {
                    layoutParams3 = generateLayoutParams(layoutParams3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView2, layoutParams3);
                }
                if ((layoutParams3 instanceof C1613880rzT) && (c1613880rzT2 = (C1613880rzT) layoutParams3) != null) {
                    c1613880rzT2.LIZIZ = c1613010ry4LJFF;
                    c1613880rzT2.LIZ = interfaceC1613920rzX5;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("bind holder itemView's layout params data.the itemView:");
                    sb4.append(interfaceC1613920rzX5.getItemView());
                    sb4.append(".the itemData:");
                    sb4.append(c1613010ry4LJFF);
                    sb4.append('.');
                    ALogger.d("BaseTabFlipper", StringBuilderCache.release(sb4));
                }
                WeakReference<View> weakReference2 = this.d;
                if (weakReference2 != null && (view = weakReference2.get()) != null) {
                    layoutParams2 = view.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                if ((layoutParams2 instanceof C1613880rzT) && (c1613880rzT = (C1613880rzT) layoutParams2) != null) {
                    interfaceC1613920rzX2 = c1613880rzT.LIZ;
                } else {
                    interfaceC1613920rzX2 = null;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("the exit holder:");
                if (interfaceC1613920rzX2 != null) {
                    interfaceC1613350rycLIZJ = C1613840rzP.LIZJ(interfaceC1613920rzX2);
                } else {
                    interfaceC1613350rycLIZJ = null;
                }
                sb5.append(interfaceC1613350rycLIZJ);
                sb5.append("\tthe enter holder:");
                sb5.append(C1613840rzP.LIZJ(interfaceC1613920rzX5));
                ALogger.d("BaseTabFlipper", StringBuilderCache.release(sb5));
                final View itemView3 = interfaceC1613920rzX5.getItemView();
                ViewParent parent = itemView3.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null && (!Intrinsics.areEqual(viewGroup, this))) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, itemView3);
                }
                addView(itemView3);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("cur childCount is ");
                sb6.append(getChildCount());
                ALogger.d("BaseTabFlipper", StringBuilderCache.release(sb6));
                for (View view3 : UtilityKotlinExtentionsKt.LJII(this)) {
                    if (interfaceC1613920rzX2 != null) {
                        itemView = interfaceC1613920rzX2.getItemView();
                    } else {
                        itemView = null;
                    }
                    if (!Intrinsics.areEqual(view3, itemView) && !Intrinsics.areEqual(view3, itemView3)) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("remove extra view and its data is :");
                        sb7.append(C1613840rzP.LIZIZ(view3));
                        ALogger.d("BaseTabFlipper", StringBuilderCache.release(sb7));
                        Intrinsics.checkNotNullParameter(view3, "view");
                        LJIIJ(view3);
                        view3.clearAnimation();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, view3);
                    }
                }
                adapter2.u(interfaceC1613920rzX5, i2);
                LIZ();
                InterfaceC1613970rzc animController = getAnimController();
                if (z && animController.LIZ(new C1614000rzf(itemSize3, LJFF(itemView3), interfaceC1613920rzX2, interfaceC1613920rzX5)) && animController != 0) {
                    ALogger.d("BaseTabFlipper", "doAnim");
                    this.d = new WeakReference<>(itemView3);
                    animController.LIZIZ(interfaceC1613920rzX2, interfaceC1613920rzX5, new InterfaceC1614010rzg() { // from class: X.0rzU
                        @Override // X.InterfaceC1614010rzg
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC1614010rzg
                        public final void onEnterEnd() {
                            this.LJ(interfaceC1613920rzX5, itemView3);
                        }

                        @Override // X.InterfaceC1614010rzg
                        public final void onEnterStart() {
                            this.setDisplayView(new WeakReference<>(itemView3));
                        }

                        @Override // X.InterfaceC1614010rzg
                        public final void LIZIZ() {
                            final View itemView4;
                            InterfaceC1613920rzX interfaceC1613920rzX6 = interfaceC1613920rzX2;
                            if (interfaceC1613920rzX6 != null && (itemView4 = interfaceC1613920rzX6.getItemView()) != null) {
                                final BaseTabFlipper baseTabFlipper = this;
                                TimonTransmit.android_view_View_post(baseTabFlipper, new Runnable() { // from class: X.0rzS
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        View view4;
                                        View view5 = itemView4;
                                        WeakReference<View> displayView = baseTabFlipper.getDisplayView();
                                        if (displayView != null) {
                                            view4 = displayView.get();
                                        } else {
                                            view4 = null;
                                        }
                                        boolean z2 = !Intrinsics.areEqual(view5, view4);
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("remove view onExitEnd.the view index:");
                                        sb8.append(baseTabFlipper.indexOfChild(itemView4));
                                        sb8.append("， should release:");
                                        sb8.append(z2);
                                        ALogger.d("BaseTabFlipper", StringBuilderCache.release(sb8));
                                        if (z2) {
                                            BaseTabFlipper baseTabFlipper2 = baseTabFlipper;
                                            View view6 = itemView4;
                                            baseTabFlipper2.getClass();
                                            Intrinsics.checkNotNullParameter(view6, "view");
                                            baseTabFlipper2.LJIIJ(view6);
                                            view6.clearAnimation();
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(baseTabFlipper2, view6);
                                        }
                                    }
                                });
                            }
                        }
                    });
                    return;
                }
                ALogger.d("BaseTabFlipper", "undoAnim");
                if (interfaceC1613920rzX2 != null) {
                    View view4 = interfaceC1613920rzX2.getItemView();
                    Intrinsics.checkNotNullParameter(view4, "view");
                    LJIIJ(view4);
                    view4.clearAnimation();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, view4);
                }
                this.d = new WeakReference<>(itemView3);
                LJ(interfaceC1613920rzX5, itemView3);
                return;
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("the position is invalidate:");
            sb8.append(i2);
            sb8.append(" and the item size is ");
            sb8.append(itemSize2);
            ALogger.e("BaseTabFlipper", StringBuilderCache.release(sb8));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTabFlipper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.b = true;
        this.c = new C1613900rzV<>();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(44));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 51));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0405d7});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = typedArrayObtainStyledAttributes.getBoolean(0, true);
    }
}
