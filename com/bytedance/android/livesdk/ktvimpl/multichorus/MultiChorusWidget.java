package com.bytedance.android.livesdk.ktvimpl.multichorus;

import X.C04YE;
import X.C0A68;
import X.C0C62;
import X.C0C7H;
import X.C0CCE;
import X.C0PR2;
import X.C0PVZ;
import X.C0PWP;
import X.C12M5;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C268680AYd;
import X.C269570Aae;
import X.C269580Aaf;
import X.C269660Aan;
import X.C269730Aau;
import X.C269790Ab0;
import X.C270070AbS;
import X.C270100AbV;
import X.C270760AcZ;
import X.C271160AdD;
import X.C298690BgW;
import X.C307640Bux;
import X.C309360Bxj;
import X.C648360POl;
import X.C649690PTo;
import X.C650330PWa;
import X.C654710PfO;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1698806eF;
import X.InterfaceC1702406ep;
import X.InterfaceC270590AcI;
import X.InterfaceC270600AcJ;
import X.InterfaceC270610AcK;
import X.InterfaceC271150AdC;
import X.InterfaceC649050PRc;
import X.InterfaceC649360PSh;
import Y.AConsumerS93S0100000_5;
import Y.AObjectS145S0100000_5;
import Y.AObserverS235S0100000_1;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusWidget;
import com.bytedance.android.livesdk.ktvimpl.multichorus.api.JoinMultiChorusResponse;
import com.bytedance.android.livesdk.ktvimpl.multichorus.api.MultiChorusApi;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS836S0100000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KClass;

/* loaded from: classes51.dex */
public final class MultiChorusWidget extends C0PR2 implements InterfaceC271150AdC {
    public int g;
    public MultiChorusViewModel h;
    public boolean k;
    public boolean l;
    public MusicPanel n;
    public long o;
    public long p;
    public boolean q;
    public String d = "0";
    public String e = "0";
    public final List<String> f = new ArrayList();
    public final CompositeDisposable i = new CompositeDisposable();
    public final HashMap<LifecycleOwner, Observer<Integer>> j = new HashMap<>();

