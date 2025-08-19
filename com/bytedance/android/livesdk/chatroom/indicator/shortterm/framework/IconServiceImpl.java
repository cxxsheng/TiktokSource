package com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework;

import X.AbstractC1627460sLN;
import X.C05VH;
import X.C1407405Wb;
import X.C1407505Wc;
import X.C1627370sLE;
import X.C1627450sLM;
import X.C1627470sLO;
import X.C1627480sLP;
import X.C1627500sLR;
import X.C274780Aj3;
import X.InterfaceC1162304Zu;
import X.InterfaceC1627390sLG;
import X.InterfaceC1627490sLQ;
import X.InterfaceC1627770sLs;
import X.InterfaceC1627950sMA;
import X.InterfaceC1627960sMB;
import X.InterfaceC1627970sMC;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.DisposableObserverDelegate;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.ShortTermIndicatorUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.utils.AbiHelper;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.ITempShortTermManager;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.subjects.CompletableSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS110S0400000_32;
import kotlin.jvm.internal.ALambdaS18S0410000_32;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes27.dex */
public final class IconServiceImpl<STATE> implements InterfaceC1627770sLs<STATE>, Disposable {
    public final IIconModel<STATE> a;
    public Context b;
    public final CompletableSubject c;
    public final CompletableSubject d;
    public final CompositeDisposable e;
    public boolean f;
    public MiddlewareRoomContext g;
    public InterfaceC1627390sLG h;
    public FrameLayout i;
    public boolean j;
    public STATE k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1627490sLQ f6275m;
    public C1627450sLM n;
    public boolean o;
    public boolean p;
    public Disposable q;
    public Observable<Long> r;
    public Long s;

    @Override // X.InterfaceC1627770sLs
    public final Observable<Long> LIZLLL() {
        return this.r;
    }

    @Override // X.InterfaceC1627770sLs
    public final Long LJI() {
        return this.s;
    }

    @Override // X.InterfaceC1627770sLs
    public final STATE getCurrentState() {
        return this.k;
    }

