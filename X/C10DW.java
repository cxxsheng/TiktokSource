package X;

import Y.ASListenerS26S0100000_38;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10DW, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10DW extends FrameLayout implements InterfaceC192314105l {
    public final C192304105b a;
    public final ViewStub b;
    public View c;
    public RecyclerView d;
    public Function0<Unit> e;
    public Function0<Unit> f;
    public C10DX g;
    public boolean h;
    public final C783620Uhp i;
    public final C192307105e j;

    @Override // X.InterfaceC192314105l
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC192314105l
    public final boolean isInit() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC192314105l
    public final void LIZ() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    @Override // X.InterfaceC192314105l
    public final void LIZIZ() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.smoothScrollBy(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + this.a.LIZ, 0);
        }
    }

    public void setScrollable(boolean z) {
        this.h = z;
    }

    @Override // X.InterfaceC192314105l
    public void setOnScrollChangedListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
    }

    @Override // X.InterfaceC192314105l
    public void setOnScrollListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }

    @Override // X.InterfaceC192314105l
    public void setAdapter(RecyclerView.Adapter<?> recUserAdapter) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(recUserAdapter, "recUserAdapter");
        if (isInit() && (recyclerView = this.d) != null) {
            recyclerView.setAdapter(recUserAdapter);
        }
    }

    @Override // X.InterfaceC192314105l
    public void setRecommendCardAnimationStatus(boolean z) {
        if (this.g == null) {
            ViewParent parent = getParent();
            while (true) {
                if (parent == null) {
                    break;
                }
                if (parent instanceof C10DX) {
                    this.g = (C10DX) parent;
                    break;
                }
                parent = parent.getParent();
            }
        }
        C10DX c10dx = this.g;
        if (c10dx != null) {
            c10dx.setVerticalAnimationStatus(z);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.se.rec77", "com_ss_android_ugc_aweme_recuser_service_RecUserHorizontalListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        ViewParent parent;
        C10DX c10dx;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.a.LJ.LIZ) {
            if (this.g == null) {
                ViewParent parent2 = getParent();
                while (true) {
                    if (parent2 == null) {
                        break;
                    }
                    if (parent2 instanceof C10DX) {
                        this.g = (C10DX) parent2;
                        break;
                    }
                    parent2 = parent2.getParent();
                }
            }
            Integer numValueOf = Integer.valueOf(ev.getAction());
            if (numValueOf != null) {
                if (numValueOf.intValue() != 0 && numValueOf.intValue() != 5) {
                    if ((numValueOf.intValue() == 6 || numValueOf.intValue() == 1) && (c10dx = this.g) != null) {
                        c10dx.LIZJ(this);
                    }
                } else {
                    C10DX c10dx2 = this.g;
                    if (c10dx2 != null) {
                        c10dx2.LIZ(this);
                    }
                }
            }
            if (!C19512111Fk.LIZIZ.profileOutExpService().LIZIZ() && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true ^ (getParent() instanceof RecyclerView));
            }
            return super.dispatchTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10DW(Context context, C192304105b config) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        ViewStub viewStub = new ViewStub(context);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d44bb);
        viewStub.setInflatedId(R.id.ofn);
        addView(viewStub);
        this.b = viewStub;
        this.h = true;
        this.i = config.LJFF;
        this.j = config.LJI;
    }

    @Override // X.InterfaceC192314105l
    public final void LIZJ(RecyclerView.Adapter<?> recUserAdapter, Function1<? super Context, ? extends RecyclerView> function1) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        RecyclerView recyclerViewInvoke;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        String str;
        SimpleItemAnimator simpleItemAnimator;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        TextView textView;
        Intrinsics.checkNotNullParameter(recUserAdapter, "recUserAdapter");
        if (isInit()) {
            return;
        }
        View viewInflate = this.b.inflate();
        this.c = viewInflate;
        final AttributeSet attributeSet = null;
        if (viewInflate != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._230_res_0x7f0abcc4)) != null) {
            if (this.i.LIZ) {
                textView.setTypeface(Typeface.DEFAULT_BOLD);
            }
            Pair<Integer, Float> pair = this.i.LIZIZ;
            textView.setTextSize(pair.getFirst().intValue(), pair.getSecond().floatValue());
            textView.setTextColor(this.i.LIZJ);
            textView.setText(this.i.LJ);
        }
        View view = this.c;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uob)) != null) {
            ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this.i.LIZLLL);
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ALambdaS922S0100000_38(this, 843));
        }
        View view2 = this.c;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nfy);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        boolean z = this.j.LIZ;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, 844));
        }
        View view3 = this.c;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.km__res_0x7f0a482b);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        boolean z2 = this.j.LIZIZ;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, z2);
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS922S0100000_38(this, 844));
        }
        if (function1 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerViewInvoke = function1.invoke(context);
        } else {
            recyclerViewInvoke = null;
        }
        final int i = -1;
        if (recyclerViewInvoke == null) {
            final Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            recyclerViewInvoke = new RecyclerView(context2, attributeSet, i) { // from class: X.10Da
                public final Context a;
                public float b;

                public final Context getCtx() {
                    return this.a;
                }

                @Override // android.view.ViewGroup, android.view.View
                public final boolean dispatchTouchEvent(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    if (C19512111Fk.LIZIZ.profileOutExpService().LIZIZ()) {
                        return super.dispatchTouchEvent(ev);
                    }
                    int actionMasked = ev.getActionMasked();
                    if (actionMasked != 0) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                ev.getY();
                                this.b = ev.getY();
                            }
                        } else {
                            this.b = Float.MIN_VALUE;
                        }
                    } else {
                        this.b = ev.getY();
                    }
                    return super.dispatchTouchEvent(ev);
                }

                @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec23.pr.con.VerticalNestedRecyclerView", "com_ss_android_ugc_aweme_recuserbiz_profile_container_VerticalNestedRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, androidx.core.view.NestedScrollingChild
                public final boolean startNestedScroll(int i2) {
                    C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                    if (c19512111Fk.profileOutExpService().LIZIZ()) {
                        return super.startNestedScroll(i2);
                    }
                    c19512111Fk.profileOutExpService().LIZ();
                    return super.startNestedScroll(i2);
                }

                @Override // androidx.recyclerview.widget.RecyclerView, androidx.core.view.NestedScrollingChild2
                public final boolean startNestedScroll(int i2, int i3) {
                    C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                    if (c19512111Fk.profileOutExpService().LIZIZ()) {
                        return super.startNestedScroll(i2, i3);
                    }
                    c19512111Fk.profileOutExpService().LIZ();
                    return super.startNestedScroll(i2, i3);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context2, attributeSet, i);
                    Intrinsics.checkNotNullParameter(context2, "ctx");
                    this.a = context2;
                    this.b = Float.MIN_VALUE;
                }

                @Override // androidx.recyclerview.widget.RecyclerView, androidx.core.view.NestedScrollingChild2
                public final boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
                    C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                    if (c19512111Fk.profileOutExpService().LIZIZ()) {
                        return super.dispatchNestedPreScroll(i2, i3, iArr, iArr2, i4);
                    }
                    c19512111Fk.profileOutExpService().LIZ();
                    return super.dispatchNestedPreScroll(i2, i3, iArr, iArr2, i4);
                }
            };
        }
        this.d = recyclerViewInvoke;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oy1);
        if (viewGroup != null) {
            viewGroup.addView(recyclerViewInvoke, -1, -2);
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            final Context context3 = recyclerView.getContext();
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(context3) { // from class: com.ss.android.ugc.aweme.recuser.service.RecUserHorizontalListView$initRecyclerView$1$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    if (this.b.h && super.canScrollHorizontally()) {
                        return true;
                    }
                    return false;
                }
            });
            recyclerView.setAdapter(recUserAdapter);
            recyclerView.setClipToPadding(false);
            recyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Ru
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.set(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                }
            });
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator != null) {
                if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                    simpleItemAnimator.setSupportsChangeAnimations(false);
                }
                itemAnimator.setAddDuration(200L);
                itemAnimator.setRemoveDuration(200L);
            }
            FpsMonitorFactory.Companion.create(this.a.LIZIZ).startRecyclerView(recyclerView);
            recyclerView.addOnScrollListener(new ASListenerS26S0100000_38(this, 14));
        }
        View view4 = this.c;
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.a7l)) != null) {
            ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this.a.LIZJ);
            if (TiktokSkinHelper.isNightMode()) {
                str = "#FF292929";
            } else {
                str = "#FFECEDED";
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
        setBackgroundColor(this.a.LIZLLL);
    }
}
