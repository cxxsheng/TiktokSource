package com.bytedance.android.live.broadcastgame.xplay.singlecast;

import X.C07VH;
import X.C1394005Qx;
import X.C1464610o6i;
import X.C1465390o7y;
import X.C1467060oAf;
import X.C1621630sBy;
import X.C639220OvV;
import X.InterfaceC639290Ovc;
import X.InterfaceC639360Ovj;
import X.InterfaceC639380Ovl;
import X.InterfaceC644720PAl;
import Y.AActionS591S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.view.Surface;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.XplayMonitorSession;
import com.bytedance.android.live.broadcastgame.xplay.singlecast.IXplayGameCastService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayGameCastService implements C07VH, IXplayGameCastService {
    public final C1464610o6i a;
    public final IXplayCoreService b;
    public final C1465390o7y c;
    public final XplayMonitorSession d;
    public final InterfaceC639360Ovj e;
    public final InterfaceC639380Ovl f;
    public final CompositeDisposable g;
    public final Lazy h;

    @Override // X.C07VH
    public final void onStart() {
    }

    public final class GameCastSessionImpl implements IXplayGameCastService.IGameCastSession, InterfaceC639290Ovc {
        public final Pair<Integer, Integer> LIZ;
        public final CompositeDisposable LIZIZ;
        public final long LIZJ;
        public boolean LIZLLL;
        public ConnectableObservable<InterfaceC644720PAl> LJ;
        public final PublishSubject<IXplayGameCastService.IGameCastSession.Event> LJFF;
        public final /* synthetic */ XplayGameCastService LJI;

        @Override // X.InterfaceC639290Ovc
        public final void LIZLLL(String str) {
        }

        @Override // X.InterfaceC639290Ovc
        public final void onFrameAvailable(int i, int i2, int i3, long j) {
        }

        @Override // X.InterfaceC639290Ovc
        public final void setSurface(Surface surface) {
        }

        @Override // X.InterfaceC639290Ovc
        public final void LJ() {
            XplayLog.LIZ("XplayGameCastService", "CastListener.onStopCast called");
            if (this.LIZLLL) {
                stop();
            }
        }

        @Override // X.InterfaceC639290Ovc
        public final void LIZJ() {
            XplayLog.LIZ("XplayGameCastService", "CastListener.onBackCast called");
            if (this.LIZLLL) {
                this.LJFF.onNext(IXplayGameCastService.IGameCastSession.Event.ResumeCastClicked);
            }
        }

        @Override // X.InterfaceC639290Ovc
        public final void LJFF() {
            XplayLog.LIZ("XplayGameCastService", "CastListener.onResumeCast called");
            if (this.LIZLLL) {
                this.LJFF.onNext(IXplayGameCastService.IGameCastSession.Event.CastResumed);
            }
        }

        @Override // X.InterfaceC639290Ovc
        public final void LJI() {
            XplayLog.LIZ("XplayGameCastService", "CastListener.onMinimizeCast called");
            if (this.LIZLLL) {
                this.LJFF.onNext(IXplayGameCastService.IGameCastSession.Event.CastMinimized);
            }
        }

        @Override // X.InterfaceC639290Ovc
        public final void LIZIZ() {
            XplayLog.LIZ("XplayGameCastService", "CastListener.onStartCast called");
            this.LJI.d.LJFF(System.currentTimeMillis() - this.LIZJ, "start screen cast");
            ConnectableObservable<InterfaceC644720PAl> connectableObservable = this.LJ;
            if (connectableObservable != null) {
                connectableObservable.connect();
            }
            this.LJFF.onNext(IXplayGameCastService.IGameCastSession.Event.CastStarted);
        }

        @Override // com.bytedance.android.live.broadcastgame.xplay.singlecast.IXplayGameCastService.IGameCastSession
        public final void stop() {
            if (!this.LIZLLL) {
                return;
            }
            XplayLog.LIZJ("XplayGameCastService", "stopping game cast session");
            ((IMiddlewareBroadcastService) this.LJI.h.getValue()).stopCast(0);
            this.LIZIZ.clear();
            this.LJI.g.remove(this.LIZIZ);
            this.LJ = null;
            this.LIZLLL = false;
            this.LJFF.onNext(IXplayGameCastService.IGameCastSession.Event.CastStopped);
        }

        public final void LJII() {
            if (this.LIZLLL) {
                XplayLog.LIZIZ("XplayGameCastService", "game cast session is already started");
                return;
            }
            if (((IMiddlewareBroadcastService) this.LJI.h.getValue()).isCasting()) {
                XplayLog.LIZIZ("XplayGameCastService", "broadcast service is casting another stream");
                C1464610o6i c1464610o6i = this.LJI.a;
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b3c1);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                C1467060oAf.LJII(c1464610o6i, R.string.__res_0x7f11b3c7, strLJJIII, false, new ALambdaS861S0100000_30(this.LJI, 446));
                return;
            }
            if (this.LJI.g.isDisposed()) {
                XplayLog.LIZIZ("XplayGameCastService", "service is already disposed");
                return;
            }
            XplayLog.LIZJ("XplayGameCastService", "starting game cast session");
            RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS591S0100000_30(this, 14)), this.LJI.g);
            this.LJI.g.add(this.LIZIZ);
            this.LIZLLL = true;
            this.LJ = this.LJI.b.LJJLIL().publish();
            C1394005Qx c1394005Qx = new C1394005Qx();
            c1394005Qx.LIZ = true;
            C639220OvV c639220OvV = new C639220OvV();
            XplayGameCastService xplayGameCastService = this.LJI;
            c639220OvV.LJ = new XplaySingleCastStream(xplayGameCastService.e, xplayGameCastService.f);
            c639220OvV.LIZ = 1;
            c639220OvV.LIZJ = xplayGameCastService.a.LJII.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("小玩法：");
            sb.append(xplayGameCastService.a.LJII.LIZJ);
            c639220OvV.LIZLLL = StringBuilderCache.release(sb);
            c639220OvV.LJII = this.LIZ.getFirst().intValue();
            c639220OvV.LJI = this.LIZ.getSecond().intValue();
            C1464610o6i c1464610o6i2 = xplayGameCastService.a;
            c639220OvV.LJIIIIZZ = c1464610o6i2.LIZ;
            c639220OvV.LJIIJ = null;
            c639220OvV.LJIIJJI = c1464610o6i2.LJII.LJ;
            c639220OvV.LJIIIZ = this;
            c639220OvV.LJIIL = c1394005Qx;
            c639220OvV.LJIILIIL = true;
            ((IMiddlewareBroadcastService) this.LJI.h.getValue()).startCast(c639220OvV);
        }

        @Override // X.InterfaceC639290Ovc
        public final void LIZ(IInputVideoStream stream) {
            Intrinsics.checkNotNullParameter(stream, "stream");
            XplayLog.LIZ("XplayGameCastService", "CastListener.onInputStream called");
            ConnectableObservable<InterfaceC644720PAl> connectableObservable = this.LJ;
            if (connectableObservable == null) {
                return;
            }
            RxUtilKt.LIZIZ(connectableObservable.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS899S0100000_15(stream, 78), 324)), this.LIZIZ);
        }

        public GameCastSessionImpl(XplayGameCastService xplayGameCastService, Pair<Integer, Integer> streamSize) {
            Intrinsics.checkNotNullParameter(streamSize, "streamSize");
            this.LJI = xplayGameCastService;
            this.LIZ = streamSize;
            this.LIZIZ = new CompositeDisposable();
            this.LIZJ = System.currentTimeMillis();
            PublishSubject<IXplayGameCastService.IGameCastSession.Event> publishSubjectCreate = PublishSubject.create();
            Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
            this.LJFF = publishSubjectCreate;
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        this.g.dispose();
        XplayMonitorSession xplayMonitorSession = this.d;
        if (xplayMonitorSession.c == null) {
            xplayMonitorSession.LJIIJJI(System.currentTimeMillis() - xplayMonitorSession.b, 2, null);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.xplay.singlecast.IXplayGameCastService
    public final GameCastSessionImpl LIZ(Pair streamSize) {
        Intrinsics.checkNotNullParameter(streamSize, "streamSize");
        return new GameCastSessionImpl(this, streamSize);
    }

    public XplayGameCastService(C1464610o6i newEnv, IXplayCoreService xplayCoreService, C1465390o7y xplayTerminateService, XplayMonitorSession monitorSession, InterfaceC639360Ovj littleWindowService, InterfaceC639380Ovl xplayLittleWindowCastManager) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayCoreService, "xplayCoreService");
        Intrinsics.checkNotNullParameter(xplayTerminateService, "xplayTerminateService");
        Intrinsics.checkNotNullParameter(monitorSession, "monitorSession");
        Intrinsics.checkNotNullParameter(littleWindowService, "littleWindowService");
        Intrinsics.checkNotNullParameter(xplayLittleWindowCastManager, "xplayLittleWindowCastManager");
        this.a = newEnv;
        this.b = xplayCoreService;
        this.c = xplayTerminateService;
        this.d = monitorSession;
        this.e = littleWindowService;
        this.f = xplayLittleWindowCastManager;
        this.g = new CompositeDisposable();
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS312S0000000_15.get$arr$(41));
    }
}