    @Override // X.InterfaceC1627770sLs
    public final InterfaceC1627490sLQ getCurrentView() {
        return this.f6275m;
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJ() {
        LIZIZ(true);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override // X.InterfaceC1627770sLs
    /* renamed from: LJIIL, reason: merged with bridge method [inline-methods] */
    public final MiddlewareRoomContext getDataContext() {
        MiddlewareRoomContext middlewareRoomContext = this.g;
        if (middlewareRoomContext != null) {
            return middlewareRoomContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataContext");
        return null;
    }

    @Override // X.InterfaceC1627770sLs
    public final Context getContext() {
        Context context = this.b;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    @Override // X.InterfaceC1627770sLs
    public final Long LJIILLIIL() {
        if (this.s != null) {
            return Long.valueOf(MathKt__MathJVMKt.roundToLong(r0.longValue() / 1000));
        }
        return null;
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJIL() {
        C1627370sLE c1627370sLELJIIIIZZ = LJIIIIZZ();
        if (c1627370sLELJIIIIZZ != null) {
            InterfaceC1627390sLG interfaceC1627390sLG = this.h;
            if (interfaceC1627390sLG == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stiManager");
                interfaceC1627390sLG = null;
            }
            interfaceC1627390sLG.kI(c1627370sLELJIIIIZZ);
        }
    }

    @Override // X.InterfaceC1627790sLu
    public final void showNormalState() {
        if (!this.f) {
            return;
        }
        InterfaceC1627390sLG interfaceC1627390sLG = this.h;
        if (interfaceC1627390sLG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stiManager");
            interfaceC1627390sLG = null;
        }
        ITempShortTermManager iTempShortTermManagerGY = interfaceC1627390sLG.gY();
        if (iTempShortTermManagerGY != null) {
            iTempShortTermManagerGY.LJII(this.a);
        }
    }

    @Override // X.InterfaceC1627790sLu
    public final void LJFF() {
        if (!this.f) {
            return;
        }
        InterfaceC1627390sLG interfaceC1627390sLG = this.h;
        FrameLayout frameLayout = null;
        if (interfaceC1627390sLG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stiManager");
            interfaceC1627390sLG = null;
        }
        ITempShortTermManager iTempShortTermManagerGY = interfaceC1627390sLG.gY();
        if (iTempShortTermManagerGY != null) {
            IIconModel<STATE> iIconModel = this.a;
            FrameLayout frameLayout2 = this.i;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                frameLayout = frameLayout2;
            }
            iTempShortTermManagerGY.LJIIIIZZ(iIconModel, frameLayout);
        }
    }

    public final C1627370sLE LJIIIIZZ() {
        InterfaceC1627390sLG interfaceC1627390sLG = this.h;
        Object obj = null;
        if (interfaceC1627390sLG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stiManager");
            interfaceC1627390sLG = null;
        }
        Iterator<T> it = interfaceC1627390sLG.getIcons().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C1627370sLE c1627370sLE = (C1627370sLE) next;
            if (c1627370sLE.LIZ == this.a.LJIILJJIL()) {
                View view = c1627370sLE.LIZIZ;
                FrameLayout frameLayout = this.i;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    frameLayout = null;
                }
                if (Intrinsics.areEqual(view, frameLayout)) {
                    obj = next;
                    break;
                }
            }
        }
        return (C1627370sLE) obj;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (this.f && !isDisposed()) {
            this.a.onDestroy();
        }
        if (this.f) {
            C1627370sLE c1627370sLELJIIIIZZ = LJIIIIZZ();
            InterfaceC1627390sLG interfaceC1627390sLG = null;
            if (c1627370sLELJIIIIZZ != null) {
                InterfaceC1627390sLG interfaceC1627390sLG2 = this.h;
                if (interfaceC1627390sLG2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stiManager");
                    interfaceC1627390sLG2 = null;
                }
                interfaceC1627390sLG2.U70(c1627370sLELJIIIIZZ);
            }
            InterfaceC1627390sLG interfaceC1627390sLG3 = this.h;
            if (interfaceC1627390sLG3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stiManager");
            } else {
                interfaceC1627390sLG = interfaceC1627390sLG3;
            }
            ITempShortTermManager iTempShortTermManagerGY = interfaceC1627390sLG.gY();
            if (iTempShortTermManagerGY != null) {
                iTempShortTermManagerGY.LJFF(this.a);
            }
        }
        LIZIZ(false);
        this.l.dispose();
        this.e.dispose();
        this.c.onComplete();
    }

    @Override // X.InterfaceC1627770sLs
    public final void performClick() {
        C1627370sLE c1627370sLELJIIIIZZ = LJIIIIZZ();
        if (c1627370sLELJIIIIZZ != null) {
            if (c1627370sLELJIIIIZZ.LJ) {
                ShortTermIndicatorUtils.LIZIZ(c1627370sLELJIIIIZZ, "click");
            } else {
                InterfaceC1627390sLG interfaceC1627390sLG = this.h;
                if (interfaceC1627390sLG == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stiManager");
                    interfaceC1627390sLG = null;
                }
                int iRe1 = interfaceC1627390sLG.re1(c1627370sLELJIIIIZZ);
                Lazy lazy = ShortTermIndicatorUtils.LIZ;
                if (iRe1 >= 0) {
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("icon_name", String.valueOf(c1627370sLELJIIIIZZ.LIZ)), TuplesKt.to("icon_order", String.valueOf(iRe1)), TuplesKt.to("icon_description", c1627370sLELJIIIIZZ.LIZLLL));
                    ShortTermIndicatorUtils.LIZ(mapMutableMapOf, c1627370sLELJIIIIZZ);
                    MiddlewareLiveLogger.inst().sendLog("icon_click", mapMutableMapOf, Room.class, C274780Aj3.class);
                }
            }
        }
        this.a.onClick();
    }

    @Override // X.InterfaceC1627770sLs
    public final boolean LJIIJJI(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return this.l.add(disposable);
    }

    @Override // X.InterfaceC1627770sLs
    public final boolean LJIJI(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return this.e.add(disposable);
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJII(STATE state) {
        Intrinsics.checkNotNullParameter(state, "state");
        LIZIZ(false);
        STATE state2 = this.k;
        this.k = state;
        this.l.clear();
        LIZ(state2, state);
    }

    @Override // X.InterfaceC1627790sLu
    public final long LJIIZILJ(int i) {
        if (!this.f) {
            return 0L;
        }
        InterfaceC1627390sLG interfaceC1627390sLG = this.h;
        if (interfaceC1627390sLG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stiManager");
            interfaceC1627390sLG = null;
        }
        ITempShortTermManager iTempShortTermManagerGY = interfaceC1627390sLG.gY();
        if (iTempShortTermManagerGY == null) {
            return 0L;
        }
        return iTempShortTermManagerGY.LIZIZ(this.a, i);
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJIJJLI(String txt) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        LIZIZ(false);
        InterfaceC1627490sLQ interfaceC1627490sLQ = this.f6275m;
        if (interfaceC1627490sLQ instanceof InterfaceC1627970sMC) {
            ((InterfaceC1627970sMC) interfaceC1627490sLQ).setLabel(txt);
        }
    }

    public IconServiceImpl(IIconModel<STATE> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        CompletableSubject completableSubject = new CompletableSubject();
        this.c = completableSubject;
        this.d = completableSubject;
        this.e = new CompositeDisposable();
        this.k = model.LIZ();
        this.l = new CompositeDisposable();
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.q = emptyDisposable;
        Observable<Long> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        this.r = observableEmpty;
    }

    public final void LIZIZ(boolean z) {
        this.q.dispose();
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.q = emptyDisposable;
        Observable<Long> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        this.r = observableEmpty;
        this.s = null;
        if (z) {
            InterfaceC1627490sLQ interfaceC1627490sLQ = this.f6275m;
            if (interfaceC1627490sLQ instanceof InterfaceC1627970sMC) {
                ((InterfaceC1627970sMC) interfaceC1627490sLQ).setLabel(null);
            }
        }
    }

    @Override // X.InterfaceC1627770sLs
    public final C1627450sLM LIZJ(int i) throws Throwable {
        MiddlewareRoomContext dataContext = getDataContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), i, (ViewGroup) ((InterfaceC1162304Zu) dataContext.L7.LIZ(dataContext, MiddlewareRoomContext.z8[263])).getValue(), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1627450sLM(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 0L, 6);
    }

    @Override // X.InterfaceC1627770sLs
    public final <T extends InterfaceC1627490sLQ> T LJIIIZ(Class<T> templateClass) {
        Intrinsics.checkNotNullParameter(templateClass, "templateClass");
        if (templateClass.isAssignableFrom(InterfaceC1627960sMB.class)) {
            return new C1407405Wb(getContext());
        }
        if (templateClass.isAssignableFrom(InterfaceC1627950sMA.class)) {
            return new TiltedIconTemplate(getContext());
        }
        if (templateClass.isAssignableFrom(ITiltedTempIconTemplate.class)) {
            return new C05VH(getContext());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("templateClass ");
        sb.append(templateClass);
        sb.append(" is not supported");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final void onStiEvent(AbstractC1627460sLN abstractC1627460sLN) {
        boolean z;
        long j;
        ViewGroup viewGroup;
        if (!Intrinsics.areEqual(abstractC1627460sLN.LIZ(), LJIIIIZZ())) {
            return;
        }
        if (abstractC1627460sLN instanceof C1627470sLO) {
            if (this.o) {
                return;
            }
            InterfaceC1627490sLQ interfaceC1627490sLQ = this.f6275m;
            C1627450sLM c1627450sLM = this.n;
            if (interfaceC1627490sLQ != null && c1627450sLM != null) {
                this.n = null;
                ViewParent parent = c1627450sLM.LIZ.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1627450sLM.LIZ);
                }
                MiddlewareRoomContext dataContext = getDataContext();
                FrameLayout frameLayout = (FrameLayout) ((InterfaceC1162304Zu) dataContext.L7.LIZ(dataContext, MiddlewareRoomContext.z8[263])).getValue();
                if (frameLayout != null) {
                    if (!c1627450sLM.LIZJ) {
                        View viewFindViewWithTag = frameLayout.findViewWithTag("no_clip_children_container");
                        Intrinsics.checkNotNull(viewFindViewWithTag);
                        frameLayout = (FrameLayout) viewFindViewWithTag;
                    }
                    if (frameLayout != null) {
                        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(12);
                        int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(60);
                        int[] iArr = {0, 0};
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(frameLayout, iArr);
                        C1627470sLO c1627470sLO = (C1627470sLO) abstractC1627460sLN;
                        LayoutParamExtensionsKt.LIZ(frameLayout, c1627450sLM.LIZ, Integer.valueOf(iLJIIJ - iArr[0]), Integer.valueOf((c1627470sLO.LIZIZ.top + iLJIIJ2) - iArr[1]), null, 230);
                        this.a.onEntryEvent(c1627450sLM, IIconModel.EntryEvent.Start);
                        View view = c1627450sLM.LIZ;
                        long j2 = c1627450sLM.LIZIZ;
                        float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(-24);
                        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), 0, LayoutParamExtensionsKt.LJIIIIZZ(view)), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), 0, LayoutParamExtensionsKt.LIZLLL(view)));
                        int measuredWidth = view.getMeasuredWidth();
                        view.setScaleX(1.0f);
                        view.setScaleY(1.0f);
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", fLJIIIZ - measuredWidth, 0.0f);
                        objectAnimatorOfFloat.setDuration(300L);
                        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                        AnimatorSet animatorSetScaleAnimatorOf = AnimatorUtilsKt.scaleAnimatorOf(view, 1.0f, 1.05f, 0.0f);
                        animatorSetScaleAnimatorOf.setStartDelay(j2 + 300);
                        animatorSetScaleAnimatorOf.setDuration(250L);
                        animatorSetScaleAnimatorOf.setInterpolator(new AccelerateDecelerateInterpolator());
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(objectAnimatorOfFloat).with(animatorSetScaleAnimatorOf);
                        Disposable disposableLIZ = Disposables.LIZ(new AActionS592S0100000_32(animatorSet, 16));
                        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
                        LJIJI(disposableLIZ);
                        AnimatorUtilsKt.doOnEnd(animatorSet, new ALambdaS110S0400000_32(frameLayout, (FrameLayout) c1627450sLM, (C1627450sLM) this, disposableLIZ, (Disposable) 3));
                        animatorSet.start();
                        if (interfaceC1627490sLQ.getView().getParent() == null) {
                            z = true;
                            j = 300;
                            LayoutParamExtensionsKt.LIZ(frameLayout, interfaceC1627490sLQ.getView(), Integer.valueOf(c1627470sLO.LIZIZ.left - iArr[0]), Integer.valueOf(c1627470sLO.LIZIZ.top - iArr[1]), 51, 102);
                        } else {
                            z = false;
                            j = 300;
                        }
                        Animator entryAnimation = interfaceC1627490sLQ.getEntryAnimation(c1627450sLM.LIZIZ + j);
                        Disposable disposableLIZ2 = Disposables.LIZ(new AActionS592S0100000_32(entryAnimation, 17));
                        Intrinsics.checkNotNullExpressionValue(disposableLIZ2, "fromAction(...)");
                        LJIJI(disposableLIZ2);
                        AnimatorUtilsKt.doOnEnd(entryAnimation, new ALambdaS18S0410000_32(z, (boolean) frameLayout, (FrameLayout) interfaceC1627490sLQ, (InterfaceC1627490sLQ) this, disposableLIZ2, (Disposable) 0));
                        entryAnimation.start();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (abstractC1627460sLN instanceof C1627480sLP) {
            C1627450sLM c1627450sLM2 = this.n;
            if (c1627450sLM2 != null) {
                this.n = null;
                this.a.onEntryEvent(c1627450sLM2, IIconModel.EntryEvent.Skip);
            }
            this.a.onAppear();
        }
    }

