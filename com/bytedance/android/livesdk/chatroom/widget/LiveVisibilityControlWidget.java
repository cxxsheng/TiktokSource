package com.bytedance.android.livesdk.chatroom.widget;

import X.C04YG;
import X.C06FF;
import X.C06JX;
import X.C06YA;
import X.C06YF;
import X.C06YO;
import X.C06YP;
import X.C07F3;
import X.C1576205zZ;
import X.C1668706Yo;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1616790s4A;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import Y.AObjectS143S0100000_3;
import Y.AUListenerS0S0100001_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.room.api.visibilitycontrol.LiveVisibilityControl;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveVisibilityControlWidget extends LiveRecyclableWidget implements Observer<KVData>, C06YF {
    public static final /* synthetic */ int x = 0;
    public final String a;
    public WidgetManager b;
    public boolean c;
    public boolean d;
    public final List<C06YP> e;
    public final List<C06YP> f;
    public final List<C06YP> g;
    public final List<C06YP> h;
    public final List<C06YP> i;
    public final List<C06YP> j;
    public final Map<LiveVisibilityControl.KEY, C06YP> k;
    public Observable<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6408m;
    public IVisibilityControlBrickService n;
    public IVisibilityControlService o;
    public C06YA p;
    public CompositeDisposable q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f6409t;
    public int u;
    public final List<Animator> v;
    public boolean w;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        this.w = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        Eh();
        C06YA c06ya = this.p;
        if (c06ya != null) {
            ((InterfaceC1162304Zu) c06ya.j.LIZ(c06ya, C06YA.q[6])).setValue(Boolean.FALSE);
        }
        this.w = true;
    }

    public final void Ch() {
        WidgetInfo widgetInfo = getWidgetInfo(C06JX.class);
        if (widgetInfo != null) {
            int[] locationOnScreen = widgetInfo.getLocationOnScreen();
            int i = locationOnScreen[0];
            this.f6409t = i;
            this.r = locationOnScreen[1];
            this.u = i + widgetInfo.getContentViewWidth();
            this.s = this.r + widgetInfo.getContentViewHeight();
        }
    }

    public LiveVisibilityControlWidget() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerVisibilityControllerWidget[");
        sb.append(hashCode());
        sb.append(']');
        this.a = StringBuilderCache.release(sb);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
        this.q = new CompositeDisposable();
        this.v = new ArrayList();
    }

    public final void Eh() {
        Observable<Unit> observableObserveOn;
        ALogger.d(this.a, "--resetHideViewTask");
        Disposable disposableLJII = null;
        this.l = null;
        IVisibilityControlService iVisibilityControlService = this.o;
        if (iVisibilityControlService == null || (observableObserveOn = iVisibilityControlService.startVisibilityTimer()) == null) {
            observableObserveOn = Observable.timer(5000L, TimeUnit.MILLISECONDS).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(445), 28)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        }
        this.l = observableObserveOn;
        Disposable disposable = this.f6408m;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<Unit> observable = this.l;
        if (observable != null) {
            disposableLJII = RxUtilKt.LJII(observable, new ALambdaS887S0100000_3(this, 695));
        }
        this.f6408m = disposableLJII;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService;
        int iHashCode;
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService2;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start onUnload: dataCenter:");
        sb.append(this.dataCenter.hashCode());
        sb.append(", viewControlService:");
        IVisibilityControlBrickService iVisibilityControlBrickService = this.n;
        if (iVisibilityControlBrickService != null) {
            iVisibilityControlServiceProvideVisibilityControlService = iVisibilityControlBrickService.provideVisibilityControlService(this.dataCenter);
        } else {
            iVisibilityControlServiceProvideVisibilityControlService = null;
        }
        if (iVisibilityControlServiceProvideVisibilityControlService != null) {
            iHashCode = iVisibilityControlServiceProvideVisibilityControlService.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.d(str, StringBuilderCache.release(sb));
        this.dataCenter.removeObserver(this);
        this.w = false;
        this.b = null;
        ((LinkedHashMap) this.k).clear();
        ((ArrayList) this.e).clear();
        ((ArrayList) this.f).clear();
        ((ArrayList) this.g).clear();
        ((ArrayList) this.h).clear();
        ((ArrayList) this.i).clear();
        ((ArrayList) this.j).clear();
        this.p = null;
        IVisibilityControlBrickService iVisibilityControlBrickService2 = this.n;
        if (iVisibilityControlBrickService2 != null && (iVisibilityControlServiceProvideVisibilityControlService2 = iVisibilityControlBrickService2.provideVisibilityControlService(this.dataCenter)) != null) {
            iVisibilityControlServiceProvideVisibilityControlService2.clearControlWidget();
        }
        this.n = null;
        ((ArrayList) this.v).clear();
        Disposable disposable = this.f6408m;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.f6408m = null;
        this.q.dispose();
    }

    public static void Dh(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((C06YP) it.next()).LIZ();
        }
    }

    @Override // X.C06YF
    public final NextLiveData<Integer> Pa(LiveVisibilityControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C06YP c06yp = (C06YP) ((LinkedHashMap) this.k).get(key);
        if (c06yp == null) {
            return null;
        }
        return c06yp.LJIILIIL;
    }

    @Override // X.C06YF
    public final void removeControlItem(LiveVisibilityControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C06YP c06yp = (C06YP) ((LinkedHashMap) this.k).get(key);
        if (c06yp != null) {
            switch (C1668706Yo.LIZ[c06yp.LIZLLL.ordinal()]) {
                case 1:
                    ((ArrayList) this.g).remove(c06yp);
                    return;
                case 2:
                    ((ArrayList) this.h).remove(c06yp);
                    return;
                case 3:
                    ((ArrayList) this.i).remove(c06yp);
                    return;
                case 4:
                    ((ArrayList) this.j).remove(c06yp);
                    return;
                case 5:
                    ((ArrayList) this.e).remove(c06yp);
                    return;
                case 6:
                    ((ArrayList) this.f).remove(c06yp);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // X.C06YF
    public final void addControlItem(C06YP item) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        Intrinsics.checkNotNullParameter(item, "item");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start addControl Item for ");
        sb.append(item.LIZ.getDescribe());
        ALogger.d(str, StringBuilderCache.release(sb));
        removeControlItem(item.LIZ);
        LiveVisibilityControl.Type type = item.LIZLLL;
        int[] iArr = C1668706Yo.LIZ;
        switch (iArr[type.ordinal()]) {
            case 1:
                ((ArrayList) this.g).add(item);
                break;
            case 2:
                ((ArrayList) this.h).add(item);
                break;
            case 3:
                ((ArrayList) this.i).add(item);
                break;
            case 4:
                ((ArrayList) this.j).add(item);
                break;
            case 5:
                ((ArrayList) this.e).add(item);
                break;
            case 6:
                ((ArrayList) this.f).add(item);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        View view = item.LIZJ;
        view.setAlpha(1.0f);
        view.setTranslationY(0.0f);
        view.setTranslationX(0.0f);
        this.k.put(item.LIZ, item);
        C06YA c06ya = this.p;
        boolean z = false;
        if (c06ya != null && (interfaceC1162204ZtFl1 = c06ya.fl1()) != null && interfaceC1162204ZtFl1.getValue().booleanValue()) {
            z = true;
        }
        boolean z2 = !z;
        Integer value = item.LJIILIIL.getValue();
        if (value != null && value.intValue() == z2) {
            return;
        }
        ((ArrayList) this.v).clear();
        switch (iArr[item.LIZLLL.ordinal()]) {
            case 1:
                Bh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 2:
                wh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 3:
                zh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 4:
                Ah(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 5:
                xh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 6:
                vh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(this.v);
        animatorSet.start();
        String str2 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("add control item and init it's status Item:[");
        sb2.append(item.LIZ.getDescribe());
        sb2.append("] Visibility to [");
        sb2.append(z);
        sb2.append(']');
        ALogger.d(str2, StringBuilderCache.release(sb2));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C06YA c06ya;
        RoomContext roomContextLIZLLL;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4ABm1;
        ViewGroup value;
        C06YO c06yo;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -1836833765 && key.equals("cmd_widget_loaded")) {
                Ch();
                WidgetManager widgetManager = this.b;
                if (widgetManager != null) {
                    Map<Widget, ViewGroup> widgetViewGroupHashMap = widgetManager.widgetViewGroupHashMap;
                    Intrinsics.checkNotNullExpressionValue(widgetViewGroupHashMap, "widgetViewGroupHashMap");
                    for (Map.Entry<Widget, ViewGroup> entry : widgetViewGroupHashMap.entrySet()) {
                        LifecycleOwner lifecycleOwner = (Widget) entry.getKey();
                        LiveVisibilityControl liveVisibilityControl = (LiveVisibilityControl) lifecycleOwner.getClass().getAnnotation(LiveVisibilityControl.class);
                        if (liveVisibilityControl != null && (value = entry.getValue()) != null) {
                            LiveVisibilityControl.KEY key2 = liveVisibilityControl.key();
                            if (lifecycleOwner instanceof C06YO) {
                                c06yo = (C06YO) lifecycleOwner;
                            } else {
                                c06yo = null;
                            }
                            addControlItem(new C06YP(key2, liveVisibilityControl.type(), liveVisibilityControl.style(), value, liveVisibilityControl.attachMarginDp(), liveVisibilityControl.needDynamicControl(), liveVisibilityControl.ignoreLock(), c06yo, liveVisibilityControl.reverse()));
                        }
                    }
                    C06YA c06ya2 = this.p;
                    if (c06ya2 != null) {
                        String str = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initViewList: tmp list size:");
                        sb.append(((ArrayList) c06ya2.k).size());
                        ALogger.d(str, StringBuilderCache.release(sb));
                        Iterator it = ((ArrayList) c06ya2.k).iterator();
                        while (it.hasNext()) {
                            addControlItem((C06YP) it.next());
                        }
                        ((ArrayList) c06ya2.k).clear();
                    }
                    this.c = true;
                    C04YG c04yg = RoomContext.R9;
                    RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
                    if (roomContextLIZLLL2 != null && roomContextLIZLLL2.LLFZ() && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2)) != null && (interfaceC1616790s4ABm1 = roomContextLIZLLL.bm1()) != null) {
                        interfaceC1616790s4ABm1.LIZ(Boolean.TRUE);
                    }
                    ALogger.d(this.a, "init complete. size: \ndirect[" + ((ArrayList) this.e).size() + "]\nalpha[" + ((ArrayList) this.f).size() + "]\ntop[" + ((ArrayList) this.g).size() + "]\nbottom[" + ((ArrayList) this.h).size() + "]\nleft[" + ((ArrayList) this.i).size() + "]\nright[" + ((ArrayList) this.j).size() + "]\n");
                    if (this.d && (c06ya = this.p) != null) {
                        c06ya.jl1(c06ya.fl1().getValue().booleanValue());
                        ALogger.w(this.a, "beforeInitStatusChangeFlag == true, refresh status");
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService;
        Integer numValueOf;
        WidgetManager widgetManager;
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService2;
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService3;
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService4;
        IVisibilityControlBrickService iVisibilityControlBrickService = (IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class);
        this.n = iVisibilityControlBrickService;
        C06YA c06yaProvideContext = null;
        if (iVisibilityControlBrickService != null) {
            iVisibilityControlServiceProvideVisibilityControlService = iVisibilityControlBrickService.provideVisibilityControlService(this.dataCenter);
        } else {
            iVisibilityControlServiceProvideVisibilityControlService = null;
        }
        this.o = iVisibilityControlServiceProvideVisibilityControlService;
        if (iVisibilityControlServiceProvideVisibilityControlService != null) {
            iVisibilityControlServiceProvideVisibilityControlService.registerControlWidget(this);
        }
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start onLoad: dataCenter:");
        sb.append(this.dataCenter.hashCode());
        sb.append(", viewControlService:");
        IVisibilityControlBrickService iVisibilityControlBrickService2 = this.n;
        if (iVisibilityControlBrickService2 != null && (iVisibilityControlServiceProvideVisibilityControlService4 = iVisibilityControlBrickService2.provideVisibilityControlService(this.dataCenter)) != null) {
            numValueOf = Integer.valueOf(iVisibilityControlServiceProvideVisibilityControlService4.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.d(str, StringBuilderCache.release(sb));
        this.c = false;
        this.d = false;
        IVisibilityControlBrickService iVisibilityControlBrickService3 = this.n;
        if (iVisibilityControlBrickService3 != null && (iVisibilityControlServiceProvideVisibilityControlService3 = iVisibilityControlBrickService3.provideVisibilityControlService(this.dataCenter)) != null) {
            widgetManager = iVisibilityControlServiceProvideVisibilityControlService3.getWidgetManager();
        } else {
            widgetManager = null;
        }
        this.b = widgetManager;
        this.w = false;
        this.q = new CompositeDisposable();
        ((ArrayList) this.v).clear();
        IVisibilityControlBrickService iVisibilityControlBrickService4 = this.n;
        if (iVisibilityControlBrickService4 != null && (iVisibilityControlServiceProvideVisibilityControlService2 = iVisibilityControlBrickService4.provideVisibilityControlService(this.dataCenter)) != null) {
            c06yaProvideContext = iVisibilityControlServiceProvideVisibilityControlService2.provideContext();
        }
        this.p = c06yaProvideContext;
        if (c06yaProvideContext != null) {
            c06yaProvideContext.jl1(c06yaProvideContext.b);
            Disposable disposableSubscribe = c06yaProvideContext.fl1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c06yaProvideContext, 94), 451));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.q);
            }
            Disposable disposableSubscribe2 = ((InterfaceC1616790s4A) c06yaProvideContext.l.LIZ(c06yaProvideContext, C06YA.q[7])).onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 694), 451));
            if (disposableSubscribe2 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.q);
            }
        }
        C06FF c06ff = (C06FF) getViewModel(C06FF.class);
        c06ff.c.observe(this, new AObjectS143S0100000_3(this, 100));
        c06ff.g.observe(this, new AObjectS143S0100000_3(this, 101));
        this.dataCenter.observe("cmd_widget_loaded", this);
        C07F3.LIZLLL().LIZ.observe(this, new AObjectS143S0100000_3(this, 102));
    }

    public final Animator Ig(View view, float f, long j) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), f);
        objectAnimatorOfFloat.setInterpolator(new C1576205zZ());
        objectAnimatorOfFloat.setDuration(j);
        return objectAnimatorOfFloat;
    }

    @Override // X.C06YF
    public final void Aa(LiveVisibilityControl.KEY key, boolean z, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        C06YP c06yp = (C06YP) ((LinkedHashMap) this.k).get(key);
        if (c06yp == null) {
            return;
        }
        ((ArrayList) this.v).clear();
        switch (C1668706Yo.LIZ[c06yp.LIZLLL.ordinal()]) {
            case 1:
                Bh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yp), true);
                break;
            case 2:
                wh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yp), true);
                break;
            case 3:
                zh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yp), true);
                break;
            case 4:
                Ah(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yp), true);
                break;
            case 5:
                xh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yp), true);
                break;
            case 6:
                vh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yp), true);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(this.v);
        animatorSet.start();
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start change Item:[");
        sb.append(key.getDescribe());
        sb.append("] Visibility to [");
        sb.append(z);
        sb.append(']');
        ALogger.d(str, StringBuilderCache.release(sb));
    }

    public final void Ah(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.j).isEmpty()) {
            return;
        }
        uh(list, new LiveVisibilityControlWidget$handleRightViews$1(z, j, this), z, z2);
    }

    public final void Bh(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.g).isEmpty()) {
            return;
        }
        uh(list, new LiveVisibilityControlWidget$handleTopViews$1(z, j, this), z, z2);
    }

    public final Animator Lg(View view, long j, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
        objectAnimatorOfFloat.setInterpolator(new C1576205zZ());
        objectAnimatorOfFloat.setDuration(j);
        return objectAnimatorOfFloat;
    }

    public final Animator th(View view, long j, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
        objectAnimatorOfFloat.setInterpolator(new C1576205zZ());
        objectAnimatorOfFloat.setDuration(j);
        return objectAnimatorOfFloat;
    }

    public final void vh(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.f).isEmpty()) {
            return;
        }
        uh(list, new LiveVisibilityControlWidget$handleAlphaViews$1(z, j, this), z, z2);
    }

    public final void wh(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.h).isEmpty()) {
            return;
        }
        uh(list, new LiveVisibilityControlWidget$handleBottomViews$1(z, this, j), z, z2);
    }

    public final void xh(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.e).isEmpty()) {
            return;
        }
        uh(list, new LiveVisibilityControlWidget$handleDirectHideViews$1(z, j, this), z, z2);
    }

    public final void zh(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.i).isEmpty()) {
            return;
        }
        uh(list, new LiveVisibilityControlWidget$handleLeftViews$1(z, j, this), z, z2);
    }

    public final void uh(List<C06YP> list, Function1<? super C06YP, Unit> function1, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        C06YA c06ya = this.p;
        Collection<C06YP> mutableList = arrayList;
        if (c06ya != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1 = c06ya.gl1();
            mutableList = arrayList;
            if (interfaceC1162204ZtGl1 != null) {
                mutableList = arrayList;
                mutableList = arrayList;
                if (interfaceC1162204ZtGl1.getValue().booleanValue() && z) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((C06YP) next).LJII) {
                            arrayList2.add(next);
                        }
                    }
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                }
            }
        }
        for (C06YP c06yp : mutableList) {
            if (!c06yp.LJI) {
                String str = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start do action [");
                sb.append(z);
                sb.append("] for ");
                sb.append(c06yp.LIZ.getDescribe());
                ALogger.i(str, StringBuilderCache.release(sb));
                function1.invoke(c06yp);
            } else if (z2) {
                function1.invoke(c06yp);
                String str2 = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("skip dynamic check for ");
                sb2.append(c06yp.LIZ.getDescribe());
                sb2.append(" when visible [");
                sb2.append(z);
                sb2.append(']');
                ALogger.w(str2, StringBuilderCache.release(sb2));
            } else {
                try {
                    C06YO c06yo = c06yp.LIZIZ;
                    if (c06yo != null) {
                        Intrinsics.checkNotNull(c06yo, "null cannot be cast to non-null type com.bytedance.android.live.room.api.visibilitycontrol.ILiveVisibilityControlFlag");
                        if (!c06yo.g4(c06yp.LIZ)) {
                            String str3 = this.a;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("dynamic check failed, skip action [");
                            sb3.append(z);
                            sb3.append("] for ");
                            sb3.append(c06yp.LIZ.getDescribe());
                            ALogger.i(str3, StringBuilderCache.release(sb3));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.liv674", "canhbann3", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e(this.a, "canHandleByAnnotation: " + e);
                }
                String str4 = this.a;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("dynamic check success, start do action [");
                sb4.append(z);
                sb4.append("] for ");
                sb4.append(c06yp.LIZ.getDescribe());
                ALogger.i(str4, StringBuilderCache.release(sb4));
                function1.invoke(c06yp);
            }
        }
    }

    public final Animator Jg(View view, float f, float f2, float f3, long j) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(f3, view, 3));
        valueAnimatorOfFloat.setInterpolator(new C1576205zZ());
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public final Animator Kg(View view, float f, float f2, float f3, long j) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(f3, view, 4));
        valueAnimatorOfFloat.setInterpolator(new C1576205zZ());
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
