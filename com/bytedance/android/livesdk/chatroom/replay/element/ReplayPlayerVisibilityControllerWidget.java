package com.bytedance.android.livesdk.chatroom.replay.element;

import X.C06JW;
import X.C06YB;
import X.C06YM;
import X.C06YQ;
import X.C07F3;
import X.C1576205zZ;
import X.C1637570sbg;
import X.C1667906Yg;
import X.C1668006Yh;
import X.C1668806Yp;
import X.C1704406f9;
import X.C1704906fE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1668106Yi;
import X.InterfaceC1669606Yx;
import X.InterfaceC1716706h8;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import Y.AUListenerS0S0100001_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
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
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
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
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayPlayerVisibilityControllerWidget extends LiveRecyclableWidget implements Observer<KVData> {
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
    public Disposable f6293m;
    public InterfaceC1669606Yx n;
    public C06YB o;
    public CompositeDisposable p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f6294t;
    public final List<C1668006Yh> u;
    public final Map<String, List<Animator>> v;
    public boolean w;
    public boolean x;
    public int y;
    public final C1667906Yg z;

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
        Jh();
        C06YB c06yb = this.o;
        if (c06yb != null) {
            c06yb.dl1().setValue(Boolean.FALSE);
        }
        this.w = true;
    }

    public final void Jh() {
        ALogger.d(this.a, "--resetHideViewTask");
        Disposable disposableLJII = null;
        this.l = null;
        Observable<Long> observableTimer = Observable.timer(5000L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.l = observableTimer.compose(new C945080aal());
        Disposable disposable = this.f6293m;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<Long> observable = this.l;
        if (observable != null) {
            disposableLJII = RxUtilKt.LJII(observable, new ALambdaS887S0100000_3(this, 284));
        }
        this.f6293m = disposableLJII;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.06Yg] */
    public ReplayPlayerVisibilityControllerWidget() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayPlayerVisibilityControllerWidget[");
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
        this.v = new LinkedHashMap();
        this.y = 1;
        this.z = new InterfaceC1716706h8() { // from class: X.06Yg
            @Override // X.InterfaceC1716706h8
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1716706h8
            public final void LJJIJL() {
            }

            @Override // X.InterfaceC1716706h8
            public final void LLIILZL() {
            }

            @Override // X.InterfaceC1716706h8
            public final void S() {
            }

            @Override // X.InterfaceC1716706h8
            public final void onPlayPause() {
            }

            @Override // X.InterfaceC1716706h8
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC1716706h8
            public final void onSeekStart() {
            }

            @Override // X.InterfaceC1716706h8
            public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
                Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
            }

            @Override // X.InterfaceC1716706h8
            public final void N9(boolean z) {
                this.a.Jh();
            }

            @Override // X.InterfaceC1716706h8
            public final void ye(float f, long j, boolean z) {
                if (z) {
                    this.a.Jh();
                }
            }
        };
    }

    public final void Fh() {
        int i;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        WidgetInfo widgetInfo = getWidgetInfo(C06JW.class);
        int i2 = this.r;
        int i3 = this.f6294t;
        boolean zBooleanValue = true;
        if (widgetInfo != null) {
            int[] locationOnScreen = widgetInfo.getLocationOnScreen();
            int i4 = locationOnScreen[0];
            this.s = i4;
            this.q = locationOnScreen[1];
            this.f6294t = i4 + widgetInfo.getContentViewWidth();
            this.r = this.q + widgetInfo.getContentViewHeight();
        }
        int i5 = this.r;
        if (i5 > 0 && (i = this.f6294t) > 0) {
            if (i2 != i5 || i3 != i) {
                C06YB c06yb = this.o;
                if (c06yb != null && (interfaceC1162204ZtCl1 = c06yb.cl1()) != null) {
                    zBooleanValue = interfaceC1162204ZtCl1.getValue().booleanValue();
                }
                Kg(0L, zBooleanValue);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C06YM c06ymProvideVSPlayerViewControlService;
        int iHashCode;
        C06YM c06ymProvideVSPlayerViewControlService2;
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start onUnload: dataCenter:");
        sb.append(this.dataCenter.hashCode());
        sb.append(", viewControlService:");
        InterfaceC1669606Yx interfaceC1669606Yx = this.n;
        if (interfaceC1669606Yx != null) {
            c06ymProvideVSPlayerViewControlService = interfaceC1669606Yx.provideVSPlayerViewControlService(this.dataCenter);
        } else {
            c06ymProvideVSPlayerViewControlService = null;
        }
        if (c06ymProvideVSPlayerViewControlService != null) {
            iHashCode = c06ymProvideVSPlayerViewControlService.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.d(str, StringBuilderCache.release(sb));
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        boolean z = true;
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtDl1 = replayDataContextLIZIZ.dl1()) != null && this.y == interfaceC1162204ZtDl1.getValue().intValue()) {
            C06YB c06yb = this.o;
            if (c06yb != null) {
                c06yb.b = true;
            }
        } else {
            C06YB c06yb2 = this.o;
            if (c06yb2 != null) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1 = c06yb2.cl1();
                if (interfaceC1162204ZtCl1 == null || !interfaceC1162204ZtCl1.getValue().booleanValue()) {
                    z = false;
                }
                c06yb2.b = z;
            }
        }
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
        this.o = null;
        InterfaceC1669606Yx interfaceC1669606Yx2 = this.n;
        if (interfaceC1669606Yx2 != null && (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606Yx2.provideVSProgressService(this.dataCenter)) != null) {
            iReplayInnerProgressServiceProvideVSProgressService.removeProgressChangeListener(this.z);
        }
        InterfaceC1669606Yx interfaceC1669606Yx3 = this.n;
        if (interfaceC1669606Yx3 != null && (c06ymProvideVSPlayerViewControlService2 = interfaceC1669606Yx3.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06ymProvideVSPlayerViewControlService2.clearControlWidget();
        }
        this.n = null;
        ((ArrayList) this.u).clear();
        ((LinkedHashMap) this.v).clear();
        Disposable disposable = this.f6293m;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.f6293m = null;
        this.p.dispose();
    }

    public final void Hh() {
        C06YB c06yb;
        ViewGroup value;
        InterfaceC1668106Yi interfaceC1668106Yi;
        Fh();
        WidgetManager widgetManager = this.b;
        if (widgetManager != null) {
            Map<Widget, ViewGroup> widgetViewGroupHashMap = widgetManager.widgetViewGroupHashMap;
            Intrinsics.checkNotNullExpressionValue(widgetViewGroupHashMap, "widgetViewGroupHashMap");
            for (Map.Entry<Widget, ViewGroup> entry : widgetViewGroupHashMap.entrySet()) {
                LifecycleOwner lifecycleOwner = (Widget) entry.getKey();
                PlayerViewControl playerViewControl = (PlayerViewControl) lifecycleOwner.getClass().getAnnotation(PlayerViewControl.class);
                if (playerViewControl != null && (value = entry.getValue()) != null) {
                    PlayerViewControl.KEY key = playerViewControl.key();
                    if (lifecycleOwner instanceof InterfaceC1668106Yi) {
                        interfaceC1668106Yi = (InterfaceC1668106Yi) lifecycleOwner;
                    } else {
                        interfaceC1668106Yi = null;
                    }
                    Jg(new C06YQ(playerViewControl.attachMarginDp(), value, interfaceC1668106Yi, key, playerViewControl.style(), playerViewControl.type(), playerViewControl.needDynamicControl(), playerViewControl.ignoreLock(), playerViewControl.reverse()));
                }
            }
            C06YB c06yb2 = this.o;
            if (c06yb2 != null) {
                String str = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initViewList: tmp list size:");
                sb.append(((ArrayList) c06yb2.f).size());
                ALogger.d(str, StringBuilderCache.release(sb));
                Iterator it = ((ArrayList) c06yb2.f).iterator();
                while (it.hasNext()) {
                    Jg((C06YQ) it.next());
                }
                ((ArrayList) c06yb2.f).clear();
            }
            this.c = true;
            ALogger.d(this.a, "init complete. size: \ndirect[" + ((ArrayList) this.e).size() + "]\nalpha[" + ((ArrayList) this.f).size() + "]\ntop[" + ((ArrayList) this.g).size() + "]\nbottom[" + ((ArrayList) this.h).size() + "]\nleft[" + ((ArrayList) this.i).size() + "]\nright[" + ((ArrayList) this.j).size() + "]\n");
            if (this.d && (c06yb = this.o) != null) {
                c06yb.cl1().setValue(c06yb.cl1().getValue());
                ALogger.w(this.a, "beforeInitStatusChangeFlag == true, refresh status");
            }
        }
    }

    public final void Lh(AnimatorListenerAdapter animatorListenerAdapter) {
        ArrayList arrayList = new ArrayList();
        Iterator<C1668006Yh> it = this.u.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ);
        }
        final AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        if (animatorListenerAdapter != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListenerAdapter);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.06Yf
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    animatorSet.removeAllListeners();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    animatorSet.removeAllListeners();
                }
            });
        }
        animatorSet.start();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1836833765) {
                if (iHashCode == 644063698 && key.equals("cmd_replay_widget_refreshed") && Intrinsics.areEqual(kVData.getData(), Boolean.TRUE)) {
                    Hh();
                    return;
                }
                return;
            }
            if (!key.equals("cmd_widget_loaded")) {
                return;
            }
            Hh();
        }
    }

    public final void Ih(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C06YQ c06yq = (C06YQ) ((LinkedHashMap) this.k).get(key);
        if (c06yq != null) {
            switch (C1668806Yp.LIZ[c06yq.LIZLLL.ordinal()]) {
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

    public final void Jg(C06YQ item) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Intrinsics.checkNotNullParameter(item, "item");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start addControl Item for ");
        sb.append(item.LIZ.getDescribe());
        ALogger.d(str, StringBuilderCache.release(sb));
        Ih(item.LIZ);
        PlayerViewControl.Type type = item.LIZLLL;
        int[] iArr = C1668806Yp.LIZ;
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
        C06YB c06yb = this.o;
        boolean z = false;
        if (c06yb != null && (interfaceC1162204ZtCl1 = c06yb.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
            z = true;
        }
        boolean z2 = !z;
        Integer value = item.LJIILJJIL.getValue();
        if (value != null && value.intValue() == z2) {
            return;
        }
        ((ArrayList) this.u).clear();
        if (this.r <= 0 && this.f6294t <= 0) {
            Fh();
        }
        if (this.r <= 0 && this.f6294t <= 0) {
            return;
        }
        switch (iArr[item.LIZLLL.ordinal()]) {
            case 1:
                Eh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 2:
                Ah(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 3:
                Ch(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 4:
                Dh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 5:
                Bh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            case 6:
                zh(z, 0L, CollectionsKt__CollectionsJVMKt.listOf(item), false);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Lh(null);
        String str2 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("add control item and init it's status Item:[");
        sb2.append(item.LIZ.getDescribe());
        sb2.append("] Visibility to [");
        sb2.append(z);
        sb2.append(']');
        ALogger.d(str2, StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C06YM c06ymProvideVSPlayerViewControlService;
        int iHashCode;
        WidgetManager widgetManager;
        int iIntValue;
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        C06YM c06ymProvideVSPlayerViewControlService2;
        C06YM c06ymProvideVSPlayerViewControlService3;
        C06YM c06ymProvideVSPlayerViewControlService4;
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        this.n = interfaceC1669606YxLJ;
        if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService4 = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06ymProvideVSPlayerViewControlService4.LJFF(this);
        }
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start onLoad: dataCenter:");
        sb.append(this.dataCenter.hashCode());
        sb.append(", viewControlService:");
        InterfaceC1669606Yx interfaceC1669606Yx = this.n;
        C06YB c06ybProvideContext = null;
        if (interfaceC1669606Yx != null) {
            c06ymProvideVSPlayerViewControlService = interfaceC1669606Yx.provideVSPlayerViewControlService(this.dataCenter);
        } else {
            c06ymProvideVSPlayerViewControlService = null;
        }
        if (c06ymProvideVSPlayerViewControlService != null) {
            iHashCode = c06ymProvideVSPlayerViewControlService.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.d(str, StringBuilderCache.release(sb));
        this.c = false;
        this.d = false;
        InterfaceC1669606Yx interfaceC1669606Yx2 = this.n;
        if (interfaceC1669606Yx2 != null && (c06ymProvideVSPlayerViewControlService3 = interfaceC1669606Yx2.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            widgetManager = c06ymProvideVSPlayerViewControlService3.getWidgetManager();
        } else {
            widgetManager = null;
        }
        this.b = widgetManager;
        this.w = false;
        this.p = new CompositeDisposable();
        ((ArrayList) this.u).clear();
        ((LinkedHashMap) this.v).clear();
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        InterfaceC1669606Yx interfaceC1669606Yx3 = this.n;
        if (interfaceC1669606Yx3 != null && (c06ymProvideVSPlayerViewControlService2 = interfaceC1669606Yx3.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06ybProvideContext = c06ymProvideVSPlayerViewControlService2.provideContext();
        }
        this.o = c06ybProvideContext;
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtDl1 = replayDataContextLIZIZ.dl1()) != null) {
            iIntValue = interfaceC1162204ZtDl1.getValue().intValue();
        } else {
            iIntValue = 1;
        }
        this.y = iIntValue;
        if (replayDataContextLIZIZ != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) replayDataContextLIZIZ.N.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[42])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 282), 159))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.p);
        }
        C06YB c06yb = this.o;
        if (c06yb != null) {
            c06yb.fl1().setValue(Boolean.FALSE);
            c06yb.cl1().setValue(Boolean.valueOf(c06yb.b));
            this.x = c06yb.b;
            Disposable disposableSubscribe2 = c06yb.cl1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c06yb, 42), 159));
            if (disposableSubscribe2 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.p);
            }
            Disposable disposableSubscribe3 = c06yb.el1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 283), 159));
            if (disposableSubscribe3 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.p);
            }
        }
        this.dataCenter.observe("cmd_widget_loaded", this);
        this.dataCenter.observe("cmd_replay_widget_refreshed", this);
        InterfaceC1669606Yx interfaceC1669606Yx4 = this.n;
        if (interfaceC1669606Yx4 != null && (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606Yx4.provideVSProgressService(this.dataCenter)) != null) {
            iReplayInnerProgressServiceProvideVSProgressService.addProgressChangeListener(this.z);
        }
        C07F3.LIZLLL().LIZ.observe(this, new AObjectS143S0100000_3(this, 43));
    }

    public final void Ig(String str, Animator animator) {
        List<Animator> listRemove = this.v.remove(str);
        if (listRemove != null) {
            Iterator<T> it = listRemove.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).cancel();
            }
        }
        ((ArrayList) this.u).add(new C1668006Yh(str, animator));
        List list = (List) ((LinkedHashMap) this.v).get(str);
        if (list != null) {
            list.add(animator);
        } else {
            this.v.put(str, CollectionsKt__CollectionsKt.mutableListOf(animator));
        }
    }

    public final void Kg(long j, final boolean z) {
        Boolean value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        if (!isViewValid()) {
            return;
        }
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" start changeInteractionVisibility to ");
        sb.append(z);
        sb.append(",lock state=");
        C06YB c06yb = this.o;
        if (c06yb != null && (interfaceC1162204ZtFl1 = c06yb.fl1()) != null) {
            value = interfaceC1162204ZtFl1.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        ALogger.d(str, StringBuilderCache.release(sb));
        ((ArrayList) this.u).clear();
        Bh(z, j, this.e, false);
        zh(z, j, this.f, false);
        Eh(z, j, this.g, false);
        Ah(z, j, this.h, false);
        Ch(z, j, this.i, false);
        Dh(z, j, this.j, false);
        Lh(new AnimatorListenerAdapter() { // from class: X.06YK
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                InterfaceC1616790s4A<Boolean> interfaceC1616790s4AZk1;
                Intrinsics.checkNotNullParameter(animation, "animation");
                C06YB c06yb2 = this.a.o;
                if (c06yb2 != null && (interfaceC1616790s4AZk1 = c06yb2.Zk1()) != null) {
                    interfaceC1616790s4AZk1.LIZ(Boolean.valueOf(z));
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                InterfaceC1616790s4A<Boolean> interfaceC1616790s4AZk1;
                Intrinsics.checkNotNullParameter(animation, "animation");
                C06YB c06yb2 = this.a.o;
                if (c06yb2 != null && (interfaceC1616790s4AZk1 = c06yb2.Zk1()) != null) {
                    interfaceC1616790s4AZk1.LIZ(Boolean.valueOf(z));
                }
            }
        });
    }

    public final Animator Lg(View view, float f, long j) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), f);
        objectAnimatorOfFloat.setInterpolator(new C1576205zZ());
        objectAnimatorOfFloat.setDuration(j);
        return objectAnimatorOfFloat;
    }

    public final void Kh(PlayerViewControl.KEY key, boolean z, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        C06YQ c06yq = (C06YQ) ((LinkedHashMap) this.k).get(key);
        if (c06yq == null) {
            return;
        }
        ((ArrayList) this.u).clear();
        switch (C1668806Yp.LIZ[c06yq.LIZLLL.ordinal()]) {
            case 1:
                Eh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yq), true);
                break;
            case 2:
                Ah(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yq), true);
                break;
            case 3:
                Ch(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yq), true);
                break;
            case 4:
                Dh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yq), true);
                break;
            case 5:
                Bh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yq), true);
                break;
            case 6:
                zh(z, j, CollectionsKt__CollectionsJVMKt.listOf(c06yq), true);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Lh(null);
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
        if (((ArrayList) this.h).isEmpty()) {
            return;
        }
        xh(list, new ReplayPlayerVisibilityControllerWidget$handleBottomViews$1(z, this, j), z, z2);
    }

    public final void Bh(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.e).isEmpty()) {
            return;
        }
        xh(list, new ReplayPlayerVisibilityControllerWidget$handleDirectHideViews$1(z, this, j), z, z2);
    }

    public final void Ch(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.i).isEmpty()) {
            return;
        }
        xh(list, new ReplayPlayerVisibilityControllerWidget$handleLeftViews$1(z, this, j), z, z2);
    }

    public final void Dh(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.j).isEmpty()) {
            return;
        }
        xh(list, new ReplayPlayerVisibilityControllerWidget$handleRightViews$1(z, this, j), z, z2);
    }

    public final void Eh(boolean z, long j, List list, boolean z2) {
        if (((ArrayList) this.g).isEmpty()) {
            return;
        }
        xh(list, new ReplayPlayerVisibilityControllerWidget$handleTopViews$1(z, this, j), z, z2);
    }

    public final Animator vh(View view, long j, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
        objectAnimatorOfFloat.setInterpolator(new C1576205zZ());
        objectAnimatorOfFloat.setDuration(j);
        return objectAnimatorOfFloat;
    }

    public final Animator wh(View view, long j, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
        objectAnimatorOfFloat.setInterpolator(new C1576205zZ());
        objectAnimatorOfFloat.setDuration(j);
        return objectAnimatorOfFloat;
    }

    public final void zh(boolean z, long j, List list, boolean z2) {
        float f;
        if (((ArrayList) this.f).isEmpty()) {
            return;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        xh(list, new ReplayPlayerVisibilityControllerWidget$handleAlphaViews$1(z, this, f, j), z, z2);
    }

    public final void xh(List<C06YQ> list, Function1<? super C06YQ, Unit> function1, boolean z, boolean z2) {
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
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.el.rep61", "canhbann3", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("canHandleByAnnotation:", e);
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

    public final Animator th(View view, float f, float f2, float f3, long j) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(f3, view, 1));
        valueAnimatorOfFloat.setInterpolator(new C1576205zZ());
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public final Animator uh(View view, float f, float f2, float f3, long j) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(f3, view, 2));
        valueAnimatorOfFloat.setInterpolator(new C1576205zZ());
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