    @Override // X.InterfaceC1627790sLu
    public final int LJIILL(int i, long j) {
        if (!this.f) {
            return 0;
        }
        InterfaceC1627390sLG interfaceC1627390sLG = this.h;
        if (interfaceC1627390sLG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stiManager");
            interfaceC1627390sLG = null;
        }
        ITempShortTermManager iTempShortTermManagerGY = interfaceC1627390sLG.gY();
        if (iTempShortTermManagerGY != null) {
            iTempShortTermManagerGY.LJ(this.a, i, j);
        }
        return 0;
    }

    public final ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo LJIILJJIL(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC1627390sLG interfaceC1627390sLG = this.h;
        InterfaceC1627390sLG interfaceC1627390sLG2 = null;
        if (interfaceC1627390sLG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stiManager");
            interfaceC1627390sLG = null;
        }
        if (interfaceC1627390sLG.gY() == null) {
            return null;
        }
        InterfaceC1627390sLG interfaceC1627390sLG3 = this.h;
        if (interfaceC1627390sLG3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stiManager");
        } else {
            interfaceC1627390sLG2 = interfaceC1627390sLG3;
        }
        ITempShortTermManager iTempShortTermManagerGY = interfaceC1627390sLG2.gY();
        Intrinsics.checkNotNull(iTempShortTermManagerGY);
        return iTempShortTermManagerGY.hasStrategyType(key, i);
    }