    /* renamed from: m, reason: collision with root package name */
    public String f6775m = "0";
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS836S0100000_5(this, 14));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS836S0100000_5(this, 13));

    @Override // X.C0PR2, X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC271150AdC
    public final int LJJJJI() {
        MultiChorusViewModel multiChorusViewModel = this.h;
        if (multiChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel = null;
        }
        return multiChorusViewModel.al1();
    }

    @Override // X.InterfaceC271150AdC
    public final C269660Aan Fd() {
        MultiChorusViewModel multiChorusViewModel = this.h;
        if (multiChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel = null;
        }
        return multiChorusViewModel.u.getValue();
    }

    public final InterfaceC649050PRc Jg() {
        KtvContext.L1.getClass();
        return C0PWP.LJI().tl1().getValue();
    }

    public final Client LJLLLLLL() {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getRtcClient(Boolean.valueOf(C270760AcZ.LJIIIIZZ()));
    }

    @Override // X.InterfaceC271150AdC
    public final C269580Aaf qb() {
        MultiChorusViewModel multiChorusViewModel = this.h;
        if (multiChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel = null;
        }
        return multiChorusViewModel.s.getValue();
    }

    @Override // X.InterfaceC271150AdC
    public final List<C269570Aae> rb() {
        MultiChorusViewModel multiChorusViewModel = this.h;
        if (multiChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel = null;
        }
        return multiChorusViewModel.r.getValue();
    }

    @Override // X.InterfaceC271150AdC
    public final void ub() {
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() == 0) {
            MultiChorusViewModel multiChorusViewModel = this.h;
            if (multiChorusViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                multiChorusViewModel = null;
            }
            if (multiChorusViewModel.v) {
                MultiChorusViewModel multiChorusViewModel2 = this.h;
                if (multiChorusViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    multiChorusViewModel2 = null;
                }
                multiChorusViewModel2.Zk1().LIZIZ(null);
            }
        }
    }

    @Override // X.C0PR3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C0C7H.LJIIJ().LJIIIZ((InterfaceC1698806eF) this.s.getValue());
        uh(this.n);
        KtvContext.L1.getClass();
        InterfaceC649360PSh value = C0PWP.LJI().ol1().getValue();
        if (value != null) {
            value.M61((C649690PTo) this.r.getValue());
        }
        this.i.dispose();
        this.j.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        Disposable disposableLl1;
        Long l;
        Long lValueOf;
        List listLJIIJJI;
        List listLJIIJJI2;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        super.onCreate();
        C654710PfO c654710PfO = C654710PfO.LIZ;
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory(context, dataCenter) { // from class: X.0BMD
            public final Context a;
            public final DataCenter b;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(MultiChorusViewModel.class)) {
                    return new MultiChorusViewModel(this.a, this.b);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown model ");
                sb.append(modelClass.getName());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.a = context;
                this.b = dataCenter;
            }
        };
        c654710PfO.getClass();
        MultiChorusViewModel multiChorusViewModel = (MultiChorusViewModel) C654710PfO.LIZ(this, factory).get(MultiChorusViewModel.class);
        this.h = multiChorusViewModel;
        if (multiChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel = null;
        }
        AObjectS145S0100000_5 aObjectS145S0100000_5 = new AObjectS145S0100000_5(this, 26);
        multiChorusViewModel.getClass();
        multiChorusViewModel.f6774t.observe(this, aObjectS145S0100000_5);
        MultiChorusViewModel multiChorusViewModel2 = this.h;
        if (multiChorusViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel2 = null;
        }
        AObjectS145S0100000_5 aObjectS145S0100000_52 = new AObjectS145S0100000_5(this, 27);
        multiChorusViewModel2.getClass();
        multiChorusViewModel2.q.observe(this, aObjectS145S0100000_52);
        Pair pairLIZ = C183P.LIZ(MultiChorusWidget$initDataContext$pair$1.INSTANCE);
        C298690BgW c298690BgW = (C298690BgW) pairLIZ.getFirst();
        c298690BgW.Zk1().LIZLLL(this);
        C183Q.LIZ(C298690BgW.class, c298690BgW);
        this.i.add((Disposable) pairLIZ.getSecond());
        Kg(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusWidget$setupChorusSwitchListeners$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C269730Aau) obj).LJ);
            }
        }, new ALambdaS889S0100000_5(this, 201));
        Kg(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusWidget$setupChorusSwitchListeners$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C269730Aau) obj).LIZIZ);
            }
        }, new ALambdaS889S0100000_5(this, 202));
        Kg(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusWidget$setupChorusSwitchListeners$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C269730Aau) obj).LIZ);
            }
        }, new ALambdaS889S0100000_5(this, 203));
        for (Map.Entry<LifecycleOwner, Observer<Integer>> entry : this.j.entrySet()) {
            MultiChorusViewModel multiChorusViewModel3 = this.h;
            if (multiChorusViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                multiChorusViewModel3 = null;
            }
            LifecycleOwner lifecycleOwner = entry.getKey();
            Observer<Integer> observer = entry.getValue();
            multiChorusViewModel3.getClass();
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(observer, "observer");
            multiChorusViewModel3.f6774t.observe(lifecycleOwner, observer);
        }
        this.j.clear();
        this.k = true;
        C271160AdD c271160AdD = C298690BgW.f;
        Observer observer2 = new Observer() { // from class: X.0Ad5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                int size;
                IMiddlewareUserCenter iMiddlewareUserCenterUser;
                String currentUserIdStr;
                IMiddlewareUserCenter iMiddlewareUserCenterUser2;
                String currentUserIdStr2;
                C298690BgW c298690BgWLIZ;
                List list = (List) obj;
                int i = 0;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (size <= 1) {
                    MultiChorusWidget multiChorusWidget = this.a;
                    multiChorusWidget.g = 0;
                    ((ArrayList) multiChorusWidget.f).clear();
                }
                C298690BgW.f.getClass();
                C298690BgW c298690BgWLIZ2 = C271160AdD.LIZ();
                if (c298690BgWLIZ2 != null) {
                    i = c298690BgWLIZ2.d;
                }
                if (size > i && (c298690BgWLIZ = C271160AdD.LIZ()) != null) {
                    c298690BgWLIZ.d = size;
                }
                MultiChorusWidget multiChorusWidget2 = this.a;
                int i2 = multiChorusWidget2.g;
                String str = null;
                if (i2 < size) {
                    multiChorusWidget2.g = size;
                    ArrayList arrayList = new ArrayList();
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            String str2 = ((C269570Aae) it.next()).LIZ;
                            if (str2 != null) {
                                arrayList.add(str2);
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(this.a.f);
                    arrayList.removeAll(arrayList2);
                    IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService.user()) != null && (currentUserIdStr2 = iMiddlewareUserCenterUser2.getCurrentUserIdStr()) != null) {
                        str = currentUserIdStr2;
                    }
                    if (CollectionsKt___CollectionsKt.contains(arrayList, str)) {
                        this.a.th(C0PSX.LJ(), true);
                    }
                } else if (i2 > size) {
                    multiChorusWidget2.g = size;
                    ArrayList arrayList3 = new ArrayList();
                    if (list != null) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            String str3 = ((C269570Aae) it2.next()).LIZ;
                            if (str3 != null) {
                                arrayList3.add(str3);
                            }
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.addAll(this.a.f);
                    arrayList4.removeAll(arrayList3);
                    IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser = iMiddlewareUserService2.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
                        str = currentUserIdStr;
                    }
                    if (CollectionsKt___CollectionsKt.contains(arrayList4, str)) {
                        MultiChorusWidget multiChorusWidget3 = this.a;
                        multiChorusWidget3.uh(multiChorusWidget3.n);
                    }
                }
                ((ArrayList) this.a.f).clear();
                if (list != null) {
                    MultiChorusWidget multiChorusWidget4 = this.a;
                    Iterator<T> it3 = list.iterator();
                    while (it3.hasNext()) {
                        String str4 = ((C269570Aae) it3.next()).LIZ;
                        if (str4 != null) {
                            ((ArrayList) multiChorusWidget4.f).add(str4);
                        }
                    }
                }
                MultiChorusWidget multiChorusWidget5 = this.a;
                if (multiChorusWidget5.g <= 1) {
                    multiChorusWidget5.uh(multiChorusWidget5.n);
                }
            }
        };
        c271160AdD.getClass();
        C271160AdD.LJIIIIZZ(this, observer2);
        C298690BgW c298690BgWLIZ = C271160AdD.LIZ();
        if (c298690BgWLIZ != null) {
            C269580Aaf c269580AafLJIIJ = C271160AdD.LJIIJ();
            if (c269580AafLJIIJ != null) {
                l = c269580AafLJIIJ.LIZJ;
            } else {
                l = null;
            }
            KtvContext.L1.getClass();
            InterfaceC649360PSh value2 = C0PWP.LJI().ol1().getValue();
            if (value2 != null && (curState = value2.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null && (music = musicPanelLIZIZ.getMusic()) != null) {
                lValueOf = Long.valueOf(music.LJIILIIL());
            } else {
                lValueOf = null;
            }
            int size = 0;
            if (Intrinsics.areEqual(l, lValueOf) && (listLJIIJJI = C271160AdD.LJIIJJI()) != null && listLJIIJJI.size() > 0 && (listLJIIJJI2 = C271160AdD.LJIIJJI()) != null) {
                size = listLJIIJJI2.size();
            }
            c298690BgWLIZ.d = size;
        }
        C0C7H.LJIIJ().LJI((InterfaceC1698806eF) this.s.getValue());
        Disposable disposableLJII = C271160AdD.LJII(new AConsumerS93S0100000_5(this, 45));
        if (disposableLJII != null) {
            RxUtilKt.LIZIZ(disposableLJII, this.i);
        }
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null && (disposableLl1 = c648360POlLIZ.ll1(null, false, new AConsumerS93S0100000_5(this, 46))) != null) {
            RxUtilKt.LIZIZ(disposableLl1, this.i);
        }
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1702406epLLIIZ = c0c62LJI.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, CameraPositionSearchWaitTime.DEFAULT), 48))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.i);
        }
        KtvContext.L1.getClass();
        Disposable disposableKl1 = C0PWP.LJI().Kl1(null, false, new AConsumerS93S0100000_5(this, 47));
        if (disposableKl1 != null) {
            RxUtilKt.LIZIZ(disposableKl1, this.i);
        }
    }

    @Override // X.InterfaceC271150AdC
    public final void pb(C04YE<Boolean> c04ye) {
        MultiChorusViewModel multiChorusViewModel = this.h;
        if (multiChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel = null;
        }
        multiChorusViewModel.Zk1().LIZIZ((C270100AbV) c04ye);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b5 A[PHI: r21
      0x01b5: PHI (r21v2 java.lang.String) = (r21v0 java.lang.String), (r21v3 java.lang.String) binds: [B:83:0x01b3, B:81:0x01af] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uh(com.bytedance.android.livesdk.message.model.MusicPanel r40) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusWidget.uh(com.bytedance.android.livesdk.message.model.MusicPanel):void");
    }

    public final void Kg(PropertyReference1Impl propertyReference1Impl, Function1 function1) {
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZ(mutableLiveDataLIZIZ, this, propertyReference1Impl, new AObserverS235S0100000_1(function1, 0));
        }
    }

    @Override // X.InterfaceC271150AdC
    public final void tb(LifecycleOwner lifecycleOwner, Observer<List<C269570Aae>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        MultiChorusViewModel multiChorusViewModel = this.h;
        if (multiChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel = null;
        }
        multiChorusViewModel.getClass();
        multiChorusViewModel.r.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC271150AdC
    public final void vb(LifecycleOwner lifecycleOwner, Observer<C269660Aan> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        MultiChorusViewModel multiChorusViewModel = this.h;
        if (multiChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel = null;
        }
        multiChorusViewModel.getClass();
        multiChorusViewModel.u.observe(lifecycleOwner, observer);
    }

    public final void Lg(LifecycleOwner lifecycleOwner, Observer<Integer> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.k) {
            MultiChorusViewModel multiChorusViewModel = this.h;
            if (multiChorusViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                multiChorusViewModel = null;
            }
            multiChorusViewModel.getClass();
            multiChorusViewModel.f6774t.observe(lifecycleOwner, observer);
            return;
        }
        this.j.put(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC271150AdC
    public final void sb(IBaseUser user, C04YE consumer) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        MultiChorusViewModel multiChorusViewModel = this.h;
        if (multiChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel = null;
        }
        multiChorusViewModel.getClass();
        multiChorusViewModel.Zk1().LIZ(user, (C270070AbS) consumer);
    }

    public final void vh(Client client, boolean z) {
        if (!z && this.q && client != null && !client.LJJZZI()) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).updateSelfSilenceStatus(true, null);
            this.q = false;
            C0A68.LIZ("MultiChorusWidget", "silenceUserSelfIfNeed ;; success");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void wh(Boolean bool, Boolean bool2) {
        C269730Aau c269730Aau;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean z;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null) {
            boolean z2 = c269730Aau.LJ;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = c269730Aau.LIZIZ;
            }
            if (bool2 != null) {
                zBooleanValue2 = bool2.booleanValue();
            } else {
                zBooleanValue2 = c269730Aau.LIZ;
            }
            if (!((Boolean) KtvSettingHelper.LJZI.getValue()).booleanValue() ? !(!zBooleanValue || !zBooleanValue2) : !(!zBooleanValue || !zBooleanValue2 || z2)) {
                z = true;
            } else {
                z = false;
            }
            C298690BgW.f.getClass();
            C298690BgW c298690BgWLIZ = C271160AdD.LIZ();
            if (c298690BgWLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c298690BgWLIZ.e.LIZ(c298690BgWLIZ, C298690BgW.g[1])) != null) {
                interfaceC1162304Zu.setValue(Boolean.valueOf(z));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x026f A[PHI: r16
      0x026f: PHI (r16v7 java.lang.String) = (r16v0 java.lang.String), (r16v8 java.lang.String) binds: [B:138:0x026d, B:136:0x0269] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x027f A[PHI: r16 r17
      0x027f: PHI (r16v5 java.lang.String) = (r16v1 java.lang.String), (r16v6 java.lang.String) binds: [B:207:0x035b, B:143:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x027f: PHI (r17v4 long) = (r17v0 long), (r17v5 long) binds: [B:207:0x035b, B:143:0x027d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0283 A[PHI: r16 r17 r19
      0x0283: PHI (r16v2 java.lang.String) = (r16v5 java.lang.String), (r16v6 java.lang.String) binds: [B:145:0x0281, B:143:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x0283: PHI (r17v1 long) = (r17v4 long), (r17v5 long) binds: [B:145:0x0281, B:143:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x0283: PHI (r19v0 java.lang.String) = (r19v3 java.lang.String), (r19v4 java.lang.String) binds: [B:145:0x0281, B:143:0x027d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x028f A[PHI: r16 r17 r19
      0x028f: PHI (r16v4 java.lang.String) = (r16v2 java.lang.String), (r16v2 java.lang.String), (r16v5 java.lang.String) binds: [B:147:0x0287, B:149:0x028d, B:145:0x0281] A[DONT_GENERATE, DONT_INLINE]
      0x028f: PHI (r17v3 long) = (r17v1 long), (r17v1 long), (r17v4 long) binds: [B:147:0x0287, B:149:0x028d, B:145:0x0281] A[DONT_GENERATE, DONT_INLINE]
      0x028f: PHI (r19v2 java.lang.String) = (r19v0 java.lang.String), (r19v0 java.lang.String), (r19v3 java.lang.String) binds: [B:147:0x0287, B:149:0x028d, B:145:0x0281] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0359 A[PHI: r16
      0x0359: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v7 java.lang.String) binds: [B:138:0x026d, B:140:0x0273] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void th(com.bytedance.android.livesdk.message.model.MusicPanel r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusWidget.th(com.bytedance.android.livesdk.message.model.MusicPanel, boolean):void");
    }

    @Override // X.InterfaceC271150AdC
    public final void Id(MusicPanel music, Function1<? super C12M5<Object>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        MultiChorusViewModel multiChorusViewModel = this.h;
        if (multiChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel = null;
        }
        multiChorusViewModel.cl1(music, successCallback, failCallback);
    }

    @Override // X.InterfaceC271150AdC
    public final void Ad(final MusicPanel music, final Function1<Object, Unit> successCallback, final Function1<? super Throwable, Unit> failCallback) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        final MultiChorusViewModel multiChorusViewModel = this.h;
        if (multiChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel = null;
        }
        multiChorusViewModel.getClass();
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            C0A68.LIZ("MultiChorusViewModel", "joinMultiChorus -----------");
            MultiChorusApi multiChorusApi = (MultiChorusApi) LiveClient.get().getService(MultiChorusApi.class);
            long jLJIILIIL = music.getMusic().LJIILIIL();
            long j = KtExtFunsKt.parseLong(music.getTopUserIdString());
            String topUserIdString = music.getTopUserIdString();
            if (topUserIdString == null) {
                topUserIdString = "";
            }
            Observable<C12M5<JoinMultiChorusResponse>> observableJoinMultiChorus = multiChorusApi.joinMultiChorus(roomId, jLJIILIIL, j, topUserIdString, music.getMusic().LJIL());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableJoinMultiChorus.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new Function1<C12M5<JoinMultiChorusResponse>, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel$joinMultiChorus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v19, types: [com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel$joinMultiChorus$1$1$1] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C12M5<JoinMultiChorusResponse> c12m5) {
                    InterfaceC1162204Zt<IRoom> room2;
                    IRoom value2;
                    InterfaceC649050PRc value3;
                    Integer num;
                    C12M5<JoinMultiChorusResponse> c12m52 = c12m5;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("joinMultiChorus success LinkPlayerState.inst().data : ");
                    sb.append(C0C7H.LJIIJ().LIZIZ);
                    sb.append(" isAnchor : ");
                    sb.append(C270760AcZ.LJIIIIZZ());
                    sb.append(" isInWaitingList: ");
                    sb.append(c12m52.LIZJ.isInWaitingList());
                    C0A68.LIZ("MultiChorusViewModel", StringBuilderCache.release(sb));
                    Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
                    if ((num2 == null || num2.intValue() != 2) && !c12m52.LIZJ.isInWaitingList()) {
                        ToastUtil.centerToast(R.string.__res_0x7f119e5e);
                        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
                        if (interfaceC1591810rPsLJIIJ2 != null && (room2 = interfaceC1591810rPsLJIIJ2.getRoom()) != null && (value2 = room2.getValue()) != null) {
                            final MultiChorusViewModel multiChorusViewModel2 = multiChorusViewModel;
                            final MusicPanel musicPanel = music;
                            final Function1<Throwable, Unit> function1 = failCallback;
                            multiChorusViewModel2.Zk1().LIZLLL(multiChorusViewModel2.a, value2, new InterfaceC270610AcK() { // from class: com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel$joinMultiChorus$1$1$1
                                @Override // X.InterfaceC270610AcK
                                public final void onFailed(Exception exc) {
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel$joinMultiChorus$1$1$1$onSuccess$1] */
                                @Override // X.InterfaceC270610AcK
                                public final void onSuccess() {
                                    InterfaceC270590AcI interfaceC270590AcIZk1 = multiChorusViewModel2.Zk1();
                                    final MusicPanel musicPanel2 = musicPanel;
                                    final MultiChorusViewModel multiChorusViewModel3 = multiChorusViewModel2;
                                    final Function1<Throwable, Unit> function12 = function1;
                                    interfaceC270590AcIZk1.LIZJ(musicPanel2, new InterfaceC270600AcJ() { // from class: com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel$joinMultiChorus$1$1$1$onSuccess$1
                                        @Override // X.InterfaceC270600AcJ
                                        public final void LIZIZ() {
                                            C0A68.LIZ("MultiChorusViewModel", "joinMultiChorus  apply failed so leave");
                                            multiChorusViewModel3.cl1(musicPanel2, AFLambdaS357S0000000_5.get$arr$(115), AFLambdaS357S0000000_5.get$arr$(116));
                                            function12.invoke(new Throwable("failed"));
                                        }

                                        @Override // X.InterfaceC270600AcJ
                                        public final void LIZ(IApplyResult applyResult) {
                                            Intrinsics.checkNotNullParameter(applyResult, "applyResult");
                                            C0A68.LIZ("MultiChorusViewModel", "joinMultiChorus  apply success");
                                        }
                                    });
                                }
                            });
                        }
                    } else {
                        long jLJIILIIL2 = music.getMusic().LJIILIIL();
                        if (!Intrinsics.areEqual(multiChorusViewModel.p.getFirst(), music.getTopUserIdString()) || jLJIILIIL2 != multiChorusViewModel.p.getSecond().longValue()) {
                            ToastUtil.centerToast(R.string.__res_0x7f119e5f);
                        }
                    }
                    MultiChorusViewModel multiChorusViewModel3 = multiChorusViewModel;
                    multiChorusViewModel3.v = true;
                    NextLiveData<C269660Aan> nextLiveData = multiChorusViewModel3.u;
                    C269660Aan c269660Aan = new C269660Aan();
                    c269660Aan.LIZ = music;
                    c269660Aan.LIZIZ = true;
                    nextLiveData.setValue(c269660Aan);
                    Function1<Object, Unit> function12 = successCallback;
                    Intrinsics.checkNotNull(c12m52);
                    function12.invoke(c12m52);
                    if (!C270760AcZ.LJIIIIZZ()) {
                        KtvContext.L1.getClass();
                        InterfaceC1162704Zy<InterfaceC649050PRc> interfaceC1162704ZyTl1 = C0PWP.LJI().tl1();
                        if (interfaceC1162704ZyTl1 != null && (value3 = interfaceC1162704ZyTl1.getValue()) != null && value3.LJIIL() && (num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num.intValue() == 0) {
                            MultiChorusViewModel multiChorusViewModel4 = multiChorusViewModel;
                            Disposable disposableSubscribe = Observable.timer(multiChorusViewModel4.e, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS478S0200000_5(multiChorusViewModel4, music, 36), 44));
                            RxUtilKt.LIZIZ(disposableSubscribe, multiChorusViewModel4.c);
                            ((ArrayList) multiChorusViewModel.f).add(disposableSubscribe);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 44), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(failCallback, (Function1<? super IBaseUser, Unit>) 198), 44)), multiChorusViewModel.c);
        }
    }
}
