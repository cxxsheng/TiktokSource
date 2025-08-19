package X;

import X.C0T0S;
import X.C706770RhA;
import X.C744010T0i;
import X.InterfaceC727720SZr;
import Y.AObjectS155S0100000_17;
import Y.AUListenerS0S0100008_17;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$11;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$14;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$17;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$2;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$20;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$23;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$26;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$29;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$32;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$35;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$38;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$41;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$44;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$5;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$53;
import com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$8;
import com.ss.android.ugc.aweme.editSticker.text.EditTextStickerViewModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.effect.EffectTextStickerInputLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* renamed from: X.0T0S, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T0S implements BaseJediView, InterfaceC1363420lTV {
    public final String A;
    public InterfaceC743950T0c B;
    public String C;
    public String D;
    public C1371380lgL E;
    public String F;
    public String G;
    public String H;
    public InnerEffectTextLayoutConfig I;

    /* renamed from: J, reason: collision with root package name */
    public C0T0X f2270J;
    public C2070407x5 K;
    public Function0<Unit> L;
    public Function0<RecCoverTitleBean> M;
    public Function0<Pair<Boolean, String>> N;

    /* renamed from: O, reason: collision with root package name */
    public final float f2271O;
    public int P;
    public C744010T0i Q;
    public final FragmentActivity a;
    public final InterfaceC726790SWc b;
    public final FrameLayout c;
    public final EffectTextStickerInputLayout d;
    public final LiveData<C0S1H> e;
    public final C744170T0y f;
    public Rect g;
    public C0SXG h;
    public final boolean i;
    public final C0SEV j;
    public EditTextStickerViewModel k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public C744010T0i f2272m;
    public InterfaceC727720SZr n;
    public C727710SZq o;
    public Function1<? super C744010T0i, Unit> p;
    public C0SYC q;
    public InterfaceC727730SZs r;
    public Function2<? super C744010T0i, ? super C744010T0i, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC744180T0z f2273t;
    public HandlerC285110Azi u;
    public int v;
    public int w;
    public boolean x;
    public Pair<Integer, Integer> y;
    public final int z;

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final EditTextStickerViewModel LJFF() {
        EditTextStickerViewModel editTextStickerViewModel = this.k;
        if (editTextStickerViewModel != null) {
            return editTextStickerViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("textStickerViewModel");
        return null;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        Lifecycle lifecycle = this.a.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final boolean LJI() {
        Iterator<T> it = this.d.getTextWrapList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String text = ((TextStickerTextWrap) next).getText();
            if (text != null && text.length() != 0) {
                if (next != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LJIIIZ() {
        View view;
        View view2;
        if (((ArrayList) LJFF().c).isEmpty() && (view2 = this.l) != null && view2.getVisibility() == 8) {
            View view3 = this.l;
            if (view3 != null) {
                view3.setVisibility(0);
                return;
            }
            return;
        }
        View view4 = this.l;
        if (view4 == null || view4.getVisibility() != 0 || (view = this.l) == null) {
            return;
        }
        view.setVisibility(8);
    }

    public final int getFontSize() {
        if (this.d.getFontSize() > 0) {
            return this.d.getFontSize();
        }
        int iLIZIZ = C0T36.LJIIIIZZ().LIZIZ(2);
        if (iLIZIZ <= 0) {
            iLIZIZ = 28;
        }
        return (int) (iLIZIZ * this.f2270J.LIZIZ());
    }

    public final void LJIIIIZZ() {
        C744010T0i c744010T0i = this.f2272m;
        if (c744010T0i != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, c744010T0i);
            EditTextStickerViewModel editTextStickerViewModelLJFF = LJFF();
            editTextStickerViewModelLJFF.getClass();
            ((ArrayList) editTextStickerViewModelLJFF.c).remove(c744010T0i);
            this.f2272m = null;
        }
        EffectTextStickerInputLayout effectTextStickerInputLayout = this.d;
        effectTextStickerInputLayout.I.clear();
        effectTextStickerInputLayout.LIZ();
        Iterator<T> it = effectTextStickerInputLayout.W.a.iterator();
        while (it.hasNext()) {
            ((C0T1W) it.next()).LIZ.setText("");
        }
    }

    public final void LJIILLIIL() {
        C0SXG c0sxgLIZ;
        View contentView;
        Pair<Integer, Integer> pair = this.y;
        if (pair != null && pair.getFirst().intValue() != 0 && pair.getSecond().intValue() != 0) {
            int[] iArrLIZ = C0SWE.LIZ(pair.getFirst().intValue(), pair.getSecond().intValue(), this.c);
            this.v = iArrLIZ[0];
            this.w = iArrLIZ[1];
            ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
            this.g = new Rect(0, 0, layoutParams.width, layoutParams.height);
            C0SXG c0sxg = this.h;
            if (c0sxg != null && (contentView = c0sxg.getContentView()) != null && contentView.getParent() != null) {
                ViewParent parent = contentView.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, contentView);
            }
            C0SXH c0sxh = C728670SbO.LIZJ().LIZLLL;
            if (c0sxh != null) {
                c0sxgLIZ = c0sxh.LIZ(this.v, this.a);
            } else {
                c0sxgLIZ = null;
            }
            this.h = c0sxgLIZ;
            if (c0sxgLIZ != null) {
                this.c.addView(c0sxgLIZ.getContentView());
            }
        }
    }

    public final void LJII() {
        String effectId;
        String str;
        Effect effect;
        C0T36.LJIIIIZZ().LJIIZILJ(this.c.getContext(), false);
        C1ATG c1atgLIZ = C1AO0.LIZ(this.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effectTextSticker:");
        sb.append(EditTextStickerViewModel.class.getCanonicalName());
        JediViewModel jediViewModelLIZIZ = c1atgLIZ.LIZIZ(EditTextStickerViewModel.class, StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZIZ, "get(...)");
        EditTextStickerViewModel editTextStickerViewModel = (EditTextStickerViewModel) jediViewModelLIZIZ;
        Intrinsics.checkNotNullParameter(editTextStickerViewModel, "<set-?>");
        this.k = editTextStickerViewModel;
        EditTextStickerViewModel editTextStickerViewModelLJFF = LJFF();
        editTextStickerViewModelLJFF.a = !this.f.LJI;
        Iterator it = ((ArrayList) editTextStickerViewModelLJFF.c).iterator();
        while (it.hasNext()) {
            ((C744010T0i) it.next()).x = editTextStickerViewModelLJFF.a;
        }
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this.a);
        QmiHandler.setName2(handlerC285110Azi, "EditEffectTextStickerController_initParam");
        HandlerC285110Azi handlerC285110Azi2 = handlerC285110Azi;
        Intrinsics.checkNotNullParameter(handlerC285110Azi2, "<set-?>");
        this.u = handlerC285110Azi2;
        final EditTextStickerViewModel editTextStickerViewModelLJFF2 = LJFF();
        this.b.LJ(new C2312821FYf(CameraPositionSearchWaitTime.DEFAULT, new AbstractC707590RiU(editTextStickerViewModelLJFF2) { // from class: X.0SZt
            public final EditTextStickerViewModel a;

            {
                Intrinsics.checkNotNullParameter(editTextStickerViewModelLJFF2, "textViewModel");
                this.a = editTextStickerViewModelLJFF2;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onMove(C1FYK detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                return this.a.al1(detector);
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onScaleBegin(ScaleGestureDetector scaleFactor) {
                Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
                return this.a.bl1(scaleFactor);
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onUp(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return this.a.cl1(event);
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onRotation(float f) {
                EditTextStickerViewModel editTextStickerViewModel2 = this.a;
                editTextStickerViewModel2.getClass();
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TextStickerView->onRotation: angle: ");
                sb2.append(f);
                interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb2));
                if (!editTextStickerViewModel2.d) {
                    return false;
                }
                Iterator it2 = ((ArrayList) editTextStickerViewModel2.c).iterator();
                while (it2.hasNext()) {
                    if (((C744010T0i) it2.next()).LJJI(f)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onDown(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                EditTextStickerViewModel editTextStickerViewModel2 = this.a;
                editTextStickerViewModel2.getClass();
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TextStickerView->onDown: x: ");
                sb2.append(event.getX());
                sb2.append(", y: ");
                sb2.append(event.getY());
                interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb2));
                if (editTextStickerViewModel2.d) {
                    Iterator it2 = ((ArrayList) editTextStickerViewModel2.c).iterator();
                    while (it2.hasNext()) {
                        ((C744010T0i) it2.next()).r.LJIIIZ = 2;
                    }
                    Iterator it3 = ((ArrayList) editTextStickerViewModel2.c).iterator();
                    while (it3.hasNext()) {
                        if (((C744010T0i) it3.next()).LJIJJ(event)) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onRotationBegin(C1FYP detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                EditTextStickerViewModel editTextStickerViewModel2 = this.a;
                editTextStickerViewModel2.getClass();
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TextStickerView->onRotationBegin: x: ");
                sb2.append(detector.LJIILJJIL);
                sb2.append(", y: ");
                sb2.append(detector.LJIILL);
                interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb2));
                if (!editTextStickerViewModel2.d) {
                    return false;
                }
                Iterator it2 = ((ArrayList) editTextStickerViewModel2.c).iterator();
                while (it2.hasNext()) {
                    if (((C744010T0i) it2.next()).LJJIFFI(detector)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onScale(ScaleGestureDetector scaleFactor) {
                Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
                EditTextStickerViewModel editTextStickerViewModel2 = this.a;
                editTextStickerViewModel2.getClass();
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TextStickerView->onScale: x: ");
                sb2.append(scaleFactor.getFocusX());
                sb2.append(", y: ");
                sb2.append(scaleFactor.getFocusY());
                sb2.append(", scale: ");
                sb2.append(scaleFactor.getScaleFactor());
                interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb2));
                if (!editTextStickerViewModel2.d) {
                    return false;
                }
                Iterator it2 = ((ArrayList) editTextStickerViewModel2.c).iterator();
                while (it2.hasNext()) {
                    if (((C744010T0i) it2.next()).LJJIII(scaleFactor)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                EditTextStickerViewModel editTextStickerViewModel2 = this.a;
                editTextStickerViewModel2.getClass();
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TextStickerView->onSingleTapConfirmed: x: ");
                sb2.append(e.getX());
                sb2.append(", y: ");
                sb2.append(e.getY());
                interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb2));
                Iterator it2 = ((ArrayList) editTextStickerViewModel2.c).iterator();
                while (it2.hasNext()) {
                    if (((C744010T0i) it2.next()).r.LJIIIZ != 2) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onMoveBegin(C1FYK detector, float f, float f2) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                EditTextStickerViewModel editTextStickerViewModel2 = this.a;
                editTextStickerViewModel2.getClass();
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TextStickerView->onMoveBegin: x: ");
                sb2.append(detector.LJIIIZ.x);
                sb2.append(", y: ");
                sb2.append(detector.LJIIIZ.y);
                sb2.append(", downX: ");
                sb2.append(f);
                sb2.append(", downY: ");
                sb2.append(f2);
                interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb2));
                if (editTextStickerViewModel2.d) {
                    Iterator it2 = ((ArrayList) editTextStickerViewModel2.c).iterator();
                    while (it2.hasNext()) {
                        if (((C744010T0i) it2.next()).LJIL(f, f2)) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                EditTextStickerViewModel editTextStickerViewModel2 = this.a;
                editTextStickerViewModel2.getClass();
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TextStickerView->onFling: x1: ");
                sb2.append(e1.getX());
                sb2.append(", y1: ");
                sb2.append(e1.getY());
                sb2.append(", x2: ");
                sb2.append(e2.getX());
                sb2.append(", y2: ");
                sb2.append(e2.getY());
                sb2.append(", vX: ");
                sb2.append(f);
                sb2.append(", vY: ");
                sb2.append(f2);
                interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb2));
                Iterator it2 = ((ArrayList) editTextStickerViewModel2.c).iterator();
                while (it2.hasNext()) {
                    if (((C744010T0i) it2.next()).r.LJIIIZ != 2) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                EditTextStickerViewModel editTextStickerViewModel2 = this.a;
                editTextStickerViewModel2.getClass();
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TextStickerView->onScroll: x1: ");
                sb2.append(e1.getX());
                sb2.append(", y1: ");
                sb2.append(e1.getY());
                sb2.append(", x2: ");
                sb2.append(e2.getX());
                sb2.append(", y2: ");
                sb2.append(e2.getY());
                sb2.append(", dX: ");
                sb2.append(f);
                sb2.append(", dY: ");
                sb2.append(f2);
                interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb2));
                Iterator it2 = ((ArrayList) editTextStickerViewModel2.c).iterator();
                while (it2.hasNext()) {
                    if (((C744010T0i) it2.next()).r.LJIIIZ != 2) {
                        return true;
                    }
                }
                return false;
            }
        }));
        new C1363400lTT(this.a, null, null).LIZIZ(this);
        C0SEV c0sev = this.j;
        if (c0sev != null) {
            c0sev.LIZJ();
        }
        ((LiveData) LJFF().b.getValue()).observe(this.a, new AObjectS155S0100000_17(this, 4));
        EditTextStickerViewModel editTextStickerViewModelLJFF3 = LJFF();
        EditEffectTextStickerController$initObserver$2 editEffectTextStickerController$initObserver$2 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getSticker2Top();
            }
        };
        SubscriptionConfig subscriptionConfig = new SubscriptionConfig();
        subscriptionConfig.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF3, editEffectTextStickerController$initObserver$2, subscriptionConfig, new ALambdaS954S0100000_17(this, 18));
        EditTextStickerViewModel editTextStickerViewModelLJFF4 = LJFF();
        EditEffectTextStickerController$initObserver$5 editEffectTextStickerController$initObserver$5 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getAddSticker();
            }
        };
        SubscriptionConfig subscriptionConfig2 = new SubscriptionConfig();
        subscriptionConfig2.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF4, editEffectTextStickerController$initObserver$5, subscriptionConfig2, new ALambdaS954S0100000_17(this, 20));
        EditTextStickerViewModel editTextStickerViewModelLJFF5 = LJFF();
        EditEffectTextStickerController$initObserver$8 editEffectTextStickerController$initObserver$8 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getTextStickerListener();
            }
        };
        SubscriptionConfig subscriptionConfig3 = new SubscriptionConfig();
        subscriptionConfig3.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF5, editEffectTextStickerController$initObserver$8, subscriptionConfig3, new ALambdaS954S0100000_17(this, 5));
        EditTextStickerViewModel editTextStickerViewModelLJFF6 = LJFF();
        EditEffectTextStickerController$initObserver$11 editEffectTextStickerController$initObserver$11 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getChangeToTopListener();
            }
        };
        SubscriptionConfig subscriptionConfig4 = new SubscriptionConfig();
        subscriptionConfig4.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF6, editEffectTextStickerController$initObserver$11, subscriptionConfig4, new ALambdaS954S0100000_17(this, 6));
        EditTextStickerViewModel editTextStickerViewModelLJFF7 = LJFF();
        EditEffectTextStickerController$initObserver$14 editEffectTextStickerController$initObserver$14 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getTimeClickListener();
            }
        };
        SubscriptionConfig subscriptionConfig5 = new SubscriptionConfig();
        subscriptionConfig5.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF7, editEffectTextStickerController$initObserver$14, subscriptionConfig5, new ALambdaS954S0100000_17(this, 7));
        EditTextStickerViewModel editTextStickerViewModelLJFF8 = LJFF();
        EditEffectTextStickerController$initObserver$17 editEffectTextStickerController$initObserver$17 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getTextStickerEditListener();
            }
        };
        SubscriptionConfig subscriptionConfig6 = new SubscriptionConfig();
        subscriptionConfig6.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF8, editEffectTextStickerController$initObserver$17, subscriptionConfig6, new ALambdaS954S0100000_17(this, 8));
        EditTextStickerViewModel editTextStickerViewModelLJFF9 = LJFF();
        EditEffectTextStickerController$initObserver$20 editEffectTextStickerController$initObserver$20 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getTextStickerMob();
            }
        };
        SubscriptionConfig subscriptionConfig7 = new SubscriptionConfig();
        subscriptionConfig7.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF9, editEffectTextStickerController$initObserver$20, subscriptionConfig7, new ALambdaS954S0100000_17(this, 9));
        EditTextStickerViewModel editTextStickerViewModelLJFF10 = LJFF();
        EditEffectTextStickerController$initObserver$23 editEffectTextStickerController$initObserver$23 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getGuideListener();
            }
        };
        SubscriptionConfig subscriptionConfig8 = new SubscriptionConfig();
        subscriptionConfig8.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF10, editEffectTextStickerController$initObserver$23, subscriptionConfig8, new ALambdaS954S0100000_17(this, 10));
        EditTextStickerViewModel editTextStickerViewModelLJFF11 = LJFF();
        EditEffectTextStickerController$initObserver$26 editEffectTextStickerController$initObserver$26 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$26
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getReloadStickerEvent();
            }
        };
        SubscriptionConfig subscriptionConfig9 = new SubscriptionConfig();
        subscriptionConfig9.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, editTextStickerViewModelLJFF11, editEffectTextStickerController$initObserver$26, subscriptionConfig9, new ALambdaS954S0100000_17(this, 11));
        EditTextStickerViewModel editTextStickerViewModelLJFF12 = LJFF();
        EditEffectTextStickerController$initObserver$29 editEffectTextStickerController$initObserver$29 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$29
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getTargetCanvasSize();
            }
        };
        SubscriptionConfig subscriptionConfig10 = new SubscriptionConfig();
        subscriptionConfig10.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF12, editEffectTextStickerController$initObserver$29, subscriptionConfig10, new ALambdaS954S0100000_17(this, 12));
        EditTextStickerViewModel editTextStickerViewModelLJFF13 = LJFF();
        EditEffectTextStickerController$initObserver$32 editEffectTextStickerController$initObserver$32 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$32
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getUpdateLayoutSizeEvent();
            }
        };
        SubscriptionConfig subscriptionConfig11 = new SubscriptionConfig();
        subscriptionConfig11.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF13, editEffectTextStickerController$initObserver$32, subscriptionConfig11, new ALambdaS954S0100000_17(this, 13));
        EditTextStickerViewModel editTextStickerViewModelLJFF14 = LJFF();
        EditEffectTextStickerController$initObserver$35 editEffectTextStickerController$initObserver$35 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$35
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getShowInputView();
            }
        };
        SubscriptionConfig subscriptionConfig12 = new SubscriptionConfig();
        subscriptionConfig12.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF14, editEffectTextStickerController$initObserver$35, subscriptionConfig12, new ALambdaS954S0100000_17(this, 14));
        EditTextStickerViewModel editTextStickerViewModelLJFF15 = LJFF();
        EditEffectTextStickerController$initObserver$38 editEffectTextStickerController$initObserver$38 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$38
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getRemoveAllStickerEvent();
            }
        };
        SubscriptionConfig subscriptionConfig13 = new SubscriptionConfig();
        subscriptionConfig13.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, editTextStickerViewModelLJFF15, editEffectTextStickerController$initObserver$38, subscriptionConfig13, new Function2<BaseJediView, Unit, Unit>() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$40
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(BaseJediView baseJediView, Unit unit) {
                BaseJediView subscribeEvent = baseJediView;
                Unit it2 = unit;
                Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
                Intrinsics.checkNotNullParameter(it2, "it");
                C0T0S c0t0s = this.this$0;
                ListIterator listIterator = ((ArrayList) c0t0s.LJFF().c).listIterator();
                while (listIterator.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) listIterator.next();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c0t0s.c, c744010T0i);
                    listIterator.remove();
                    InterfaceC727720SZr interfaceC727720SZr = c0t0s.n;
                    if (interfaceC727720SZr != null) {
                        interfaceC727720SZr.LIZ(c744010T0i, c0t0s.c);
                    }
                }
                c0t0s.f2272m = null;
                return Unit.INSTANCE;
            }
        });
        EditTextStickerViewModel editTextStickerViewModelLJFF16 = LJFF();
        EditEffectTextStickerController$initObserver$41 editEffectTextStickerController$initObserver$41 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$41
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getGuideViewVisibility();
            }
        };
        SubscriptionConfig subscriptionConfig14 = new SubscriptionConfig();
        subscriptionConfig14.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF16, editEffectTextStickerController$initObserver$41, subscriptionConfig14, new ALambdaS954S0100000_17(this, 15));
        EditTextStickerViewModel editTextStickerViewModelLJFF17 = LJFF();
        EditEffectTextStickerController$initObserver$44 editEffectTextStickerController$initObserver$44 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$44
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getResetGuideViewVisibilityEvent();
            }
        };
        SubscriptionConfig subscriptionConfig15 = new SubscriptionConfig();
        subscriptionConfig15.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, editTextStickerViewModelLJFF17, editEffectTextStickerController$initObserver$44, subscriptionConfig15, new ALambdaS954S0100000_17(this, 16));
        selectNonNullSubscribe(LJFF(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$47
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getUpdateTextStickerTime();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 17));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJFF(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$49
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditTextStickerViewState) obj).getInitTextStickerData();
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$50
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((EditTextStickerViewState) obj).getMediaWidth());
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$51
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((EditTextStickerViewState) obj).getMediaHeight());
            }
        }, null, new Function4<IdentitySubscriber, TextStickerData, Float, Float, Unit>() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$52
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(IdentitySubscriber identitySubscriber, TextStickerData textStickerData, Float f, Float f2) {
                final IdentitySubscriber selectSubscribe = identitySubscriber;
                final TextStickerData textStickerData2 = textStickerData;
                final float fFloatValue = f.floatValue();
                final float fFloatValue2 = f2.floatValue();
                Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
                if (textStickerData2 != null) {
                    final C0T0S c0t0s = this.this$0;
                    TimonTransmit.android_view_View_post(c0t0s.c, new Runnable() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$52$1$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewGroup.LayoutParams layoutParams = c0t0s.c.getLayoutParams();
                            c0t0s.g = new Rect(0, 0, layoutParams.width, layoutParams.height);
                            if (fFloatValue > 0.0f && fFloatValue2 > 0.0f) {
                                textStickerData2.setX(C706770RhA.LJIIIZ(c0t0s.a) / 2);
                                textStickerData2.setY((fFloatValue2 * (layoutParams.width / fFloatValue) * 0.2f) + (layoutParams.height / 2.0f));
                                textStickerData2.setScale(1.0f);
                                textStickerData2.setEditCenterPoint(new Point((int) textStickerData2.getX(), (int) textStickerData2.getY()));
                            }
                            c0t0s.LIZ(textStickerData2);
                            c0t0s.LJFF().getClass();
                            selectSubscribe.withState(c0t0s.LJFF(), new ALambdaS901S0100000_17(c0t0s, 56));
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }, 8, null);
        EditTextStickerViewModel editTextStickerViewModelLJFF18 = LJFF();
        EditEffectTextStickerController$initObserver$53 editEffectTextStickerController$initObserver$53 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.editSticker.text.EditEffectTextStickerController$initObserver$53
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((EditTextStickerViewState) obj).getInTimeEditView());
            }
        };
        SubscriptionConfig subscriptionConfig16 = new SubscriptionConfig();
        subscriptionConfig16.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editTextStickerViewModelLJFF18, editEffectTextStickerController$initObserver$53, subscriptionConfig16, new ALambdaS954S0100000_17(this, 19));
        this.q = new C0SYC() { // from class: X.0T0Y
            @Override // X.C0SYC
            public final void LIZ() {
            }

            @Override // X.C0SYC
            public final void dismiss() {
                this.LIZ.getClass();
                this.LIZ.LJFF().g.LJI(new Pair<>(Boolean.TRUE, Boolean.FALSE));
                this.LIZ.LJIIIZ();
            }

            @Override // X.C0SYC
            public final void show() {
                C694510R5y<Pair<Boolean, Boolean>> c694510R5y = this.LIZ.LJFF().g;
                Boolean bool = Boolean.FALSE;
                c694510R5y.LJI(new Pair<>(bool, bool));
                this.LIZ.LJIIJJI(false);
            }
        };
        this.o = new C727710SZq(this);
        final EffectTextStickerInputLayout effectTextStickerInputLayout = this.d;
        effectTextStickerInputLayout.setInputLayoutShowListener(new C0SYC() { // from class: X.0T0Z
            @Override // X.C0SYC
            public final void LIZ() {
            }

            @Override // X.C0SYC
            public final void dismiss() {
                C744010T0i c744010T0i = this.LIZ.f2272m;
                if (c744010T0i != null) {
                    c744010T0i.LJIILIIL();
                }
                effectTextStickerInputLayout.LIZJ();
            }

            @Override // X.C0SYC
            public final void show() {
                C0SYC c0syc = this.LIZ.q;
                if (c0syc != null) {
                    c0syc.show();
                }
            }
        });
        effectTextStickerInputLayout.setTextStickerUpdateListener(new C0T29() { // from class: X.0T0f
            @Override // X.C0T29
            public final void update() {
                effectTextStickerInputLayout.LIZJ();
            }
        });
        this.d.setTextStickerInputMobListener(new C0T21() { // from class: X.0T0T
            @Override // X.C0T21
            public final void LIZLLL(int i, int i2) {
            }

            @Override // X.C0T21
            public final void LJII(String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            }

            @Override // X.C0T21
            public final void LJIIL(List<TextStickerTextWrap> wraps) {
                Intrinsics.checkNotNullParameter(wraps, "wraps");
            }

            @Override // X.C0T21
            public final void LJIILIIL(String toStatus) {
                Intrinsics.checkNotNullParameter(toStatus, "toStatus");
            }

            @Override // X.C0T21
            public final void LJIILJJIL(String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            }

            @Override // X.C0T21
            public final void LJIIJJI(String alignStr) {
                Intrinsics.checkNotNullParameter(alignStr, "alignStr");
                InterfaceC743950T0c interfaceC743950T0c = this.LIZ.B;
                if (interfaceC743950T0c != null) {
                    interfaceC743950T0c.LJIIIIZZ(alignStr);
                }
            }

            @Override // X.C0T21
            public final void LIZ(int i) {
                this.LIZ.C = String.valueOf(i);
                InterfaceC743950T0c interfaceC743950T0c = this.LIZ.B;
                if (interfaceC743950T0c != null) {
                    interfaceC743950T0c.LIZLLL(i);
                }
            }

            @Override // X.C0T21
            public final void LJIILLIIL(int i) {
                C0T0S c0t0s = this.LIZ;
                String hexString = Integer.toHexString(i);
                Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
                c0t0s.D = hexString;
                InterfaceC743950T0c interfaceC743950T0c = this.LIZ.B;
                if (interfaceC743950T0c != null) {
                    interfaceC743950T0c.LIZJ(i);
                }
            }

            @Override // X.C0T21
            public final void LIZIZ(C1371380lgL type) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ.F = type.LJIILIIL.getEffectId();
                C0T0S c0t0s = this.LIZ;
                String title = type.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(title, "title");
                c0t0s.G = title;
                InterfaceC743950T0c interfaceC743950T0c = this.LIZ.B;
                if (interfaceC743950T0c != null) {
                    String title2 = type.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(title2, "title");
                    interfaceC743950T0c.LJII(title2);
                }
            }

            @Override // X.C0T21
            public void onTextTemplateEvent(String str2, Effect effect2, EffectCategoryModel effectCategoryModel, Map<String, String> map, Object obj) {
                C709590Rli.onTextTemplateEvent(this, str2, effect2, effectCategoryModel, map, obj);
            }
        });
        if (!this.i) {
            ((ArrayList) LJFF().c).isEmpty();
        }
        new Runnable() { // from class: X.0T0V
            public CallbackRunnable _d_p;
            public int a = -1;
            public RunnableC743990T0g b;

            @Override // java.lang.Runnable
            public final void run() {
                C0S1H value;
                int curPosition;
                if (this.b != null) {
                    this.b = null;
                }
                HandlerC285110Azi handlerC285110Azi3 = this.c.u;
                if (handlerC285110Azi3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("safeHandler");
                    handlerC285110Azi3 = null;
                }
                handlerC285110Azi3.postDelayed(this, 16L);
                LiveData<C0S1H> liveData = this.c.e;
                if (liveData == null || (value = liveData.getValue()) == null || !(!((ArrayList) this.c.LJFF().c).isEmpty()) || (curPosition = value.getCurPosition()) == this.a) {
                    return;
                }
                this.a = curPosition;
                long j = curPosition;
                Iterator it2 = ((ArrayList) this.c.LJFF().c).iterator();
                while (it2.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) it2.next();
                    c744010T0i.setPlayPosition(j);
                    c744010T0i.LJJIIZ();
                }
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [X.0T0g] */
            {
                this.b = new Runnable(this.c) { // from class: X.0T0g
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                };
            }
        };
        C1371380lgL c1371380lgLLIZJ = C0T36.LJIIIIZZ().LIZJ(2);
        this.E = c1371380lgLLIZJ;
        String str2 = "";
        if (c1371380lgLLIZJ == null || (effect = c1371380lgLLIZJ.LJIILIIL) == null || (effectId = effect.getEffectId()) == null) {
            effectId = "";
        }
        this.F = effectId;
        C1371380lgL c1371380lgL = this.E;
        if (c1371380lgL != null && (str = c1371380lgL.LIZIZ) != null) {
            str2 = str;
        }
        this.G = str2;
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardModify(int i) {
        EffectTextStickerInputLayout effectTextStickerInputLayout = this.d;
        if (!effectTextStickerInputLayout.f9681m) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) effectTextStickerInputLayout.r.getLayoutParams();
            layoutParams.bottomMargin += i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(effectTextStickerInputLayout.r, layoutParams);
        }
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardShow(int i) {
        if (!this.x) {
            return;
        }
        this.d.LJIIIIZZ();
        this.d.LJIILL(i);
        TimonTransmit.android_view_View_post(this.d, new Runnable() { // from class: X.0T0W
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TextStickerData data;
                Point editCenterPoint;
                Point editCenterPoint2;
                TextStickerData data2;
                C744010T0i c744010T0i = this.a.f2272m;
                if (c744010T0i != null && (data = c744010T0i.getData()) != null && (editCenterPoint = data.getEditCenterPoint()) != null && editCenterPoint.equals(0, 0)) {
                    C744010T0i c744010T0i2 = this.a.f2272m;
                    if (c744010T0i2 != null && (data2 = c744010T0i2.getData()) != null) {
                        Point editInputScreenCenterPoint = this.a.d.getEditInputScreenCenterPoint();
                        Intrinsics.checkNotNullExpressionValue(editInputScreenCenterPoint, "getEditInputScreenCenterPoint(...)");
                        data2.setEditCenterPoint(editInputScreenCenterPoint);
                    }
                    C744010T0i c744010T0i3 = this.a.f2272m;
                    if (c744010T0i3 != null) {
                        TextStickerData data3 = c744010T0i3.getData();
                        if (data3 != null) {
                            editCenterPoint2 = data3.getEditCenterPoint();
                        } else {
                            editCenterPoint2 = null;
                        }
                        c744010T0i3.setAnimXY(editCenterPoint2);
                    }
                }
                C744010T0i c744010T0i4 = this.a.f2272m;
                if (c744010T0i4 != null) {
                    c744010T0i4.LJIIL();
                }
            }
        });
    }

    public final void LJ(boolean z) {
        InterfaceC743950T0c interfaceC743950T0c = this.B;
        if (interfaceC743950T0c != null) {
            interfaceC743950T0c.LIZIZ(new C711560Rot(null, null, null, null, null, 0, 0, z ? 1 : 0, null, null, null, null, false, null, null, null, 65407));
        }
    }

    public final void LJIIJ(C0T0X c0t0x) {
        if (!Intrinsics.areEqual(this.f2270J, c0t0x)) {
            this.f2270J = c0t0x;
            this.d.setScaleInfo(c0t0x);
            C744170T0y c744170T0y = this.f;
            C0T0X c0t0x2 = this.f2270J;
            c744170T0y.LJIIIZ = c0t0x2.LIZ;
            c744170T0y.LJIIJ = c0t0x2.LIZIZ;
            c744170T0y.LJIIJJI = c0t0x2.LIZJ;
            c744170T0y.LJIIIIZZ = !c0t0x2.LIZLLL;
        }
    }

    public final void LJIIJJI(boolean z) {
        View view;
        View view2;
        if (z) {
            View view3 = this.l;
            if (view3 != null && view3.getVisibility() == 8 && (view2 = this.l) != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        View view4 = this.l;
        if (view4 == null || view4.getVisibility() != 0 || (view = this.l) == null) {
            return;
        }
        view.setVisibility(8);
    }

    public final void LJIIL(Pair<Integer, Integer> pair) {
        if (pair == null) {
            return;
        }
        Pair<Integer, Integer> pair2 = this.y;
        if (pair2 != null) {
            Intrinsics.checkNotNull(pair2);
            if (pair2.getFirst().intValue() != 0) {
                Pair<Integer, Integer> pair3 = this.y;
                Intrinsics.checkNotNull(pair3);
                if (pair3.getSecond().intValue() != 0) {
                    return;
                }
            }
        }
        this.y = pair;
        LJIILLIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C744010T0i r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L54
            X.0SXG r0 = r4.h
            if (r0 == 0) goto L54
            android.widget.FrameLayout r0 = r4.c
            int r0 = r0.getChildCount()
            r2 = 1
            if (r0 <= r2) goto L26
            android.widget.FrameLayout r1 = r4.c
            int r0 = r1.getChildCount()
            int r0 = r0 - r2
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r1, r0)
            if (r0 == r5) goto L26
            android.widget.FrameLayout r0 = r4.c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r0, r5)
            android.widget.FrameLayout r0 = r4.c
            r0.addView(r5)
        L26:
            com.ss.android.ugc.aweme.editSticker.text.EditTextStickerViewModel r1 = r4.LJFF()
            java.util.List<X.0T0i> r0 = r1.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r3 = 0
            if (r0 == 0) goto L55
            r2 = 0
        L36:
            com.ss.android.ugc.aweme.editSticker.text.EditTextStickerViewModel r1 = r4.LJFF()
            r1.getClass()
            java.util.List<X.0T0i> r0 = r1.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.remove(r5)
            java.util.List<X.0T0i> r0 = r1.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r3, r5)
            if (r2 == 0) goto L54
        L4d:
            kotlin.jvm.functions.Function2<? super X.0T0i, ? super X.0T0i, kotlin.Unit> r0 = r4.s
            if (r0 == 0) goto L54
            r0.invoke(r2, r5)
        L54:
            return
        L55:
            java.util.List<X.0T0i> r0 = r1.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r2 = r0.get(r3)
            if (r2 == r5) goto L4d
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0T0S.LIZLLL(X.0T0i):void");
    }

    public final void LIZ(TextStickerData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Object parent = this.c.getParent();
        if (parent != null) {
            View view = (View) parent;
            if (view.getTag() instanceof C0T0X) {
                Object tag = view.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextScaleInfo");
                LJIIJ((C0T0X) tag);
            }
        }
        C744160T0x c744160T0x = new C744160T0x(this, data);
        FragmentActivity fragmentActivity = this.a;
        HandlerC285110Azi handlerC285110Azi = this.u;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("safeHandler");
            handlerC285110Azi = null;
        }
        final C744020T0j c744020T0j = new C744020T0j(fragmentActivity, handlerC285110Azi, data, c744160T0x, this.f);
        c744020T0j.setAlpha(this.f2271O);
        c744020T0j.setVisibility(this.P);
        EditTextStickerViewModel editTextStickerViewModelLJFF = LJFF();
        editTextStickerViewModelLJFF.getClass();
        ((ArrayList) editTextStickerViewModelLJFF.c).add(0, c744020T0j);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c744020T0j, new FrameLayout.LayoutParams(-1, -1));
        this.c.addView(c744020T0j);
        InterfaceC727720SZr interfaceC727720SZr = this.n;
        if (interfaceC727720SZr != null) {
            interfaceC727720SZr.LIZJ(c744020T0j);
        }
        this.f2272m = c744020T0j;
        C744010T0i c744010T0i = this.f2272m;
        if (c744010T0i != null) {
            c744010T0i.setOnEditClickListener(new InterfaceC744180T0z() { // from class: X.0SZp
                @Override // X.InterfaceC744180T0z
                public final void LJ(C744010T0i textStickerView) {
                    Intrinsics.checkNotNullParameter(textStickerView, "textStickerView");
                }

                @Override // X.InterfaceC744180T0z
                public final void LJFF(C744010T0i stickerView) {
                    Intrinsics.checkNotNullParameter(stickerView, "stickerView");
                }

                @Override // X.InterfaceC744180T0z
                public final float LIZ(float f) {
                    C0SXG c0sxg = this.LIZ.h;
                    if (c0sxg != null) {
                        return c0sxg.LIZ(f);
                    }
                    return 0.0f;
                }

                @Override // X.InterfaceC744180T0z
                public final void LJIIIIZZ(C744010T0i textStickerView) {
                    Intrinsics.checkNotNullParameter(textStickerView, "textStickerView");
                    this.LIZ.LJIIIIZZ();
                }

                @Override // X.InterfaceC744180T0z
                public final void LJII(C744010T0i textStickerView) {
                    Intrinsics.checkNotNullParameter(textStickerView, "textStickerView");
                    EditTextStickerViewModel editTextStickerViewModelLJFF2 = this.LIZ.LJFF();
                    editTextStickerViewModelLJFF2.getClass();
                    editTextStickerViewModelLJFF2.setState(new ALambdaS27S0010000_17(true, 0));
                    this.LIZ.LJFF().LJJIJLIJ();
                    Function1<? super C744010T0i, Unit> function1 = this.LIZ.p;
                    if (function1 != null) {
                        function1.invoke(textStickerView);
                    }
                    C0T0S c0t0s = this.LIZ;
                    c0t0s.Q = textStickerView;
                    InterfaceC727730SZs interfaceC727730SZs = c0t0s.r;
                    if (interfaceC727730SZs != null) {
                        TextStickerData data2 = textStickerView.getData();
                        if (data2 != null) {
                            data2.getHasReadTextAudio();
                        }
                        interfaceC727730SZs.LIZ();
                    }
                }

                @Override // X.InterfaceC744180T0z
                public final void LJI(C744010T0i textStickerView, boolean z) {
                    Intrinsics.checkNotNullParameter(textStickerView, "textStickerView");
                    InterfaceC744180T0z interfaceC744180T0z = this.LIZ.f2273t;
                    if (interfaceC744180T0z != null) {
                        interfaceC744180T0z.LJI(textStickerView, z);
                    }
                    C727710SZq c727710SZq = this.LIZ.o;
                    if (c727710SZq != null) {
                        Intrinsics.checkNotNull(c727710SZq);
                        c727710SZq.LIZ();
                        C0T0S c0t0s = this.LIZ;
                        c0t0s.f2272m = textStickerView;
                        c0t0s.LIZLLL(textStickerView);
                    }
                    this.LIZ.LJFF().LJJIJLIJ();
                }

                @Override // X.InterfaceC744180T0z
                public final PointF LIZIZ(C744010T0i view2, float f, float f2) {
                    PointF pointFLJIIJ;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    PointF[] anglePointList = view2.getAnglePointList();
                    Iterator it = ArrayIteratorKt.iterator(anglePointList);
                    while (it.hasNext()) {
                        PointF pointF = (PointF) it.next();
                        pointF.x += f;
                        pointF.y += f2;
                    }
                    C0SXG c0sxg = this.LIZ.h;
                    if (c0sxg == null || (pointFLJIIJ = c0sxg.LJIIJ(anglePointList, f, f2, false)) == null) {
                        return new PointF(0.0f, 0.0f);
                    }
                    return pointFLJIIJ;
                }

                @Override // X.InterfaceC744180T0z
                public final int LIZJ(C744010T0i view2, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    this.LIZ.LJFF().getClass();
                    if (z) {
                        C0SXG c0sxg = this.LIZ.h;
                        if (c0sxg != null) {
                            c0sxg.LIZIZ();
                        }
                        return -1;
                    }
                    C0SXG c0sxg2 = this.LIZ.h;
                    if (c0sxg2 == null) {
                        return -1;
                    }
                    return c0sxg2.LJII(view2.getAnglePointListForBlock(), z2, false, true);
                }

                @Override // X.InterfaceC744180T0z
                public final void LIZLLL(final C744010T0i textStickerView, RectF helpBoxRect, C727320SYd event, C726610SVk c726610SVk) {
                    C0S1H value;
                    Intrinsics.checkNotNullParameter(textStickerView, "textStickerView");
                    Intrinsics.checkNotNullParameter(helpBoxRect, "helpBoxRect");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!event.LIZJ) {
                        this.LIZ.LIZLLL(textStickerView);
                    }
                    this.LIZ.getClass();
                    boolean zLIZIZ = C726660SVp.LIZIZ(null, textStickerView.getAnglePointList());
                    if (!event.LIZLLL && !event.LJ) {
                        boolean zLIZ = C726660SVp.LIZ(this.LIZ.g, textStickerView.getAnglePointList());
                        C0T0S c0t0s = this.LIZ;
                        C0SEV c0sev = c0t0s.j;
                        if (c0sev != null) {
                            int iLIZ = c0sev.LIZ(event.LIZ, event.LIZIZ, event.LIZJ, zLIZ);
                            if (iLIZ != 1) {
                                if (iLIZ != 3) {
                                    if (iLIZ == 4) {
                                        textStickerView.LJJIIZI(0.3137255f, true);
                                    }
                                } else {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c0t0s.c, textStickerView);
                                    EditTextStickerViewModel editTextStickerViewModelLJFF2 = c0t0s.LJFF();
                                    editTextStickerViewModelLJFF2.getClass();
                                    ((ArrayList) editTextStickerViewModelLJFF2.c).remove(textStickerView);
                                    InterfaceC727720SZr interfaceC727720SZr2 = c0t0s.n;
                                    if (interfaceC727720SZr2 != null) {
                                        interfaceC727720SZr2.LIZ(textStickerView, c0t0s.c);
                                    }
                                    c0t0s.f2272m = null;
                                    TextStickerData data2 = textStickerView.getData();
                                    if (data2 != null) {
                                        LiveData<C0S1H> liveData = c0t0s.e;
                                        if (liveData != null && (value = liveData.getValue()) != null) {
                                            C715310Ruw.LIZLLL("EditTextStickerView#removeTextSticker", value, new ALambdaS901S0100000_17(data2, 57));
                                        }
                                        data2.setAudioTrackIndex(-1);
                                        data2.setNleUuid("");
                                        data2.setHasReadTextAudio(false);
                                    }
                                    InterfaceC727730SZs interfaceC727730SZs = c0t0s.r;
                                    if (interfaceC727730SZs != null) {
                                        interfaceC727730SZs.LIZIZ();
                                    }
                                }
                            } else {
                                textStickerView.LJJIIZI(0.3137255f, false);
                                InterfaceC727720SZr interfaceC727720SZr3 = c0t0s.n;
                                if (interfaceC727720SZr3 != null) {
                                    interfaceC727720SZr3.LIZLLL(textStickerView);
                                }
                            }
                        }
                    }
                    C0SEV c0sev2 = this.LIZ.j;
                    if (c0sev2 != null) {
                        c0sev2.LIZIZ(event.LIZ, event.LIZIZ, event.LIZJ, zLIZIZ);
                        if (zLIZIZ) {
                            textStickerView.setAlpha(0.3137255f);
                        } else {
                            textStickerView.setAlpha(1.0f);
                        }
                    }
                    if (event.LIZJ && zLIZIZ) {
                        this.LIZ.getClass();
                        if (c726610SVk != null) {
                            float f = c726610SVk.LIZJ;
                            float f2 = c726610SVk.LIZLLL;
                            float stickerRotate = c726610SVk.LIZ - textStickerView.getStickerRotate();
                            float stickerScale = c726610SVk.LIZIZ / textStickerView.getStickerScale();
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.setDuration(300L).setInterpolator(new InterpolatorC729390ScY(1.8f));
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100008_17(f, f2, textStickerView, stickerRotate, stickerScale, 0));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0SZo
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    textStickerView.w = null;
                                }
                            });
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.3137255f, 1.0f);
                            valueAnimatorOfFloat2.setDuration(150L).setInterpolator(new InterpolatorC729390ScY(1.8f));
                            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS192S0100000_4(textStickerView, 79));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                            animatorSet.start();
                        }
                    }
                    InterfaceC727720SZr interfaceC727720SZr4 = this.LIZ.n;
                    if (interfaceC727720SZr4 != null) {
                        interfaceC727720SZr4.LIZIZ(textStickerView, new C727320SYd(event.LIZ, event.LIZIZ, event.LIZJ, event.LIZLLL, event.LJ));
                    }
                }
            });
        }
        C744010T0i c744010T0i2 = this.f2272m;
        if (c744010T0i2 != null) {
            c744010T0i2.setOnEffectTextGestureListener(new C0T1C() { // from class: X.0T0a
                @Override // X.C0T1C
                public final void LIZ() {
                    C744020T0j c744020T0j2 = (C744020T0j) this.LIZ.f2272m;
                    if (c744020T0j2 != null) {
                        c744020T0j2.LJJIJIL(true);
                    }
                }

                @Override // X.C0T1C
                public final void LJJJLZIJ() {
                    C744020T0j c744020T0j2 = (C744020T0j) this.LIZ.f2272m;
                    if (c744020T0j2 != null) {
                        c744020T0j2.LJJIJIL(false);
                    }
                }

                @Override // X.C0T1C
                public final void LJJJZ() {
                    C744020T0j c744020T0j2 = (C744020T0j) this.LIZ.f2272m;
                    if (c744020T0j2 != null) {
                        c744020T0j2.LJJIJIL(true);
                    }
                }

                @Override // X.C0T1C
                public final void onClick() {
                    C0T0S c0t0s = this.LIZ;
                    if (c0t0s.f.LIZIZ) {
                        c0t0s.LJIILIIL(0, null);
                    }
                }
            });
        }
        c744020T0j.LJJIJIIJI(this.v, this.w);
        if (data.getAutoSelect()) {
            TimonTransmit.android_view_View_post(c744020T0j, new Runnable() { // from class: X.0T0e
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c744020T0j.setShowHelpBox(true);
                }
            });
        }
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardHide(int i) {
        Pair<Boolean, String> pairInvoke;
        if (!this.x) {
            return;
        }
        this.d.LIZIZ(true);
        Function0<Pair<Boolean, String>> function0 = this.N;
        String str = "";
        if (function0 == null || (pairInvoke = function0.invoke()) == null) {
            pairInvoke = TuplesKt.to(Boolean.FALSE, "");
        }
        boolean zBooleanValue = pairInvoke.getFirst().booleanValue();
        String second = pairInvoke.getSecond();
        String strLJIIIIZZ = C744300T1l.LJIIIIZZ(this.d.getTextWrapList());
        if (this.d.getInnerLayoutConfig() == null) {
            InterfaceC743950T0c interfaceC743950T0c = this.B;
            if (interfaceC743950T0c != null) {
                String str2 = this.H;
                if (str2 != null) {
                    str = str2;
                }
                interfaceC743950T0c.LJI(new C711560Rot(str, this.F, this.G, this.D, this.C, 0, 0, 0, null, null, null, null, zBooleanValue, second, strLJIIIIZZ, null, 36832));
            }
        } else {
            InterfaceC743950T0c interfaceC743950T0c2 = this.B;
            if (interfaceC743950T0c2 != null) {
                String str3 = this.H;
                if (str3 != null) {
                    str = str3;
                }
                interfaceC743950T0c2.LJI(new C711560Rot(str, null, null, null, null, 0, 0, 0, null, null, null, null, zBooleanValue, second, strLJIIIIZZ, null, 36862));
            }
        }
        C0SYC c0syc = this.q;
        if (c0syc != null) {
            c0syc.LIZ();
        }
        List<TextStickerTextWrap> wrapList = this.d.getTextWrapList();
        Intrinsics.checkNotNullParameter(wrapList, "wrapList");
        C744010T0i c744010T0i = this.f2272m;
        InnerEffectTextLayoutConfig effectTextLayoutConfig = null;
        if (c744010T0i != null) {
            TextStickerData data = c744010T0i.getData();
            if (data != null) {
                data.setEffectTextLayoutConfig(this.d.getInnerLayoutConfig());
            }
            c744010T0i.LJ(TextStickerEditText.FillMode.getFillMode(this.d.getCurTxtMode()), this.d.getCurColor(), this.d.getAlignTxt(), C0T36.LJIIIIZZ().LIZLLL(2));
            c744010T0i.setFontSize(this.d.getFontSize());
            TextStickerData data2 = c744010T0i.getData();
            if (data2 != null) {
                effectTextLayoutConfig = data2.getEffectTextLayoutConfig();
            }
            c744010T0i.LJI(effectTextLayoutConfig, wrapList);
        } else if (LJFF().Yk1() >= this.z) {
            C0SXE.LIZ(null, "EditEffectTextStickerController");
        } else {
            TextStickerData textStickerData = new TextStickerData("", this.d.getCurTxtMode(), this.d.getCurColor(), this.d.getAlignTxt(), C0T36.LJIIIIZZ().LIZLLL(2), null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, getFontSize(), null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -134217760, 4194303, null);
            Point editInputScreenCenterPoint = this.d.getEditInputScreenCenterPoint();
            Intrinsics.checkNotNullExpressionValue(editInputScreenCenterPoint, "getEditInputScreenCenterPoint(...)");
            textStickerData.setEditCenterPoint(editInputScreenCenterPoint);
            textStickerData.setTextWrapList(wrapList);
            textStickerData.setEffectTextLayoutConfig(this.d.getInnerLayoutConfig());
            LIZIZ(textStickerData, false);
        }
        this.x = false;
        C0SYC c0syc2 = this.q;
        if (c0syc2 != null) {
            c0syc2.dismiss();
        }
    }

    public final void LIZIZ(TextStickerData data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.d.setData(data);
        LIZ(data);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final void LJIILIIL(int i, String str) {
        InnerEffectTextLayoutConfig effectTextLayoutConfig;
        String str2;
        TextStickerData data;
        if (str != null) {
            this.H = str;
        }
        EffectTextStickerInputLayout effectTextStickerInputLayout = this.d;
        C744010T0i c744010T0i = this.f2272m;
        if (c744010T0i != null && (data = c744010T0i.getData()) != null) {
            effectTextLayoutConfig = data.getEffectTextLayoutConfig();
        } else {
            effectTextLayoutConfig = null;
        }
        effectTextStickerInputLayout.setInnerLayoutConfig(effectTextLayoutConfig);
        LJIILJJIL(this.f2272m, i, MathKt__MathJVMKt.roundToInt(28 * this.f2270J.LIZIZ()));
        Function0<RecCoverTitleBean> function0 = this.M;
        if (function0 != null && function0.invoke() != null) {
            str2 = "recommend";
        } else {
            str2 = "default";
        }
        InterfaceC743950T0c interfaceC743950T0c = this.B;
        if (interfaceC743950T0c != null) {
            String str3 = this.H;
            if (str3 == null) {
                str3 = "";
            }
            interfaceC743950T0c.LIZ(new C711560Rot(str3, null, null, null, null, 0, 0, 0, null, null, str2, null, false, null, null, null, 64510));
        }
    }

    public final void LJIILL(EffectTextBean bean, String str) {
        InnerEffectTextLayoutConfig innerEffectTextLayoutConfigLIZ;
        List<InnerEffectTextConfig> textConfigs;
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.H = bean.LIZ.getEffectId();
        this.I = bean.LIZJ;
        float fLIZIZ = this.f2270J.LIZIZ();
        InnerEffectTextLayoutConfig innerEffectTextLayoutConfig = bean.LIZJ;
        InnerEffectTextLayoutConfig effectTextLayoutConfig = null;
        if (innerEffectTextLayoutConfig != null) {
            if (fLIZIZ == 0.0f) {
                fLIZIZ = 1.0f;
            }
            innerEffectTextLayoutConfigLIZ = C1760950vog.LIZ(innerEffectTextLayoutConfig, fLIZIZ);
        } else {
            innerEffectTextLayoutConfigLIZ = null;
        }
        C744010T0i c744010T0i = this.f2272m;
        if (c744010T0i != null) {
            TextStickerData data = c744010T0i.getData();
            if (data != null) {
                data.setEffectTextLayoutConfig(innerEffectTextLayoutConfigLIZ);
            }
            ArrayList arrayList = new ArrayList();
            if (str != null && str.length() != 0) {
                if (innerEffectTextLayoutConfigLIZ == null) {
                    TextStickerData data2 = c744010T0i.getData();
                    if (data2 != null) {
                        arrayList.add(C744300T1l.LJIIIZ(this.a, str, data2, this.f2270J.LIZIZ, this.c.getWidth(), this.c.getHeight(), (int) UIUtils.dip2Px(this.a, 32.0f), (int) UIUtils.dip2Px(this.a, 32.0f)));
                    }
                } else {
                    arrayList.add(C744300T1l.LIZJ(str, false));
                }
            } else {
                arrayList.addAll(this.d.getTextWrapList());
                if (innerEffectTextLayoutConfigLIZ != null) {
                    int size = innerEffectTextLayoutConfigLIZ.getTextConfigs().size();
                    for (int size2 = arrayList.size(); size2 < size; size2++) {
                        arrayList.add(C744300T1l.LIZJ("", false));
                    }
                }
            }
            c744010T0i.LJ(TextStickerEditText.FillMode.getFillMode(this.d.getCurTxtMode()), this.d.getCurColor(), this.d.getAlignTxt(), C0T36.LJIIIIZZ().LIZLLL(2));
            c744010T0i.setFontSize(getFontSize());
            TextStickerData data3 = c744010T0i.getData();
            if (data3 != null) {
                effectTextLayoutConfig = data3.getEffectTextLayoutConfig();
            }
            c744010T0i.LJI(effectTextLayoutConfig, arrayList);
            return;
        }
        TextStickerData textStickerData = new TextStickerData("", this.d.getCurTxtMode(), this.d.getCurColor(), this.d.getAlignTxt(), C0T36.LJIIIIZZ().LIZLLL(2), null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -32, 4194303, null);
        textStickerData.setEffectTextLayoutConfig(innerEffectTextLayoutConfigLIZ);
        Point editInputScreenCenterPoint = this.d.getEditInputScreenCenterPoint();
        Intrinsics.checkNotNullExpressionValue(editInputScreenCenterPoint, "getEditInputScreenCenterPoint(...)");
        textStickerData.setEditCenterPoint(editInputScreenCenterPoint);
        ArrayList arrayList2 = new ArrayList();
        InnerEffectTextLayoutConfig effectTextLayoutConfig2 = textStickerData.getEffectTextLayoutConfig();
        if (effectTextLayoutConfig2 != null && (textConfigs = effectTextLayoutConfig2.getTextConfigs()) != null) {
            Iterator<T> it = textConfigs.iterator();
            while (it.hasNext()) {
                it.next();
                arrayList2.add(C744300T1l.LIZJ("", false));
            }
        } else {
            arrayList2.add(C744300T1l.LIZJ("", false));
        }
        textStickerData.setFontSize(getFontSize());
        textStickerData.setTextWrapList(arrayList2);
        LIZIZ(textStickerData, false);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    public final void LJIILJJIL(C744010T0i c744010T0i, int i, int i2) {
        this.x = true;
        if (c744010T0i == null) {
            this.d.LJIIIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) C744300T1l.LJ("")), i, -1, 2, null, true, i2, LJFF().Zk1());
            this.d.setReadTextIcon(false);
            EffectTextStickerInputLayout effectTextStickerInputLayout = this.d;
            ImageView imageView = effectTextStickerInputLayout.h;
            if (imageView != null) {
                imageView.setClickable(false);
                effectTextStickerInputLayout.h.setImageResource(R.drawable.__res_0x7f081c96);
            }
            this.f2272m = null;
            return;
        }
        EffectTextStickerInputLayout effectTextStickerInputLayout2 = this.d;
        List<TextStickerTextWrap> textWrapList = c744010T0i.getTextWrapList();
        int flag = c744010T0i.getCurMode().getFlag();
        int curColor = c744010T0i.getCurColor();
        int curAlignTxt = c744010T0i.getCurAlignTxt();
        String curFontType = c744010T0i.getCurFontType();
        TextStickerData data = c744010T0i.getData();
        Intrinsics.checkNotNull(data);
        effectTextStickerInputLayout2.LJIIIZ(textWrapList, flag, curColor, curAlignTxt, curFontType, false, data.getFontSize(), LJFF().Zk1());
        EffectTextStickerInputLayout effectTextStickerInputLayout3 = this.d;
        effectTextStickerInputLayout3.setReadTextIcon(effectTextStickerInputLayout3.getSpeakingStatus());
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    public C0T0S(FragmentActivity activity, InterfaceC726790SWc gestureService, FrameLayout effectPreviewLayout, EffectTextStickerInputLayout effectInputLayout, C744170T0y effectStickerInitConfig) {
        Rect rect = new Rect();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(gestureService, "gestureService");
        Intrinsics.checkNotNullParameter(effectPreviewLayout, "effectPreviewLayout");
        Intrinsics.checkNotNullParameter(effectInputLayout, "effectInputLayout");
        Intrinsics.checkNotNullParameter(effectStickerInitConfig, "effectStickerInitConfig");
        this.a = activity;
        this.b = gestureService;
        this.c = effectPreviewLayout;
        this.d = effectInputLayout;
        this.e = null;
        this.f = effectStickerInitConfig;
        this.g = rect;
        this.h = null;
        this.i = false;
        this.j = null;
        new C738060SqX();
        this.z = 1;
        this.A = "standard";
        this.C = "0";
        String hexString = Integer.toHexString(-1);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        this.D = hexString;
        this.F = "";
        this.G = "";
        this.f2270J = new C0T0X(0, false, 0.0f, 15);
        this.f2271O = 1.0f;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
