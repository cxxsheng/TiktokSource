package com.bytedance.android.live.liveinteract.plantform.core;

import X.C0C7H;
import X.C0Q6W;
import X.C1637570sbg;
import X.C309430Bxq;
import X.C310000Byl;
import X.C659540PnB;
import X.C659550PnC;
import X.C945080aal;
import X.InterfaceC1698806eF;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.BlackFrameManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.RTCEngine;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class BlackFrameManager {
    public final IRoom LIZ;
    public final DataCenter LIZIZ;
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> LIZJ;
    public WeakReference<Client> LJ;
    public WeakReference<LiveCore> LJFF;
    public Integer LJI;
    public Integer LJII;
    public List<ILinkPlayerInfoBridge> LJIIIIZZ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(36));
    public final AtomicBoolean LJIIIZ = new AtomicBoolean(false);
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(83));
    public final C659540PnB LJIIJJI = new C310000Byl() { // from class: X.0PnB
        @Override // X.C310000Byl, X.C0CAI
        public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
            Integer numValueOf;
            Integer numValueOf2;
            Client client;
            Integer numValueOf3;
            Integer numValueOf4;
            Integer numValueOf5;
            Object next;
            this.a.LJIIIIZZ = list;
            Client client2 = null;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((ILinkPlayerInfoBridge) next).getInteractId(), C0C58.LJIIL().LJFF)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
            } else {
                iLinkPlayerInfoBridge = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onOnlineListChanged ;; currentLinkType != lastLinkType == ");
            if (iLinkPlayerInfoBridge != null) {
                numValueOf = Integer.valueOf(iLinkPlayerInfoBridge.getLinkType());
            } else {
                numValueOf = null;
            }
            sb.append(!Intrinsics.areEqual(numValueOf, this.a.LJII));
            sb.append("  ;; currentLinkType == ");
            if (iLinkPlayerInfoBridge != null) {
                numValueOf2 = Integer.valueOf(iLinkPlayerInfoBridge.getLinkType());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            sb.append(" ;;  lastLinkType == ");
            sb.append(this.a.LJII);
            sb.append(" ;; rtcClient == ");
            WeakReference<Client> weakReference = this.a.LJ;
            if (weakReference != null) {
                client = weakReference.get();
            } else {
                client = null;
            }
            sb.append(client);
            ALogger.i("BlackFrameManager", StringBuilderCache.release(sb));
            if (C0C7H.LJIIJ().LJIIL()) {
                if (iLinkPlayerInfoBridge != null) {
                    numValueOf3 = Integer.valueOf(iLinkPlayerInfoBridge.getLinkType());
                } else {
                    numValueOf3 = null;
                }
                if (!Intrinsics.areEqual(numValueOf3, this.a.LJII)) {
                    WeakReference<Client> weakReference2 = this.a.LJ;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        BlackFrameManager blackFrameManager = this.a;
                        if (iLinkPlayerInfoBridge != null) {
                            numValueOf5 = Integer.valueOf(iLinkPlayerInfoBridge.getLinkType());
                        } else {
                            numValueOf5 = null;
                        }
                        blackFrameManager.LJII = numValueOf5;
                    } else {
                        this.a.LJII = null;
                    }
                    BlackFrameManager blackFrameManager2 = this.a;
                    if (iLinkPlayerInfoBridge != null) {
                        numValueOf4 = Integer.valueOf(iLinkPlayerInfoBridge.getLinkType());
                    } else {
                        numValueOf4 = null;
                    }
                    WeakReference<Client> weakReference3 = this.a.LJ;
                    if (weakReference3 != null) {
                        client2 = weakReference3.get();
                    }
                    blackFrameManager2.LJFF(numValueOf4, client2, "online_list_change");
                }
            }
        }
    };
    public final C659550PnC LJIIL = new InterfaceC1698806eF() { // from class: X.0PnC
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            Integer num = (Integer) obj;
            if (num != null) {
                if (num.intValue() == 0) {
                    BlackFrameManager blackFrameManager = this.a;
                    blackFrameManager.LJII = null;
                    blackFrameManager.LJIIIIZZ = null;
                    blackFrameManager.LJI = null;
                    blackFrameManager.LJ = null;
                    blackFrameManager.LJFF = null;
                    ((CompositeDisposable) blackFrameManager.LJIIJ.getValue()).clear();
                    return;
                }
                if (num.intValue() == 2) {
                    BlackFrameManager blackFrameManager2 = this.a;
                    blackFrameManager2.LJIIJJI.LJIIJ(blackFrameManager2.LJIIIIZZ);
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LinkStateObserver ;; LinkPlayerState == ");
            sb.append(num);
            ALogger.i("BlackFrameManager", StringBuilderCache.release(sb));
        }
    };

    public final void LIZ() {
        LIZJ().K(this.LJIIJJI);
        C0C7H.LJIIJ().LJI(this.LJIIL);
    }

    public final void LIZIZ() {
        LIZJ().B(this.LJIIJJI);
        C0C7H.LJIIJ().LJIIIZ(this.LJIIL);
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJI = null;
        this.LJ = null;
        this.LJFF = null;
        ((CompositeDisposable) this.LJIIJ.getValue()).clear();
    }

    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> LIZJ() {
        if (this.LIZJ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLinkUserCenter ;; mLinkUserCenter == ");
            sb.append(this.LIZJ);
            ALogger.i("BlackFrameManager", StringBuilderCache.release(sb));
            IRoom iRoom = this.LIZ;
            DataCenter dataCenter = this.LIZIZ;
            if (iRoom != null && dataCenter != null) {
                this.LIZJ = new LinkUserInfoCenterV2(iRoom, dataCenter);
            }
        }
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter = this.LIZJ;
        Intrinsics.checkNotNull(iLinkUserInfoCenter, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter<com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge>");
        return iLinkUserInfoCenter;
    }

    public final void LJ() {
        Integer numValueOf;
        LiveCore liveCore;
        LiveCore.Builder builder;
        Integer num = this.LJI;
        WeakReference<LiveCore> weakReference = this.LJFF;
        Client client = null;
        if (weakReference != null && (liveCore = weakReference.get()) != null && (builder = liveCore.getBuilder()) != null) {
            numValueOf = Integer.valueOf(builder.getVideoCaptureDevice());
        } else {
            numValueOf = null;
        }
        if (!Intrinsics.areEqual(num, numValueOf)) {
            Integer num2 = this.LJII;
            WeakReference<Client> weakReference2 = this.LJ;
            if (weakReference2 != null) {
                client = weakReference2.get();
            }
            LJFF(num2, client, "video_capture_device_change");
        }
        Observable<Long> observableTimer = Observable.timer(((Number) this.LIZLLL.getValue()).longValue(), TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 231), 98));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, (CompositeDisposable) this.LJIIJ.getValue());
        }
    }

    public final void LIZLLL(WeakReference<Client> weakReference, WeakReference<LiveCore> weakReference2) {
        this.LJ = weakReference;
        this.LJFF = weakReference2;
        LJIIJ(this.LJIIIIZZ);
        LJ();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0PnC] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0PnB] */
    public BlackFrameManager(IRoom iRoom, DataCenter dataCenter, ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter) {
        this.LIZ = iRoom;
        this.LIZIZ = dataCenter;
        this.LIZJ = iLinkUserInfoCenter;
    }

    public final void LJFF(Integer num, Client client, String str) {
        Integer numValueOf;
        RTCEngine rtcEngine;
        WeakReference<LiveCore> weakReference;
        LiveCore liveCore;
        LiveCore.Builder builder;
        LiveCore liveCore2;
        LiveCore.Builder builder2;
        if (C309430Bxq.LJJIJL()) {
            if (!((Boolean) C0Q6W.r.getValue(null, C0Q6W.LIZ[249])).booleanValue()) {
                return;
            }
        } else if (!((Boolean) C0Q6W.s.getValue(null, C0Q6W.LIZ[250])).booleanValue()) {
            return;
        }
        WeakReference<LiveCore> weakReference2 = this.LJFF;
        if (weakReference2 != null && (liveCore2 = weakReference2.get()) != null && (builder2 = liveCore2.getBuilder()) != null) {
            numValueOf = Integer.valueOf(builder2.getVideoCaptureDevice());
        } else {
            numValueOf = null;
        }
        this.LJI = numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source == ");
        sb.append(str);
        sb.append(" ;; switchVideoSourceType ;; currentLinktype == ");
        sb.append(num);
        sb.append(" ;; client == ");
        sb.append(client);
        sb.append(" ;; rtcEngine == ");
        if (client != null) {
            rtcEngine = client.getRtcEngine();
        } else {
            rtcEngine = null;
        }
        sb.append(rtcEngine);
        ALogger.i("BlackFrameManager", StringBuilderCache.release(sb));
        if (num != null && num.intValue() == 2 && (weakReference = this.LJFF) != null && (liveCore = weakReference.get()) != null && (builder = liveCore.getBuilder()) != null && builder.getVideoCaptureDevice() == 5) {
            if (((Boolean) C0Q6W.q.getValue(null, C0Q6W.LIZ[248])).booleanValue() && ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isMultiChorusEnable()) {
                if (client != null) {
                    ALogger.i("BlackFrameManager", "switchVideoSourceType ;; stop rtc internal ;; reason is business intercept");
                    client.LLJJL(false);
                    return;
                }
                return;
            }
            if (client != null) {
                ALogger.i("BlackFrameManager", "switchVideoSourceType ;; start rtc internal");
                client.LLJJL(true);
            }
            this.LJIIIZ.set(true);
            return;
        }
        if (client != null) {
            ALogger.i("BlackFrameManager", "switchVideoSourceType ;; stop rtc internal ;; reason is not meet start rtc interval conditions");
            client.LLJJL(false);
        }
        this.LJIIIZ.set(false);
    }
}
