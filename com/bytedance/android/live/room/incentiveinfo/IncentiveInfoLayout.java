package com.bytedance.android.live.room.incentiveinfo;

import X.C0XNL;
import X.C1605050rlE;
import X.C1605160rlP;
import X.C1605310rle;
import X.C1605350rli;
import X.C1605360rlj;
import X.C1605420rlp;
import X.InterfaceC1605040rlD;
import X.InterfaceC1605380rll;
import X.InterfaceC1605390rlm;
import X.InterfaceC1605430rlq;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.incentiveinfo.IncentiveInfoLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class IncentiveInfoLayout extends FrameLayout {
    public boolean a;
    public int b;
    public WeakReference<View> c;
    public InterfaceC1605430rlq d;
    public Disposable e;
    public C1605360rlj f;
    public final CarouselAnimController g;
    public C1605050rlE<InterfaceC1605390rlm> h;
    public final C1605350rli i;
    public InterfaceC1605380rll<? extends Object, ? extends InterfaceC1605390rlm> j;

    public InterfaceC1605380rll<? extends Object, ? extends InterfaceC1605390rlm> getAdapter() {
        return this.j;
    }

    public final C1605050rlE<InterfaceC1605390rlm> getItemHolderPool() {
        return this.h;
    }

    public View getDisplayView() {
        WeakReference<View> weakReference = this.c;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void LIZ() {
        C1605360rlj c1605360rlj;
        InterfaceC1605430rlq interfaceC1605430rlq = this.d;
        if (interfaceC1605430rlq != null) {
            int iLIZ = interfaceC1605430rlq.LIZ();
            if (iLIZ <= 0 || (iLIZ == 1 && (c1605360rlj = this.f) != null && interfaceC1605430rlq.LIZIZ(c1605360rlj))) {
                Disposable disposable = this.e;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.e = null;
            }
            C1605360rlj c1605360rlj2 = this.f;
            if (c1605360rlj2 != null) {
                interfaceC1605430rlq.LIZJ(c1605360rlj2);
                return;
            }
        }
        Disposable disposable2 = this.e;
        if (disposable2 != null && (true ^ disposable2.isDisposed())) {
            disposable2.dispose();
        }
        this.e = null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1605420rlp;
    }

    public final void setItemHolderPool(C1605050rlE<InterfaceC1605390rlm> c1605050rlE) {
        this.h = c1605050rlE;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1605420rlp(context, attributeSet);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C1605420rlp) {
            return new C1605420rlp((ViewGroup.MarginLayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C1605420rlp((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new ViewGroup.LayoutParams(layoutParams);
    }

    public final boolean LIZIZ(Object obj) {
        View view;
        C1605420rlp c1605420rlpLIZ;
        C1605160rlP c1605160rlPLIZJ;
        WeakReference<View> weakReference = this.c;
        if (weakReference != null && (view = weakReference.get()) != null && (c1605420rlpLIZ = C1605310rle.LIZ(view)) != null) {
            InterfaceC1605390rlm interfaceC1605390rlm = c1605420rlpLIZ.LIZ;
            if (interfaceC1605390rlm != null) {
                c1605160rlPLIZJ = C1605310rle.LIZJ(interfaceC1605390rlm);
            } else {
                c1605160rlPLIZJ = null;
            }
            return Intrinsics.areEqual(c1605160rlPLIZJ, obj);
        }
        return false;
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.inc8.inc34", "com_bytedance_android_live_room_incentiveinfo_IncentiveInfoLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(int i) {
        View view;
        C1605420rlp c1605420rlpLIZ;
        InterfaceC1605390rlm interfaceC1605390rlm;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCurItemStatus, position is ");
        sb.append(i);
        ALogger.d("IncentiveInfoLayout", StringBuilderCache.release(sb));
        InterfaceC1605380rll<? extends Object, ? extends InterfaceC1605390rlm> adapter = getAdapter();
        if (adapter == null || adapter.getItemSize() <= 0) {
            return;
        }
        C1605160rlP c1605160rlPLJFF = adapter.LJFF(i);
        adapter.getItemViewType(i);
        if (!LIZIZ(c1605160rlPLJFF)) {
            return;
        }
        this.b = i;
        WeakReference<View> weakReference = this.c;
        if (weakReference != null && (view = weakReference.get()) != null && (c1605420rlpLIZ = C1605310rle.LIZ(view)) != null && (interfaceC1605390rlm = c1605420rlpLIZ.LIZ) != null) {
            adapter.LIZIZ(interfaceC1605390rlm, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdapter(InterfaceC1605380rll<? extends Object, ? extends InterfaceC1605390rlm> interfaceC1605380rll) {
        if (!Intrinsics.areEqual(this.j, interfaceC1605380rll)) {
            InterfaceC1605380rll<? extends Object, ? extends InterfaceC1605390rlm> interfaceC1605380rll2 = this.j;
            if (interfaceC1605380rll2 != null) {
                interfaceC1605380rll2.LIZ(null);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            C1605050rlE<InterfaceC1605390rlm> c1605050rlE = this.h;
            if (c1605050rlE != null) {
                int i = 0;
                do {
                    Pair pair = c1605050rlE.LIZ[i];
                    if (pair != null) {
                        InterfaceC1605390rlm interfaceC1605390rlm = (InterfaceC1605390rlm) pair.getSecond();
                        if (interfaceC1605390rlm != null) {
                            interfaceC1605390rlm.onDestroy();
                        }
                        c1605050rlE.LIZ[i] = 0;
                    }
                    i++;
                } while (i < 99);
            }
            LIZ();
            this.d = null;
            this.c = null;
            this.b = -1;
            this.j = interfaceC1605380rll;
            if (interfaceC1605380rll == null) {
                return;
            }
            interfaceC1605380rll.LIZ(this.i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0rli] */
    public IncentiveInfoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        this.g = new CarouselAnimController();
        this.i = new InterfaceC1605040rlD<Object>() { // from class: X.0rli
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1605040rlD
            public final void onChange() throws Resources.NotFoundException {
                View view;
                int itemSize;
                C1605420rlp c1605420rlpLIZ;
                InterfaceC1605390rlm interfaceC1605390rlm;
                int iS;
                InterfaceC1605380rll<? extends Object, ? extends InterfaceC1605390rlm> adapter;
                InterfaceC1605390rlm interfaceC1605390rlm2;
                C1605050rlE<InterfaceC1605390rlm> c1605050rlE;
                WeakReference<View> weakReference = this.LIZ.c;
                if (weakReference != null) {
                    view = weakReference.get();
                } else {
                    view = null;
                }
                InterfaceC1605380rll<? extends Object, ? extends InterfaceC1605390rlm> adapter2 = this.LIZ.getAdapter();
                if (adapter2 == null) {
                    adapter2 = null;
                }
                int i = 0;
                if (adapter2 != null) {
                    itemSize = adapter2.getItemSize();
                } else {
                    itemSize = 0;
                }
                if (view != null && (c1605420rlpLIZ = C1605310rle.LIZ(view)) != null) {
                    IncentiveInfoLayout incentiveInfoLayout = this.LIZ;
                    Object obj = c1605420rlpLIZ.LIZIZ;
                    if (obj == 0 || (interfaceC1605390rlm = c1605420rlpLIZ.LIZ) == null) {
                        return;
                    }
                    if (adapter2 != null) {
                        iS = adapter2.s(obj);
                    } else {
                        iS = -1;
                    }
                    if (iS < 0) {
                        incentiveInfoLayout.LIZ();
                        incentiveInfoLayout.d = null;
                        if (itemSize <= 0) {
                            ALogger.d("IncentiveInfoLayout", "carousel stop, item size is 0");
                            incentiveInfoLayout.c = null;
                            incentiveInfoLayout.b = -1;
                            Iterator<View> it = UtilityKotlinExtentionsKt.LJII(incentiveInfoLayout).iterator();
                            while (it.hasNext()) {
                                try {
                                    it.next().clearAnimation();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.r.inc8.inc34", "clealvieani1", "java/lang/Exception", ProfileManager.VERSION);
                                    ALogger.e("IncentiveInfoLayout", e);
                                }
                            }
                            for (View view2 : UtilityKotlinExtentionsKt.LJII(incentiveInfoLayout)) {
                                C1605420rlp c1605420rlpLIZ2 = C1605310rle.LIZ(view2);
                                if (c1605420rlpLIZ2 != null && (interfaceC1605390rlm2 = c1605420rlpLIZ2.LIZ) != null && (c1605050rlE = incentiveInfoLayout.h) != null) {
                                    C1605420rlp c1605420rlpLIZ3 = C1605310rle.LIZ(interfaceC1605390rlm2.getItemView());
                                    if (c1605420rlpLIZ3 != null) {
                                        c1605420rlpLIZ3.LIZ = null;
                                        c1605420rlpLIZ3.LIZIZ = null;
                                    }
                                    int iLIZ = c1605050rlE.LIZ(interfaceC1605390rlm2.getItemType(), interfaceC1605390rlm2.getSubType());
                                    if (iLIZ != -1) {
                                        c1605050rlE.LIZ[iLIZ] = 0;
                                    }
                                }
                                view2.clearAnimation();
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(incentiveInfoLayout);
                            return;
                        }
                        int i2 = incentiveInfoLayout.b + 1;
                        if (i2 >= 0 && (adapter = incentiveInfoLayout.getAdapter()) != null && i2 < adapter.getItemSize()) {
                            i = i2;
                        }
                        incentiveInfoLayout.LIZJ(i, true);
                        return;
                    }
                    if (iS == 0 && itemSize == 1) {
                        interfaceC1605390rlm.LIZIZ();
                    }
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c6  */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0rlo] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0rlj] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r14, boolean r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.incentiveinfo.IncentiveInfoLayout.LIZJ(int, boolean):void");
    }
}
