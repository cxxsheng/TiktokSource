package com.bytedance.android.live.xplay.basic;

import X.C07VH;
import X.C1477620oRh;
import X.C1477690oRo;
import X.C1477700oRp;
import X.C1477710oRq;
import X.C1477810oS0;
import X.C1477850oS4;
import X.C1477980oSH;
import X.C647860PMn;
import X.C648030PNe;
import X.InterfaceC1477790oRy;
import X.InterfaceC1477820oS1;
import X.InterfaceC644720PAl;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.xplay.basic.XplayCoreService;
import com.bytedance.android.live.xplay.basic.api.ErrorCodeException;
import com.bytedance.android.live.xplay.basic.api.XplayBasicState;
import com.bytedance.android.live.xplay.basic.api.XplayErrorCode;
import com.bytedance.android.live.xplay.basic.api.XplayException;
import com.bytedance.android.live.xplay.basic.log.XplayLog;
import com.bytedance.android.livehostapi.business.depend.openplatform.IHostOpenPlatformGameService;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi;
import com.bytedance.android.livehostapi.business.depend.xplay.XplayEnvParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.DeviceRegisterManager;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayCoreService implements C07VH, InterfaceC1477790oRy {
    public final C1477710oRq a;
    public final XplayMonitorSession b;
    public final C1477810oS0 c;
    public final CompositeDisposable d;
    public IXplayApi e;
    public IXplayInstanceApi f;
    public XplayBasicState g;
    public final PublishSubject<XplayBasicState> h;
    public final PublishSubject<XplayException> i;
    public final PublishSubject<InterfaceC644720PAl> j;
    public InterfaceC1477820oS1 k;
    public List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public String f6213m;
    public final Set<String> n;
    public String o;
    public Function2<? super View, ? super String, Unit> p;
    public final C1477690oRo q;

    @Override // X.InterfaceC1477790oRy
    public final PublishSubject LJJLIL() {
        return this.j;
    }

    @Override // X.InterfaceC1477790oRy
    public final PublishSubject LJJLJ() {
        return this.h;
    }

    @Override // X.InterfaceC1477790oRy
    public final PublishSubject getOnError() {
        return this.i;
    }

    @Override // X.InterfaceC1477790oRy
    public final XplayBasicState getState() {
        return this.g;
    }

    @Override // X.InterfaceC1477790oRy
    public final View getXplayView() {
        IXplayInstanceApi iXplayInstanceApi = this.f;
        if (iXplayInstanceApi == null || !iXplayInstanceApi.isInitialized()) {
            return null;
        }
        return iXplayInstanceApi.getGameView();
    }

    @Override // X.C07VH
    public final void onStop() {
        XplayLog.LIZJ("XplayCoreService", "onStop call");
        LJIILJJIL();
        this.d.clear();
    }

    public final Single<IXplayInstanceApi> LIZLLL() {
        IXplayInstanceApi iXplayInstanceApi = this.f;
        if (iXplayInstanceApi != null) {
            Single<IXplayInstanceApi> singleJust = Single.just(iXplayInstanceApi);
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
            return singleJust;
        }
        Single<IXplayInstanceApi> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0oRl
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<IXplayInstanceApi> emitter) {
                final IXplayApi xplayApiV2;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                IHostOpenPlatformGameService openPlatformGameService = C1606010rmm.LIZIZ.LJ().getOpenPlatformGameService();
                if (openPlatformGameService != null && (xplayApiV2 = openPlatformGameService.getXplayApiV2()) != null) {
                    final XplayCoreService xplayCoreService = this.LIZ;
                    xplayApiV2.initializeAsync(new IXplayApi.IXplayInitCallback() { // from class: X.0oRj
                        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi.IXplayInitCallback
                        public final void onSuccess() {
                            FragmentActivity fragmentActivity;
                            XplayLog.LIZ("XplayCoreService", "Xplay API init succeeded");
                            XplayCoreService xplayCoreService2 = xplayCoreService;
                            IXplayApi iXplayApi = xplayApiV2;
                            xplayCoreService2.e = iXplayApi;
                            IXplayInstanceApi iXplayInstanceApiCreateInstance = xplayCoreService2.f;
                            if (iXplayInstanceApiCreateInstance == null) {
                                XplayEnvParams xplayEnvParams = new XplayEnvParams();
                                Context context = xplayCoreService2.a.LIZ;
                                if (context instanceof FragmentActivity) {
                                    fragmentActivity = (FragmentActivity) context;
                                } else {
                                    fragmentActivity = null;
                                }
                                xplayEnvParams.setFragmentActivity(fragmentActivity);
                                String deviceId = DeviceRegisterManager.getDeviceId();
                                Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                                xplayEnvParams.setDeviceId(deviceId);
                                xplayEnvParams.setUserId(xplayCoreService2.a.LIZLLL);
                                iXplayInstanceApiCreateInstance = iXplayApi.createInstance(xplayEnvParams);
                            }
                            XplayCoreService xplayCoreService3 = xplayCoreService;
                            SingleEmitter<IXplayInstanceApi> singleEmitter = emitter;
                            xplayCoreService3.f = iXplayInstanceApiCreateInstance;
                            singleEmitter.onSuccess(iXplayInstanceApiCreateInstance);
                        }

                        @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi.IXplayInitCallback
                        public final void onFailure(int i) {
                            SingleEmitter<IXplayInstanceApi> singleEmitter = emitter;
                            Integer numValueOf = Integer.valueOf(i);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Xplay API init failed, errorCode = ");
                            sb.append(i);
                            singleEmitter.onError(new ErrorCodeException(numValueOf, StringBuilderCache.release(sb), null));
                        }
                    }, xplayCoreService.a.LJ);
                } else {
                    emitter.onError(new ErrorCodeException(-1, "Xplay API is not available", null));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    @Override // X.InterfaceC1477790oRy
    public final List<C648030PNe> LJIIIZ() {
        List<C1477980oSH> listLLZZLLIL;
        ArrayList arrayList = new ArrayList();
        IXplayInstanceApi iXplayInstanceApi = this.f;
        if (iXplayInstanceApi != null && iXplayInstanceApi.isInitialized() && (listLLZZLLIL = iXplayInstanceApi.LLZZLLIL()) != null) {
            for (C1477980oSH c1477980oSH : listLLZZLLIL) {
                C648030PNe c648030PNe = new C648030PNe();
                c648030PNe.LIZ = c1477980oSH.LIZ;
                c648030PNe.LIZIZ = c1477980oSH.LIZIZ;
                c648030PNe.LIZJ = c1477980oSH.LIZJ;
                arrayList.add(c648030PNe);
            }
        }
        return arrayList;
    }

    public final void LJIILJJIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopGame called, state=");
        sb.append(this.g);
        sb.append(", instance=");
        sb.append(this.f);
        XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb));
        IXplayInstanceApi iXplayInstanceApi = this.f;
        if (iXplayInstanceApi != null && iXplayInstanceApi.isInitialized()) {
            iXplayInstanceApi.stopGame();
        }
        this.f = null;
        LJIILIIL(XplayBasicState.Stopped);
    }

    @Override // X.InterfaceC1477790oRy
    public final void LJJLIIJ() {
        if (this.g != XplayBasicState.Loaded) {
            XplayErrorCode xplayErrorCode = XplayErrorCode.STATE_NOT_LOADED;
            Intrinsics.checkNotNullParameter(xplayErrorCode, "xplayErrorCode");
            LJIIJJI(new C1477700oRp(xplayErrorCode, null));
            return;
        }
        IXplayInstanceApi iXplayInstanceApi = this.f;
        if (iXplayInstanceApi == null) {
            XplayErrorCode xplayErrorCode2 = XplayErrorCode.XPLAY_INSTANCE_NULL;
            Intrinsics.checkNotNullParameter(xplayErrorCode2, "xplayErrorCode");
            LJIIJJI(new C1477700oRp(xplayErrorCode2, null));
            LJIILIIL(XplayBasicState.Stopped);
            return;
        }
        XplayLog.LIZJ("XplayCoreService", "running game");
        iXplayInstanceApi.playGame();
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(LIZLLL().subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(259), 444), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(260), 444)), this.d);
    }

    @Override // X.InterfaceC1477790oRy
    public final void pauseGame() {
        IXplayInstanceApi iXplayInstanceApi;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseGame called, state=");
        sb.append(this.g);
        sb.append(", instance=");
        sb.append(this.f);
        XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb));
        IXplayInstanceApi iXplayInstanceApi2 = this.f;
        if (iXplayInstanceApi2 != null && iXplayInstanceApi2.isInitialized() && (iXplayInstanceApi = this.f) != null) {
            iXplayInstanceApi.pauseGame();
        }
    }

    @Override // X.InterfaceC1477790oRy
    public final void resumeGame() {
        IXplayInstanceApi iXplayInstanceApi;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumeGame called, state=");
        sb.append(this.g);
        sb.append(", instance=");
        sb.append(this.f);
        XplayLog.LIZJ("XplayCoreService", StringBuilderCache.release(sb));
        IXplayInstanceApi iXplayInstanceApi2 = this.f;
        if (iXplayInstanceApi2 != null && iXplayInstanceApi2.isInitialized() && (iXplayInstanceApi = this.f) != null) {
            iXplayInstanceApi.resumeGame();
        }
    }

    @Override // X.InterfaceC1477790oRy
    public final void LJII(C647860PMn callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.k = callback;
    }

    @Override // X.InterfaceC1477790oRy
    public final void LJIIIIZZ(C1477850oS4 manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        IXplayInstanceApi iXplayInstanceApi = this.f;
        if (iXplayInstanceApi != null && iXplayInstanceApi.isInitialized()) {
            manager.getClass();
            manager.a = iXplayInstanceApi;
            iXplayInstanceApi.registerReceiveMsgListener(manager);
        }
    }

    @Override // X.InterfaceC1477790oRy
    public final int switchRemoteSimulcastStreamType(int i) {
        IXplayInstanceApi iXplayInstanceApi = this.f;
        if (iXplayInstanceApi != null && iXplayInstanceApi.isInitialized()) {
            return iXplayInstanceApi.switchRemoteSimulcastStreamType(i);
        }
        return -1;
    }

    @Override // X.InterfaceC1477790oRy
    public final void LJIIJ(C1477620oRh params) {
        Intrinsics.checkNotNullParameter(params, "params");
        RxUtilKt.LIZIZ(LIZLLL().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, params, 119), 444), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1020), 444)), this.d);
    }

    public final void LJIILIIL(XplayBasicState xplayBasicState) {
        if (this.g != xplayBasicState) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state changed from ");
            sb.append(this.g);
            sb.append(" to ");
            sb.append(xplayBasicState);
            XplayLog.LIZ("XplayCoreService", StringBuilderCache.release(sb));
            this.g = xplayBasicState;
            this.h.onNext(xplayBasicState);
        }
    }

    @Override // X.InterfaceC1477790oRy
    public final void LJFF(Function2<? super View, ? super String, Unit> function2) {
        IXplayInstanceApi iXplayInstanceApi;
        List<String> list;
        int iIndexOf;
        if (this.o == null && (iXplayInstanceApi = this.f) != null && iXplayInstanceApi.isInitialized() && (list = this.l) != null && (!list.isEmpty()) && (iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) list, this.f6213m)) >= 0 && iIndexOf < list.size()) {
            int size = iIndexOf + 1;
            if (size >= list.size()) {
                size -= list.size();
            }
            if (size < list.size()) {
                String str = list.get(size);
                if (this.n.contains(str)) {
                    iXplayInstanceApi.e(str);
                    String str2 = this.f6213m;
                    if (str2 != null) {
                        iXplayInstanceApi.b(str2);
                    }
                    this.f6213m = str;
                    function2.invoke(iXplayInstanceApi.LLZZ(str), str);
                    return;
                }
                this.o = str;
                this.p = function2;
                iXplayInstanceApi.c(str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(X.C1477700oRp r13) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.xplay.basic.XplayCoreService.LJIIJJI(X.0oRp):void");
    }

    @Override // X.InterfaceC1477790oRy
    public final void LIZ(String str, boolean z) {
        IXplayInstanceApi iXplayInstanceApi = this.f;
        if (iXplayInstanceApi != null && iXplayInstanceApi.isInitialized()) {
            iXplayInstanceApi.LIZ(str, z);
        }
    }

    @Override // X.InterfaceC1477790oRy
    public final void LIZJ(float f, float f2, float f3) {
        IXplayInstanceApi iXplayInstanceApi = this.f;
        if (iXplayInstanceApi != null && iXplayInstanceApi.isInitialized()) {
            IXplayInstanceApi.CC.setVideoExternalConfig$default(iXplayInstanceApi, f, f2, f3, false, 8, null);
        }
    }

    public XplayCoreService(C1477710oRq newEnv, XplayMonitorSession monitorSession, C1477810oS0 xplayLogService) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(monitorSession, "monitorSession");
        Intrinsics.checkNotNullParameter(xplayLogService, "xplayLogService");
        this.a = newEnv;
        this.b = monitorSession;
        this.c = xplayLogService;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        newEnv.getClass();
        this.g = XplayBasicState.Stopped;
        PublishSubject<XplayBasicState> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.h = publishSubjectCreate;
        PublishSubject<XplayException> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.i = publishSubjectCreate2;
        PublishSubject<InterfaceC644720PAl> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.j = publishSubjectCreate3;
        this.n = new LinkedHashSet();
        C1477690oRo c1477690oRo = new C1477690oRo(publishSubjectCreate3);
        RxUtilKt.LIZIZ(c1477690oRo, compositeDisposable);
        this.q = c1477690oRo;
    }

    @Override // X.InterfaceC1477790oRy
    public final void LIZIZ(String str, float f, float f2, float f3, boolean z) {
        IXplayInstanceApi iXplayInstanceApi = this.f;
        if (iXplayInstanceApi != null && iXplayInstanceApi.isInitialized()) {
            iXplayInstanceApi.LIZIZ(str, f, f2, f3, z);
        }
    }
}
