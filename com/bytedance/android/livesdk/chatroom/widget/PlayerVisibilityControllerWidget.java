package com.bytedance.android.livesdk.chatroom.widget;

import X.AnonymousClass0701;
import X.C06XK;
import X.C06YB;
import X.C06YQ;
import X.C07F3;
import X.C07JV;
import X.C1576205zZ;
import X.C1637570sbg;
import X.C1664806Xb;
import X.C1668906Yq;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC1668106Yi;
import X.InterfaceC1716506h6;
import Y.AConsumerS91S0100000_3;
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
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PlayerVisibilityControllerWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public static final /* synthetic */ int A = 0;
    public final String a;
    public WidgetManager b;
    public boolean c;
    public boolean d;
    public final List<C06YQ> e;
    public final List<C06YQ> f;
    public final List<C06YQ> g;
    public final List<C06YQ> h;
    public final List<C06YQ> i;
    public final List<C06YQ> j;
    public final Map<PlayerViewControl.KEY, C06YQ> k;
    public Observable<Long> l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6411m;
    public IVSPlayerService n;
    public C06YB o;
    public CompositeDisposable p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f6412t;
    public final List<Animator> u;
    public boolean v;
    public int w;
    public long x;
    public long y;
    public final C1664806Xb z;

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
        this.v = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        Fh();
        C06YB c06yb = this.o;
        if (c06yb != null) {
            c06yb.dl1().setValue(Boolean.FALSE);
        }
        this.v = true;
    }

    public final void Dh() {
        WidgetInfo widgetInfo;
        Class<? extends Widget> widgetClass = AnonymousClass0701.LJJIII().getWidgetClass(102);
        if (widgetClass != null && (widgetInfo = getWidgetInfo(widgetClass)) != null) {
            int[] locationOnScreen = widgetInfo.getLocationOnScreen();
            int i = locationOnScreen[0];
            this.s = i;
            this.q = locationOnScreen[1];
            this.f6412t = i + widgetInfo.getContentViewWidth();
            this.r = this.q + widgetInfo.getContentViewHeight();
        }
    }

    public final void Fh() {
        ALogger.d(this.a, "--resetHideViewTask");
        Disposable disposableLJII = null;
        this.l = null;
        Observable<Long> observableTimer = Observable.timer(5000L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.l = observableTimer.compose(new C945080aal());
        Disposable disposable = this.f6411m;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<Long> observable = this.l;
        if (observable != null) {
            disposableLJII = RxUtilKt.LJII(observable, new ALambdaS887S0100000_3(this, 706));
        }
        this.f6411m = disposableLJII;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.06Xb] */
    public PlayerVisibilityControllerWidget() {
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
        this.p = new CompositeDisposable();
        this.u = new ArrayList();
        this.z = new InterfaceC1716506h6() { // from class: X.06Xb
            @Override // X.InterfaceC1716506h6
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1716506h6
            public final void LJJIJL() {
            }

            @Override // X.InterfaceC1716506h6
            public final void LLIILZL() {
            }

            @Override // X.InterfaceC1716506h6
            public final void S() {
            }

            @Override // X.InterfaceC1716506h6
            public final void U() {
            }

            @Override // X.InterfaceC1716506h6
            public final void W() {
            }

            @Override // X.InterfaceC1716506h6
            public final void onPlayPause() {
            }

            @Override // X.InterfaceC1716506h6
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC1716506h6
            public final void onSeekStart() {
            }

            @Override // X.InterfaceC1716506h6
            public final void X() {
                this.LIZ.Fh();
            }

            @Override // X.InterfaceC1716506h6
            public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
                Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
            }

            @Override // X.InterfaceC1716506h6
            public final void Y(boolean z) {
                if (z) {
                    this.LIZ.Fh();
                }
            }

            @Override // X.InterfaceC1716506h6
            public final void T(EpisodeHighLight episodeHighLight, Pair<Integer, Boolean> pair) {
                C1664706Xa.LIZ(episodeHighLight, pair);
            }

            @Override // X.InterfaceC1716506h6
            public final void V(EpisodeHighLight episodeHighLight, Pair<Integer, Boolean> pair) {
                C1664706Xa.LIZIZ(episodeHighLight, pair);
            }
        };
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C06XK c06xkProvideVSPlayerViewControlService;
        int iHashCode;
        C06XK c06xkProvideVSPlayerViewControlService2;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        boolean z;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start onUnload: dataCenter:");
        sb.append(this.dataCenter.hashCode());
        sb.append(", viewControlService:");
        IVSPlayerService iVSPlayerService = this.n;
        if (iVSPlayerService != null) {
            c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter);
        } else {
            c06xkProvideVSPlayerViewControlService = null;
        }
        if (c06xkProvideVSPlayerViewControlService != null) {
            iHashCode = c06xkProvideVSPlayerViewControlService.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.d(str, StringBuilderCache.release(sb));
        C06YB c06yb = this.o;
        if (c06yb != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1 = c06yb.cl1();
            if (interfaceC1162204ZtCl1 != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            c06yb.b = z;
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (!DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            if (this.x != 0) {
                this.y += System.currentTimeMillis() - this.x;
                this.x = 0L;
            }
            AnonymousClass0701.LJIIJJI().LJFF(this.w, this.y, this.dataCenter);
            this.y = 0L;
        }
        this.dataCenter.removeObserver(this);
        this.v = false;
        this.b = null;
        ((LinkedHashMap) this.k).clear();
        ((ArrayList) this.e).clear();
        ((ArrayList) this.f).clear();
        ((ArrayList) this.g).clear();
        ((ArrayList) this.h).clear();
        ((ArrayList) this.i).clear();
        ((ArrayList) this.j).clear();
        this.o = null;
        IVSPlayerService iVSPlayerService2 = this.n;
        if (iVSPlayerService2 != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService2.provideVSProgressService(this.dataCenter)) != null) {
            iPlayerProgressServiceProvideVSProgressService.removeProgressChangeListener(this.z);
        }
        IVSPlayerService iVSPlayerService3 = this.n;
        if (iVSPlayerService3 != null && (c06xkProvideVSPlayerViewControlService2 = iVSPlayerService3.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06xkProvideVSPlayerViewControlService2.clearControlWidget();
        }
        this.n = null;
        ((ArrayList) this.u).clear();
        Disposable disposable = this.f6411m;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.f6411m = null;
        this.p.dispose();
    }

    public final void Eh(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C06YQ c06yq = (C06YQ) ((LinkedHashMap) this.k).get(key);
        if (c06yq != null) {
            switch (C1668906Yq.LIZ[c06yq.LIZLLL.ordinal()]) {
                case 1:
                    ((ArrayList) this.g).remove(c06yq);
                    return;
                case 2:
                    ((ArrayList) this.h).remove(c06yq);
                    return;
                case 3:
                    ((ArrayList) this.i).remove(c06yq);
                    return;
                case 4:
                    ((ArrayList) this.j).remove(c06yq);
                    return;
                case 5:
                    ((ArrayList) this.e).remove(c06yq);
                    return;
                case 6:
                    ((ArrayList) this.f).remove(c06yq);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void Ig(C06YQ item) {
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Intrinsics.checkNotNullParameter(item, "item");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start addControl Item for ");
        sb.append(item.LIZ.getDescribe());
        ALogger.d(str, StringBuilderCache.release(sb));
        Eh(item.LIZ);
        PlayerViewControl.Type type = item.LIZLLL;
        int[] iArr = C1668906Yq.LIZ;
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
        view.setTag(item.LIZ.getDescribe());
        view.setAlpha(1.0f);
        view.setTranslationY(0.0f);
        view.setTranslationX(0.0f);
        this.k.put(item.LIZ, item);
        C06YB c06yb = this.o;
        int i = 0;
        if (c06yb != null && (interfaceC1162204ZtCl1 = c06yb.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
            z = true;
            if (!item.LJIIIIZZ) {
                i = 1;
            }
        } else {
            z = false;
        }
        int i2 = i ^ 1;
        Integer value = item.LJIILJJIL.getValue();
        if (value != null && value.intValue() == i2) {
            return;
        }
        ((ArrayList) this.u).clear();
        switch (iArr[item.LIZLLL.ordinal()]) {
            case 1:
                Ch(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 2:
                xh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 3:
                Ah(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 4:
                Bh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 5:
                zh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 6:
                wh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(this.u);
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
        IRoom iRoomLJ;
        C07JV c07jvLJIJI;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4ALJJJJZ;
        ViewGroup value;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            switch (key.hashCode()) {
                case -1836833765:
                    if (!key.equals("cmd_widget_loaded")) {
                        return;
                    }
                    break;
                case -1575056762:
                    if (!key.equals("cmd_p0_widget_loaded")) {
                        return;
                    }
                    break;
                case -67504953:
                    if (!key.equals("cmd_p1_widget_loaded")) {
                        return;
                    }
                    break;
                case 1440046856:
                    if (!key.equals("cmd_p2_widget_loaded")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            Dh();
            WidgetManager widgetManager = this.b;
            if (widgetManager == null) {
                return;
            }
            Map<Widget, ViewGroup> widgetViewGroupHashMap = widgetManager.widgetViewGroupHashMap;
            Intrinsics.checkNotNullExpressionValue(widgetViewGroupHashMap, "widgetViewGroupHashMap");
            Iterator<Map.Entry<Widget, ViewGroup>> it = widgetViewGroupHashMap.entrySet().iterator();
            while (true) {
                InterfaceC1668106Yi interfaceC1668106Yi = null;
                if (it.hasNext()) {
                    Map.Entry<Widget, ViewGroup> next = it.next();
                    LifecycleOwner lifecycleOwner = (Widget) next.getKey();
                    PlayerViewControl playerViewControl = (PlayerViewControl) lifecycleOwner.getClass().getAnnotation(PlayerViewControl.class);
                    if (playerViewControl != null && (true ^ this.k.containsKey(playerViewControl.key())) && (value = next.getValue()) != null) {
                        PlayerViewControl.KEY key2 = playerViewControl.key();
                        if (lifecycleOwner instanceof InterfaceC1668106Yi) {
                            interfaceC1668106Yi = (InterfaceC1668106Yi) lifecycleOwner;
                        }
                        Ig(new C06YQ(playerViewControl.attachMarginDp(), value, interfaceC1668106Yi, key2, playerViewControl.style(), playerViewControl.type(), playerViewControl.needDynamicControl(), playerViewControl.ignoreLock(), playerViewControl.reverse()));
                    }
                } else {
                    C06YB c06yb = this.o;
                    if (c06yb != null) {
                        String str = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initViewList: tmp list size:");
                        sb.append(((ArrayList) c06yb.f).size());
                        ALogger.d(str, StringBuilderCache.release(sb));
                        Iterator it2 = ((ArrayList) c06yb.f).iterator();
                        while (it2.hasNext()) {
                            Ig((C06YQ) it2.next());
                        }
                        ((ArrayList) c06yb.f).clear();
                    }
                    this.c = true;
                    DataCenter dataCenter = this.dataCenter;
                    if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && iRoomLJ.isMergeVSRoom() && (c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null)) != null && (interfaceC1616790s4ALJJJJZ = c07jvLJIJI.LJJJJZ()) != null) {
                        interfaceC1616790s4ALJJJJZ.LIZ(Boolean.TRUE);
                    }
                    ALogger.d(this.a, "init complete. size: \ndirect[" + ((ArrayList) this.e).size() + "]\nalpha[" + ((ArrayList) this.f).size() + "]\ntop[" + ((ArrayList) this.g).size() + "]\nbottom[" + ((ArrayList) this.h).size() + "]\nleft[" + ((ArrayList) this.i).size() + "]\nright[" + ((ArrayList) this.j).size() + "]\n");
                    if (!this.d) {
                        return;
                    }
                    C06YB c06yb2 = this.o;
                    if (c06yb2 != null) {
                        c06yb2.cl1().setValue(c06yb2.cl1().getValue());
                        ALogger.w(this.a, "beforeInitStatusChangeFlag == true, refresh status");
                    }
                    this.d = false;
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C06XK c06xkProvideVSPlayerViewControlService;
        int iHashCode;
        WidgetManager widgetManager;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C06XK c06xkProvideVSPlayerViewControlService2;
        C06XK c06xkProvideVSPlayerViewControlService3;
        C06XK c06xkProvideVSPlayerViewControlService4;
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        this.n = iVSPlayerService;
        if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService4 = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06xkProvideVSPlayerViewControlService4.LJFF(this);
        }
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start onLoad: dataCenter:");
        sb.append(this.dataCenter.hashCode());
        sb.append(", viewControlService:");
        IVSPlayerService iVSPlayerService2 = this.n;
        C06YB c06ybProvideContext = null;
        if (iVSPlayerService2 != null) {
            c06xkProvideVSPlayerViewControlService = iVSPlayerService2.provideVSPlayerViewControlService(this.dataCenter);
        } else {
            c06xkProvideVSPlayerViewControlService = null;
        }
        if (c06xkProvideVSPlayerViewControlService != null) {
            iHashCode = c06xkProvideVSPlayerViewControlService.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.d(str, StringBuilderCache.release(sb));
        this.c = false;
        this.d = false;
        IVSPlayerService iVSPlayerService3 = this.n;
        if (iVSPlayerService3 != null && (c06xkProvideVSPlayerViewControlService3 = iVSPlayerService3.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            widgetManager = c06xkProvideVSPlayerViewControlService3.getWidgetManager();
        } else {
            widgetManager = null;
        }
        this.b = widgetManager;
        this.v = false;
        this.p = new CompositeDisposable();
        ((ArrayList) this.u).clear();
        IVSPlayerService iVSPlayerService4 = this.n;
        if (iVSPlayerService4 != null && (c06xkProvideVSPlayerViewControlService2 = iVSPlayerService4.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06ybProvideContext = c06xkProvideVSPlayerViewControlService2.provideContext();
        }
        this.o = c06ybProvideContext;
        this.x = System.currentTimeMillis();
        this.w++;
        C06YB c06yb = this.o;
        if (c06yb != null) {
            c06yb.fl1().setValue(Boolean.FALSE);
            c06yb.cl1().setValue(Boolean.valueOf(c06yb.b));
            Disposable disposableSubscribe = c06yb.cl1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c06yb, 95), 460));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.p);
            }
            Disposable disposableSubscribe2 = c06yb.el1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 705), 460));
            if (disposableSubscribe2 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.p);
            }
        }
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("cmd_widget_loaded", this);
        dataCenter.observe("cmd_p0_widget_loaded", this);
        dataCenter.observe("cmd_p1_widget_loaded", this);
        dataCenter.observe("cmd_p2_widget_loaded", this);
        IVSPlayerService iVSPlayerService5 = this.n;
        if (iVSPlayerService5 != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService5.provideVSProgressService(this.dataCenter)) != null) {
            iPlayerProgressServiceProvideVSProgressService.addProgressChangeListener(this.z);
        }
        C07F3.LIZLLL().LIZ.observe(this, new AObjectS143S0100000_3(this, 103));
    }

    public final Animator Jg(View view, float f, long j) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), f);
        objectAnimatorOfFloat.setInterpolator(new C1576205zZ());
        objectAnimatorOfFloat.setDuration(j);
        return objectAnimatorOfFloat;
    }

    public final void Ah(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.i).isEmpty()) {
            return;
        }
        vh(list, new PlayerVisibilityControllerWidget$handleLeftViews$1(z, j, this), z, z2);
    }

    public final void Bh(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.j).isEmpty()) {
            return;
        }
        vh(list, new PlayerVisibilityControllerWidget$handleRightViews$1(z, j, this), z, z2);
    }

    public final void Ch(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.g).isEmpty()) {
            return;
        }
        vh(list, new PlayerVisibilityControllerWidget$handleTopViews$1(z, j, this), z, z2);
    }

    public final Animator th(View view, long j, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
        objectAnimatorOfFloat.setInterpolator(new C1576205zZ());
        objectAnimatorOfFloat.setDuration(j);
        return objectAnimatorOfFloat;
    }

    public final Animator uh(View view, long j, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
        objectAnimatorOfFloat.setInterpolator(new C1576205zZ());
        objectAnimatorOfFloat.setDuration(j);
        return objectAnimatorOfFloat;
    }

    public final void wh(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.f).isEmpty()) {
            return;
        }
        vh(list, new PlayerVisibilityControllerWidget$handleAlphaViews$1(z, j, this), z, z2);
    }

    public final void xh(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.h).isEmpty()) {
            return;
        }
        vh(list, new PlayerVisibilityControllerWidget$handleBottomViews$1(z, this, j), z, z2);
    }

    public final void zh(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.e).isEmpty()) {
            return;
        }
        vh(list, new PlayerVisibilityControllerWidget$handleDirectHideViews$1(z, j, this), z, z2);
    }

    public final void Hh(PlayerViewControl.KEY key, boolean z, long j, boolean z2) {
        int i;
        Object target;
        Object tag;
        Object target2;
        View view;
        ObjectAnimator objectAnimator;
        View view2;
        ObjectAnimator objectAnimator2;
        Intrinsics.checkNotNullParameter(key, "key");
        C06YQ c06yq = (C06YQ) ((LinkedHashMap) this.k).get(key);
        if (c06yq == null) {
            return;
        }
        if (z2) {
            Iterator it = ((ArrayList) this.u).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Animator animator = (Animator) it.next();
                String str = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cancelObjectAnimator item[");
                sb.append(c06yq.LIZ.getDescribe());
                sb.append("] view tag[");
                boolean z3 = animator instanceof ObjectAnimator;
                Object tag2 = null;
                if (z3 && (objectAnimator2 = (ObjectAnimator) animator) != null) {
                    target = objectAnimator2.getTarget();
                } else {
                    target = null;
                }
                if ((target instanceof View) && (view2 = (View) target) != null) {
                    tag = view2.getTag();
                } else {
                    tag = null;
                }
                sb.append(tag);
                sb.append(']');
                ALogger.w(str, StringBuilderCache.release(sb));
                if (z3 && (objectAnimator = (ObjectAnimator) animator) != null) {
                    target2 = objectAnimator.getTarget();
                } else {
                    target2 = null;
                }
                if ((target2 instanceof View) && (view = (View) target2) != null) {
                    tag2 = view.getTag();
                }
                if (Intrinsics.areEqual(tag2, c06yq.LIZ.getDescribe())) {
                    ((ValueAnimator) animator).cancel();
                    ((ArrayList) this.u).remove(animator);
                    break;
                }
            }
            NextLiveData<Integer> nextLiveData = c06yq.LJIILJJIL;
            if (!c06yq.LJIIIIZZ ? z : !z) {
                i = 1;
            } else {
                i = 0;
            }
            nextLiveData.setValue(i);
        }
        ((ArrayList) this.u).clear();
        switch (C1668906Yq.LIZ[c06yq.LIZLLL.ordinal()]) {
            case 1:
                Ch(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yq), true);
                break;
            case 2:
                xh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yq), true);
                break;
            case 3:
                Ah(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yq), true);
                break;
            case 4:
                Bh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yq), true);
                break;
            case 5:
                zh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yq), true);
                break;
            case 6:
                wh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yq), true);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(this.u);
        animatorSet.start();
        String str2 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start change Item:[");
        sb2.append(key.getDescribe());
        sb2.append("] Visibility to [");
        sb2.append(z);
        sb2.append(']');
        ALogger.d(str2, StringBuilderCache.release(sb2));
    }

    public final void vh(List<C06YQ> list, Function1<? super C06YQ, Unit> function1, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        C06YB c06yb = this.o;
        Collection<C06YQ> mutableList = arrayList;
        if (c06yb != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1 = c06yb.fl1();
            mutableList = arrayList;
            if (interfaceC1162204ZtFl1 != null) {
                mutableList = arrayList;
                mutableList = arrayList;
                if (interfaceC1162204ZtFl1.getValue().booleanValue() && z) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((C06YQ) next).LJII) {
                            arrayList2.add(next);
                        }
                    }
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                }
            }
        }
        for (C06YQ c06yq : mutableList) {
            if (!c06yq.LJI) {
                String str = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start do action [");
                sb.append(z);
                sb.append("] for ");
                sb.append(c06yq.LIZ.getDescribe());
                ALogger.i(str, StringBuilderCache.release(sb));
                function1.invoke(c06yq);
            } else if (z2) {
                function1.invoke(c06yq);
                String str2 = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("skip dynamic check for ");
                sb2.append(c06yq.LIZ.getDescribe());
                sb2.append(" when visible [");
                sb2.append(z);
                sb2.append(']');
                ALogger.w(str2, StringBuilderCache.release(sb2));
            } else {
                try {
                    InterfaceC1668106Yi interfaceC1668106Yi = c06yq.LIZIZ;
                    if (interfaceC1668106Yi != null) {
                        Intrinsics.checkNotNull(interfaceC1668106Yi, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.vsplayer.model.IPlayerViewControlFlag");
                        if (!interfaceC1668106Yi.canControlByPlayer(c06yq.LIZ)) {
                            String str3 = this.a;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("dynamic check failed, skip action [");
                            sb3.append(z);
                            sb3.append("] for ");
                            sb3.append(c06yq.LIZ.getDescribe());
                            ALogger.i(str3, StringBuilderCache.release(sb3));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.pla73", "canhbann3", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e(this.a, "canHandleByAnnotation: " + e);
                }
                String str4 = this.a;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("dynamic check success, start do action [");
                sb4.append(z);
                sb4.append("] for ");
                sb4.append(c06yq.LIZ.getDescribe());
                ALogger.i(str4, StringBuilderCache.release(sb4));
                function1.invoke(c06yq);
            }
        }
    }

    public final Animator Kg(View view, float f, float f2, float f3, long j) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(f3, view, 5));
        valueAnimatorOfFloat.setInterpolator(new C1576205zZ());
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public final Animator Lg(View view, float f, float f2, float f3, long j) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(f3, view, 6));
        valueAnimatorOfFloat.setInterpolator(new C1576205zZ());
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