    public final void LIZ(STATE state, STATE state2) {
        boolean z;
        C1627370sLE c1627370sLE;
        boolean z2;
        C1627450sLM c1627450sLMLJIJJ;
        if (isDisposed()) {
            return;
        }
        InterfaceC1627490sLQ interfaceC1627490sLQ = this.f6275m;
        C1627370sLE c1627370sLELJIIIIZZ = LJIIIIZZ();
        InterfaceC1627490sLQ interfaceC1627490sLQLJIIIIZZ = this.a.LJIIIIZZ(state2);
        Lazy lazy = ShortTermIndicatorUtils.LIZ;
        getDataContext().Hl1().getValue().longValue();
        String typeId = String.valueOf(this.a.LJIILJJIL());
        boolean zBooleanValue = getDataContext().LJJJJZI().getValue().booleanValue();
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        boolean z3 = false;
        if ((!zBooleanValue && LandscapeNewStyleUtils.LIZIZ()) || ((((Boolean) ShortTermIndicatorUtils.LIZ.getValue()).booleanValue() && AbiHelper.inst().isHostAbi32()) || this.p)) {
            z = true;
        } else {
            z = false;
        }
        this.o = z;
        FrameLayout frameLayout = null;
        if (interfaceC1627490sLQLJIIIIZZ != null) {
            if (this.n == null && (c1627450sLMLJIJJ = this.a.LJIJJ(state2, state)) != null) {
                this.n = c1627450sLMLJIJJ;
                if (this.o) {
                    int iLJIILJJIL = this.a.LJIILJJIL();
                    FrameLayout frameLayout2 = this.i;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        frameLayout2 = null;
                    }
                    c1627370sLE = new C1627370sLE(iLJIILJJIL, frameLayout2, 0L, this.a.LJJIII(), this.a.LJJ(), this.a.LJJIFFI());
                } else {
                    long j = c1627450sLMLJIJJ.LIZIZ + 300 + 700;
                    int iLJIILJJIL2 = this.a.LJIILJJIL();
                    FrameLayout frameLayout3 = this.i;
                    if (frameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        frameLayout3 = null;
                    }
                    c1627370sLE = new C1627370sLE(iLJIILJJIL2, frameLayout3, j, this.a.LJJIII(), this.a.LJJ(), this.a.LJJIFFI());
                }
            } else {
                int iLJIILJJIL3 = this.a.LJIILJJIL();
                FrameLayout frameLayout4 = this.i;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    frameLayout4 = null;
                }
                c1627370sLE = new C1627370sLE(iLJIILJJIL3, frameLayout4, 0L, this.a.LJJIII(), this.a.LJJ(), this.a.LJJIFFI());
            }
        } else {
            c1627370sLE = null;
        }
        if (!Intrinsics.areEqual(interfaceC1627490sLQLJIIIIZZ, interfaceC1627490sLQ)) {
            if (interfaceC1627490sLQ != null) {
                FrameLayout frameLayout5 = this.i;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    frameLayout5 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout5, interfaceC1627490sLQ.getView());
            }
            if (interfaceC1627490sLQLJIIIIZZ != null) {
                FrameLayout frameLayout6 = this.i;
                if (frameLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    frameLayout6 = null;
                }
                frameLayout6.addView(interfaceC1627490sLQLJIIIIZZ.getView());
                FrameLayout frameLayout7 = this.i;
                if (frameLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    frameLayout7 = null;
                }
                frameLayout7.getLayoutParams().width = this.a.getIconWidth();
            }
        }
        this.f6275m = interfaceC1627490sLQLJIIIIZZ;
        if (c1627370sLE == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (c1627370sLELJIIIIZZ == null) {
            z3 = true;
        }
        if (z2 ^ z3) {
            if (c1627370sLELJIIIIZZ != null) {
                InterfaceC1627390sLG interfaceC1627390sLG = this.h;
                if (interfaceC1627390sLG == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stiManager");
                    interfaceC1627390sLG = null;
                }
                interfaceC1627390sLG.U70(c1627370sLELJIIIIZZ);
                InterfaceC1627390sLG interfaceC1627390sLG2 = this.h;
                if (interfaceC1627390sLG2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stiManager");
                    interfaceC1627390sLG2 = null;
                }
                ITempShortTermManager iTempShortTermManagerGY = interfaceC1627390sLG2.gY();
                if (iTempShortTermManagerGY != null) {
                    iTempShortTermManagerGY.LJFF(this.a);
                }
            }
            if (c1627370sLE != null) {
                InterfaceC1627390sLG interfaceC1627390sLG3 = this.h;
                if (interfaceC1627390sLG3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stiManager");
                    interfaceC1627390sLG3 = null;
                }
                interfaceC1627390sLG3.Bx(c1627370sLE);
                InterfaceC1627390sLG interfaceC1627390sLG4 = this.h;
                if (interfaceC1627390sLG4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stiManager");
                    interfaceC1627390sLG4 = null;
                }
                ITempShortTermManager iTempShortTermManagerGY2 = interfaceC1627390sLG4.gY();
                if (iTempShortTermManagerGY2 != null) {
                    iTempShortTermManagerGY2.LIZJ(this.a);
                }
                if (C1407505Wc.LIZ.getValue().booleanValue()) {
                    int iLJIILJJIL4 = this.a.LJIILJJIL();
                    FrameLayout frameLayout8 = this.i;
                    if (frameLayout8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    } else {
                        frameLayout = frameLayout8;
                    }
                    C1627500sLR.LIZ(iLJIILJJIL4, frameLayout, -1L);
                }
            }
        }
        this.a.LJJII(state, state2, interfaceC1627490sLQLJIIIIZZ);
        this.j = true;
    }

    @Override // X.InterfaceC1627770sLs
    @Deprecated(message = "计划删除，请勿新增使用")
    public final ImageView LJIILIIL(float f, float f2, int i) {
        AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, new FrameLayout.LayoutParams((int) UtilityKotlinExtentionsKt.LJIIIZ(f), (int) UtilityKotlinExtentionsKt.LJIIIZ(f2)));
        appCompatImageView.setImageResource(i);
        return appCompatImageView;
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJIIJ(long j, Long l, Object obj, Function1 function1) {
        long jLongValue;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 500;
        }
        if (function1 == null) {
            function1 = IconServiceImpl$startCountDown$realTransformer$1.INSTANCE;
        }
        LIZIZ(false);
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        DisposableObserverDelegate disposableObserverDelegate = new DisposableObserverDelegate(publishSubjectCreate, new IconServiceImpl$startCountDown$disposableObserver$1(publishSubjectCreate));
        LJIIJJI(disposableObserverDelegate);
        this.q = disposableObserverDelegate;
        Disposable disposableSubscribe = publishSubjectCreate.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS255S0300000_32((IconServiceImpl) this, (IconServiceImpl<Object>) function1, (Function1<? super Long, String>) obj, (Object) 12), 115));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIJI(disposableSubscribe);
        this.s = Long.valueOf(j);
        RxUtilKt.LIZJ(j, jLongValue).observeOn(AndroidSchedulers.mainThread()).subscribe(disposableObserverDelegate);
        this.r = publishSubjectCreate;
    }
}
