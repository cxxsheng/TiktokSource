package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17WJ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17WJ implements C07VH, C17W3, InterfaceC1458510nws {
    public final InterfaceC20969616ux a;
    public final InterfaceC1636450sZs b;
    public final InterfaceC21093617Zr c;
    public final InterfaceC21122117eS d;
    public final RevenueInstanceScope e;
    public final C21092317Ze f;
    public InterfaceC21092017Zb g;
    public final CompositeDisposable h;
    public boolean i;
    public final BehaviorSubject<InterfaceC21092017Zb> j;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void LJIILL() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
        InterfaceC21092017Zb interfaceC21092017Zb = this.g;
        if (interfaceC21092017Zb != null) {
            interfaceC21092017Zb.onWidgetLoaded();
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        this.h.clear();
        InterfaceC21092017Zb interfaceC21092017Zb = this.g;
        if (interfaceC21092017Zb != null) {
            interfaceC21092017Zb.LIZLLL();
        }
        this.j.onComplete();
    }

    public final void LIZIZ() {
        InterfaceC21092017Zb c21121817eP;
        if (this.g != null) {
            return;
        }
        InterfaceC20969616ux interfaceC20969616ux = this.a;
        InterfaceC21093617Zr interfaceC21093617Zr = this.c;
        InterfaceC21122117eS interfaceC21122117eS = this.d;
        C21092317Ze c21092317Ze = this.f;
        Context context = this.b.getContext();
        RevenueInstanceScope revenueInstanceScope = this.e;
        if (C0QIY.LIZ()) {
            c21121817eP = new C21121917eQ(interfaceC21093617Zr, interfaceC21122117eS, c21092317Ze, context, revenueInstanceScope);
        } else {
            c21121817eP = new C21121817eP(interfaceC20969616ux, interfaceC21093617Zr, interfaceC21122117eS, context, revenueInstanceScope);
        }
        this.g = c21121817eP;
        c21121817eP.onStart();
        this.j.onNext(c21121817eP);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [X.17WK, java.lang.Object] */
    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
        String userId;
        if (this.i) {
            return;
        }
        this.i = true;
        ScopeManager scopeManager = ScopeManager.LIZ;
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        scopeManager.getClass();
        C21063417Ob c21063417Ob = (C21063417Ob) ScopeManager.LJFF(companion, C21063417Ob.class);
        if (c21063417Ob != null) {
            IRoom room = this.b.k6();
            Intrinsics.checkNotNullParameter(room, "room");
            ?? r2 = new Object() { // from class: X.17WK

                @SerializedName("room_id")
                public String LIZ = "";

                @SerializedName("anchor_id")
                public String LIZIZ = "";

                @SerializedName("sec_anchor_id")
                public String LIZJ = "";

                public final void LIZ(String str) {
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    this.LIZIZ = str;
                }

                public final void LIZIZ(String str) {
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    this.LIZ = str;
                }

                public final void LIZJ(String str) {
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    this.LIZJ = str;
                }
            };
            r2.LIZIZ(room.getIdStr());
            IBaseUser owner = room.getOwner();
            String secUid = null;
            if (owner != null) {
                userId = owner.getUserId();
            } else {
                userId = null;
            }
            r2.LIZ(String.valueOf(userId));
            IBaseUser owner2 = room.getOwner();
            if (owner2 != null) {
                secUid = owner2.getSecUid();
            }
            r2.LIZJ(String.valueOf(secUid));
            c21063417Ob.a.onNext(r2);
        }
        if (C671060QDt.LIZIZ().getServiceCenter()) {
            if (C671060QDt.LIZIZ().getDelayTimeMillis() > 0) {
                Observable<Long> observableTimer = Observable.timer(C671060QDt.LIZIZ().getDelayTimeMillis(), TimeUnit.MILLISECONDS);
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                DisposableKt.bind(observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 545), 922)), this.h);
                return;
            }
            LIZIZ();
            return;
        }
        this.j.onError(new Error("service center is not enabled"));
    }

    public C17WJ(InterfaceC20969616ux lynxCardService, InterfaceC1636450sZs roomDataService, InterfaceC21093617Zr rpcService, InterfaceC21122117eS centerService, RevenueInstanceScope scope, C21092317Ze nativeHostServiceImpl) {
        Intrinsics.checkNotNullParameter(lynxCardService, "lynxCardService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(rpcService, "rpcService");
        Intrinsics.checkNotNullParameter(centerService, "centerService");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(nativeHostServiceImpl, "nativeHostServiceImpl");
        this.a = lynxCardService;
        this.b = roomDataService;
        this.c = rpcService;
        this.d = centerService;
        this.e = scope;
        this.f = nativeHostServiceImpl;
        this.h = new CompositeDisposable();
        BehaviorSubject<InterfaceC21092017Zb> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.j = behaviorSubjectCreate;
    }
}
