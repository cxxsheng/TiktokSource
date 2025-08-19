package com.bytedance.android.livesdk.authorize;

import X.C1484990oda;
import X.C1485000odb;
import X.C1485030ode;
import X.C1485040odf;
import X.C1485050odg;
import X.C1485100odl;
import X.C1485140odp;
import X.C1634230sWI;
import X.C2359291HGy;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.authorize.AuthorizeApi;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class AuthorizeGuideViewModel implements ByteXGenericLifecycleObserver {
    public static final C1485100odl r;
    public static final /* synthetic */ KProperty<Object>[] s;
    public final String a;
    public final String b;
    public final LifecycleOwner c;
    public final FragmentActivity d;
    public final BehaviorSubject<C1485030ode> e;
    public final BehaviorSubject<C1485040odf> f;
    public final BehaviorSubject<C1485050odg> g;
    public final BehaviorSubject<Boolean> h;
    public final BehaviorSubject<Boolean> i;
    public final BehaviorSubject<Boolean> j;
    public final BehaviorSubject<Integer> k;
    public final BehaviorSubject<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final PublishSubject<C1485000odb> f6235m;
    public final PublishSubject<C1484990oda> n;
    public boolean o;
    public final C1485140odp p;
    public final C1485140odp q;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            refreshStateIfNeeded();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            releaseCallbacks();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void releaseCallbacks() {
        C1485140odp c1485140odp = this.p;
        KProperty<Object>[] kPropertyArr = s;
        c1485140odp.LIZ(kPropertyArr[0], null);
        this.q.LIZ(kPropertyArr[1], null);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AuthorizeGuideViewModel.class, "contentCallback", "getContentCallback()Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$AbsCallback;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(AuthorizeGuideViewModel.class, "relationshipCallback", "getRelationshipCallback()Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$AbsCallback;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        s = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        r = new C1485100odl();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void refreshStateIfNeeded() {
        long id;
        if (!this.o) {
            return;
        }
        this.o = false;
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        AuthorizeApi authorizeApi = (AuthorizeApi) LiveClient.get().getService(AuthorizeApi.class);
        String str = this.a;
        if (currentRoom != null) {
            id = currentRoom.getId();
        } else {
            id = 0;
        }
        ((InterfaceC918970Zue) authorizeApi.checkAuthorizationStatus(str, id).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1049), 453)).as(C1634230sWI.LJFF(this.c))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1050), 453), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1051), 453));
    }

    public final void LIZ(String str) {
        C2359291HGy.LIZLLL().sendLog("authorize_icon_click", MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()), TuplesKt.to("scene_type", this.b), TuplesKt.to("icon_type", str)), new Object[0]);
    }

    public static boolean LIZIZ(AuthorizeGuideViewModel authorizeGuideViewModel, boolean z, boolean z2, int i) {
        C1485040odf value;
        C1485030ode value2;
        if ((i & 1) != 0) {
            Boolean value3 = authorizeGuideViewModel.h.getValue();
            if (value3 != null && !value3.booleanValue() && (value2 = authorizeGuideViewModel.e.getValue()) != null && value2.LIZJ()) {
                z = false;
            } else {
                z = true;
            }
        }
        if ((i & 2) != 0) {
            Boolean value4 = authorizeGuideViewModel.i.getValue();
            if (value4 != null && !value4.booleanValue() && (value = authorizeGuideViewModel.f.getValue()) != null && value.LIZJ()) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        authorizeGuideViewModel.getClass();
        if (z && z2) {
            return true;
        }
        return false;
    }

    public AuthorizeGuideViewModel(String source, String logSource, LifecycleOwner lifecycleOwner, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(logSource, "logSource");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = source;
        this.b = logSource;
        this.c = lifecycleOwner;
        this.d = activity;
        BehaviorSubject<C1485030ode> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.e = behaviorSubjectCreate;
        BehaviorSubject<C1485040odf> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.f = behaviorSubjectCreate2;
        BehaviorSubject<C1485050odg> behaviorSubjectCreate3 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate3, "create(...)");
        this.g = behaviorSubjectCreate3;
        BehaviorSubject<Boolean> behaviorSubjectCreate4 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate4, "create(...)");
        this.h = behaviorSubjectCreate4;
        BehaviorSubject<Boolean> behaviorSubjectCreate5 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate5, "create(...)");
        this.i = behaviorSubjectCreate5;
        BehaviorSubject<Boolean> behaviorSubjectCreate6 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate6, "create(...)");
        this.j = behaviorSubjectCreate6;
        BehaviorSubject<Integer> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(1);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.k = behaviorSubjectCreateDefault;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.l = behaviorSubjectCreateDefault2;
        PublishSubject<C1485000odb> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.f6235m = publishSubjectCreate;
        PublishSubject<C1484990oda> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.n = publishSubjectCreate2;
        this.o = true;
        this.p = new C1485140odp();
        this.q = new C1485140odp();
        lifecycleOwner.getLifecycle().addObserver(this);
        ((InterfaceC918970Zue) behaviorSubjectCreate4.as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1047), 453));
        ((InterfaceC918970Zue) behaviorSubjectCreate5.as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1048), 453));
        C2359291HGy.LIZLLL().sendLog("authorize_page_show", MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()), TuplesKt.to("scene_type", logSource)), new Object[0]);
    }
}
