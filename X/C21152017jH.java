package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.live.recharge.nopassword.NoPasswordScene;
import com.bytedance.android.live.recharge.panel.RechargeBizScene;
import com.bytedance.android.live.recharge.trace.RechargeTraceStep;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservable;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservableImpl;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21152017jH implements InterfaceC21149417ir, C07VH {
    public final C21152417jL a;
    public final InterfaceC21149817iv b;
    public final ILinkService c;
    public AObjectS180S0100000_43 d;
    public final BehaviorSubject<C21165117lO> e;
    public final Lazy f;

    @Override // X.InterfaceC21149417ir
    public final BehaviorObservable<C21165117lO> observeSignInfo() {
        return new BehaviorObservableImpl(this.e);
    }

    @Override // X.C07VH
    public final void onStop() {
        AObjectS180S0100000_43 aObjectS180S0100000_43 = this.d;
        if (aObjectS180S0100000_43 != null) {
            this.c.getPkService().LIZJ(aObjectS180S0100000_43);
            this.c.getMultiAnchorService().LIZJ(aObjectS180S0100000_43);
        }
        this.d = null;
    }

    @Override // X.C07VH
    public final void onStart() {
        if (this.b.LJJJLL(this.a.LIZ)) {
            LIZ(null);
            if (this.f.getValue() == NoPasswordScene.SCENE_PK) {
                AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 38);
                this.d = aObjectS180S0100000_43;
                this.c.getPkService().LIZLLL(aObjectS180S0100000_43);
                this.c.getMultiAnchorService().LIZLLL(aObjectS180S0100000_43);
            }
        }
    }

    @Override // X.InterfaceC21149417ir
    public final void requestSignInfo(Long l) {
        LIZ(l);
    }

    public final void LIZ(Long l) {
        long jLongValue;
        this.b.LJJJJLI();
        Pair[] pairArr = {TuplesKt.to("no_password_scene", ((NoPasswordScene) this.f.getValue()).getValue())};
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        C21152917jQ c21152917jQ = C21152917jQ.LIZ;
        c21152917jQ.LIZIZ("", CollectionsKt__CollectionsKt.emptyList(), linkedHashMap);
        c21152917jQ.LIZJ("livesdk_no_password_sign_info", CollectionsKt__CollectionsKt.emptyList(), linkedHashMap);
        C1642860skD.LIZ(RechargeTraceStep.STEP_NO_PASSWORD_SIGN_INFO, C784530UjI.LIZJ(linkedHashMap));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = this.a.LIZ.LIZLLL;
        }
        long j = C21146917iS.LIZ.LIZIZ;
        RechargeBizScene rechargeBizSceneLIZ = C21149717iu.LIZ(this.a.LIZ);
        InterfaceC21149817iv interfaceC21149817iv = this.b;
        if (jLongValue < j) {
            jLongValue = j;
        }
        Single<C21165117lO> singleLJIIJJI = interfaceC21149817iv.LJIIJJI(jLongValue, rechargeBizSceneLIZ);
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Single<C21165117lO> singleSubscribeOn = singleLJIIJJI.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        DisposableKt.bind(singleSubscribeOn.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 93), 242), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(52), 243)), this.a.LJ);
    }

    public C21152017jH(C21152417jL panelContext, InterfaceC21149817iv noPasswordService, ILinkService linkService) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        Intrinsics.checkNotNullParameter(noPasswordService, "noPasswordService");
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.a = panelContext;
        this.b = noPasswordService;
        this.c = linkService;
        BehaviorSubject<C21165117lO> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create()");
        this.e = behaviorSubjectCreate;
        this.f = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 90));
    }
}
