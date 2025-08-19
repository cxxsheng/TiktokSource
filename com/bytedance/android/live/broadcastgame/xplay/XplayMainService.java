package com.bytedance.android.live.broadcastgame.xplay;

import X.C07VH;
import X.C1461840o2F;
import X.C1464610o6i;
import X.C1467060oAf;
import X.C1467100oAj;
import X.C21234017wV;
import X.InterfaceC1467090oAi;
import X.InterfaceC1530005s7;
import X.InterfaceC651700PaX;
import Y.AActionS591S0100000_30;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.xplay.IXplayMainService;
import com.bytedance.android.live.broadcastgame.xplay.singlecast.XplayGameCastAbility;
import com.bytedance.android.live.broadcastgame.xplay.singlecast.XplaySingleCastScope;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayMainService implements C07VH, IXplayMainService, Observer<KVData> {
    public final XplayScope a;
    public final C1464610o6i b;
    public final InterfaceC1467090oAi c;
    public final C1461840o2F d;
    public final XplayMonitorSession e;
    public final CompositeDisposable f;
    public IXplayMainService.State g;
    public final PublishSubject<IXplayMainService.State> h;
    public final PublishSubject<C1467100oAj> i;
    public Throwable j;
    public final boolean k;
    public Disposable l;

    @Override // X.C07VH
    public final void onStop() {
        this.f.dispose();
        this.f.clear();
        this.h.onComplete();
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.IXplayMainService
    public final void LIZJ() {
        ScopeManager scopeManager = ScopeManager.LIZ;
        XplayScope xplayScope = this.a;
        scopeManager.getClass();
        InterfaceC1530005s7 interfaceC1530005s7LIZJ = ScopeManager.LIZJ(xplayScope, XplaySingleCastScope.class);
        if (interfaceC1530005s7LIZJ != null && ScopeManager.LJFF(interfaceC1530005s7LIZJ, XplayGameCastAbility.class) != null) {
            XplayGameCastAbility.LIZIZ(null, false);
        }
    }

    public final void LIZIZ() {
        try {
            XplaySingleCastScope.__ScopeImpl __scopeimpl = new XplaySingleCastScope.__ScopeImpl(this.a);
            __scopeimpl.__buildScope();
            C21234017wV.LIZ(__scopeimpl);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.xpl.xpl11", "stsincas", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtils.handleException(this.b.LIZ, th);
            XplayLog.LIZIZ("XplayMainService", "Failed to enter single cast scope: " + th);
        }
    }

    public final void LIZ() {
        IXplayMainService.State state = this.g;
        IXplayMainService.State state2 = IXplayMainService.State.Starting;
        if (state.isAtLeast(state2)) {
            return;
        }
        XplayLog.LIZJ("XplayMainService", "starting");
        if (state2 != this.g) {
            this.g = state2;
            this.h.onNext(state2);
        }
        C1467100oAj c1467100oAj = new C1467100oAj();
        this.i.onNext(c1467100oAj);
        ALambdaS503S0200000_30 aLambdaS503S0200000_30 = new ALambdaS503S0200000_30(this, c1467100oAj, 89);
        XplayCompositeTaskBuilderScopeImpl xplayCompositeTaskBuilderScopeImpl = new XplayCompositeTaskBuilderScopeImpl(AFLambdaS443S0000000_30.get$arr$(7));
        aLambdaS503S0200000_30.invoke(xplayCompositeTaskBuilderScopeImpl);
        RxUtilKt.LIZIZ(xplayCompositeTaskBuilderScopeImpl.LIZ.invoke(xplayCompositeTaskBuilderScopeImpl, xplayCompositeTaskBuilderScopeImpl.LIZIZ).LIZ().LIZ().subscribe(new AActionS591S0100000_30(this, 11), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 717), 312)), this.f);
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(this.h.switchMap(new AFunctionS463S0100000_30((Function1) new ALambdaS914S0100000_30(this, 715), 17)).subscribe(), this.f);
        RxUtilKt.LIZIZ(Observable.merge(this.c.LIZLLL(), C1467060oAf.LIZIZ).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 716), 312)), this.f);
        DataCenter dataCenter = this.b.LJIIIIZZ;
        if (dataCenter != null) {
            dataCenter.observe("data_link_state", this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        IXplayCoreService iXplayCoreService;
        IXplayCoreService iXplayCoreService2;
        IXplayCoreService iXplayCoreService3;
        IXplayCoreService iXplayCoreService4;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 872172481 && key.equals("data_link_state")) {
            Integer num = (Integer) kVData.getData();
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue == 32) {
                    Disposable disposable = this.l;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.l = null;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("switchToMultiCastInGaming， isEnableSeverMergeStreamForMultiLink: ");
                    sb.append(C1467060oAf.LJFF());
                    XplayLog.LIZJ("XplayMainService", StringBuilderCache.release(sb));
                    ScopeManager scopeManager = ScopeManager.LIZ;
                    XplayScope xplayScope = this.a;
                    scopeManager.getClass();
                    InterfaceC1530005s7 interfaceC1530005s7LIZJ = ScopeManager.LIZJ(xplayScope, XplaySingleCastScope.class);
                    if (interfaceC1530005s7LIZJ != null) {
                        C21234017wV.LIZJ(interfaceC1530005s7LIZJ);
                    }
                    if (C1467060oAf.LJFF()) {
                        XplayGlobalServiceImpl xplayGlobalServiceImpl = XplayGlobalServiceImpl.LIZ;
                        InterfaceC651700PaX interfaceC651700PaXLJIILJJIL = xplayGlobalServiceImpl.LJIILJJIL();
                        if (interfaceC651700PaXLJIILJJIL != null && (iXplayCoreService4 = (IXplayCoreService) interfaceC651700PaXLJIILJJIL.getService(IXplayCoreService.class)) != null) {
                            iXplayCoreService4.LJJLL(false);
                        }
                        InterfaceC651700PaX interfaceC651700PaXLJIILJJIL2 = xplayGlobalServiceImpl.LJIILJJIL();
                        if (interfaceC651700PaXLJIILJJIL2 != null && (iXplayCoreService3 = (IXplayCoreService) interfaceC651700PaXLJIILJJIL2.getService(IXplayCoreService.class)) != null) {
                            iXplayCoreService3.LJLI(true);
                            return;
                        }
                        return;
                    }
                    XplayGlobalServiceImpl xplayGlobalServiceImpl2 = XplayGlobalServiceImpl.LIZ;
                    InterfaceC651700PaX interfaceC651700PaXLJIILJJIL3 = xplayGlobalServiceImpl2.LJIILJJIL();
                    if (interfaceC651700PaXLJIILJJIL3 != null && (iXplayCoreService2 = (IXplayCoreService) interfaceC651700PaXLJIILJJIL3.getService(IXplayCoreService.class)) != null) {
                        iXplayCoreService2.LJJLL(true);
                    }
                    InterfaceC651700PaX interfaceC651700PaXLJIILJJIL4 = xplayGlobalServiceImpl2.LJIILJJIL();
                    if (interfaceC651700PaXLJIILJJIL4 == null || (iXplayCoreService = (IXplayCoreService) interfaceC651700PaXLJIILJJIL4.getService(IXplayCoreService.class)) == null) {
                        return;
                    }
                    iXplayCoreService.LJLI(false);
                    return;
                }
                if (iIntValue != 0) {
                    return;
                }
            }
            Disposable disposableSubscribe = Observable.timer(500L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 711), 312));
            RxUtilKt.LIZIZ(disposableSubscribe, this.f);
            this.l = disposableSubscribe;
        }
    }

    public XplayMainService(XplayScope xplayScope, C1464610o6i newEnv, InterfaceC1467090oAi xplayPanelService, C1461840o2F xplayInternalContext, XplayMonitorSession monitorSession) {
        boolean z;
        Intrinsics.checkNotNullParameter(xplayScope, "xplayScope");
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayPanelService, "xplayPanelService");
        Intrinsics.checkNotNullParameter(xplayInternalContext, "xplayInternalContext");
        Intrinsics.checkNotNullParameter(monitorSession, "monitorSession");
        this.a = xplayScope;
        this.b = newEnv;
        this.c = xplayPanelService;
        this.d = xplayInternalContext;
        this.e = monitorSession;
        this.f = new CompositeDisposable();
        this.g = IXplayMainService.State.Uninitialized;
        PublishSubject<IXplayMainService.State> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.h = publishSubjectCreate;
        PublishSubject<C1467100oAj> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.i = publishSubjectCreate2;
        if (new SettingKey<Boolean>() { // from class: X.080q
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && xplayInternalContext.Zk1().getValue() != XplayScene.RevenueLink) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
    }
}
