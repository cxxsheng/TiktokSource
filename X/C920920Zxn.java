package X;

import Y.AObjectS160S0100000_22;
import Y.AObjectS78S0200000_22;
import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.business.depend.livead.IMiddlewareLiveMiniAppService;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.detail.LiveRoomDurationRetrieveLogger;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager;
import com.bytedance.android.livesdk.config.LIVE_SESSION_LOG;
import com.bytedance.android.livesdk.config.LIVE_SESSION_LOG2;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zxn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920920Zxn extends AbsLiveRoomLoggerEvent {
    public long LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public ILivePlayerClient LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public EndReason LJIILJJIL;
    public C789810Uro LJIILL;
    public long LJIILLIIL;
    public String LJIIZILJ;

    /* JADX WARN: Removed duplicated region for block: B:276:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0712  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL() {
        /*
            Method dump skipped, instructions count: 3026
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C920920Zxn.LJIILJJIL():void");
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIL() {
        this.LJII = SystemClock.elapsedRealtime();
        this.LJI = 0L;
        this.LJIILLIIL = 0L;
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIJJI() {
        MutableLiveData<Integer> mutableLiveData;
        this.LJIIJJI = false;
        C789810Uro c789810Uro = this.LJIILL;
        if (c789810Uro != null && (mutableLiveData = c789810Uro.LJIIIZ) != null) {
            mutableLiveData.removeObserver(this.LIZ.LJIILIIL.LJ);
        }
        this.LJIIJ = true;
        this.LJIILIIL = false;
        this.LJIIIIZZ = -1L;
        this.LIZLLL = -1L;
        this.LJFF = -1L;
        this.LJII = -1L;
        this.LJI = 0L;
        this.LJ = false;
        this.LJIILLIIL = 0L;
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIIIZZ() {
        IRoomModuleService iRoomModuleService;
        IAppBehaviorLogManager appBehaviorLogManager;
        boolean miniAppActivityState;
        if (this.LJ) {
            this.LJFF = SystemClock.elapsedRealtime();
        }
        C789810Uro c789810Uro = this.LJIILL;
        if (c789810Uro != null) {
            IMiddlewareLiveMiniAppService iMiddlewareLiveMiniAppService = (IMiddlewareLiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
            if (iMiddlewareLiveMiniAppService != null) {
                miniAppActivityState = iMiddlewareLiveMiniAppService.getMiniAppActivityState();
            } else {
                miniAppActivityState = false;
            }
            c789810Uro.LIZLLL = miniAppActivityState;
            IOpenPlatformMgAudienceService iOpenPlatformMgAudienceService = (IOpenPlatformMgAudienceService) ServiceManager.getService(IOpenPlatformMgAudienceService.class);
            if (iOpenPlatformMgAudienceService != null) {
                iOpenPlatformMgAudienceService.notifyRoomOnBackground(true);
            }
        }
        if (LIVE_SESSION_LOG2.INSTANCE.getValue().booleanValue() && ServiceManager.getService(IRoomModuleService.class) != null && (iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)) != null && (appBehaviorLogManager = iRoomModuleService.getAppBehaviorLogManager()) != null) {
            appBehaviorLogManager.notifyPauseOrResumeDuration(true, 0L);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIIZ() {
        long j;
        IRoomModuleService iRoomModuleService;
        IAppBehaviorLogManager appBehaviorLogManager;
        IOpenPlatformMgAudienceService iOpenPlatformMgAudienceService;
        C789810Uro c789810Uro;
        C789810Uro c789810Uro2;
        Boolean value = C921060Zy1.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue() && (c789810Uro2 = this.LJIILL) != null && c789810Uro2.LIZLLL) {
            if (c789810Uro2.LIZJ > 0) {
                c789810Uro2.LIZIZ += SystemClock.elapsedRealtime() - c789810Uro2.LIZJ;
            }
            j = c789810Uro2.LIZIZ;
            c789810Uro2.LIZIZ();
            this.LJIILLIIL += j;
        } else {
            this.LJIILLIIL += SystemClock.elapsedRealtime() - this.LIZ.LJIIJ;
            j = -1;
        }
        if (C635550Opa.LIZ() && (c789810Uro = this.LJIILL) != null) {
            c789810Uro.LIZJ(false, true);
        }
        if (this.LJFF > 0) {
            this.LJI += SystemClock.elapsedRealtime() - this.LJFF;
        }
        if (this.LJIILL != null && (iOpenPlatformMgAudienceService = (IOpenPlatformMgAudienceService) ServiceManager.getService(IOpenPlatformMgAudienceService.class)) != null) {
            iOpenPlatformMgAudienceService.notifyRoomOnBackground(false);
        }
        this.LIZ.LJIIJ = -1L;
        this.LJFF = -1L;
        if (LIVE_SESSION_LOG2.INSTANCE.getValue().booleanValue() && (iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)) != null && (appBehaviorLogManager = iRoomModuleService.getAppBehaviorLogManager()) != null) {
            appBehaviorLogManager.notifyPauseOrResumeDuration(false, j);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIJ() {
        Long lValueOf;
        this.LJII = SystemClock.elapsedRealtime();
        C920930Zxo c920930Zxo = this.LIZ;
        if (c920930Zxo.LJIIIIZZ && this.LJ) {
            this.LJFF = c920930Zxo.LJIIIZ;
        }
        Long lValueOf2 = Long.valueOf(this.LIZIZ.LJIIL);
        String strLIZJ = LIZJ();
        String enterMethod = this.LIZIZ.LJFF.getEnterMethod();
        String str = "";
        if (enterMethod == null) {
            enterMethod = "";
        }
        String requestId = this.LIZIZ.LJFF.getRequestId();
        if (requestId != null) {
            str = requestId;
        }
        LIZIZ();
        if (LiveRoomDurationRetrieveLogger.LIZLLL() && lValueOf2 != null) {
            lValueOf2.longValue();
            LiveRoomDurationRetrieveLogger.LIZJ().remove(lValueOf2);
            if (LiveRoomDurationRetrieveLogger.LIZJ().size() >= 5) {
                Collection collectionValues = LiveRoomDurationRetrieveLogger.LIZJ().values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionValues) {
                    if (((C920980Zxt) obj).LJ == 0) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                Object next = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        long j = ((C920980Zxt) next).LJII;
                        do {
                            Object next2 = it.next();
                            long j2 = ((C920980Zxt) next2).LJII;
                            if (j > j2) {
                                next = next2;
                                j = j2;
                            }
                        } while (it.hasNext());
                    }
                }
                C920980Zxt c920980Zxt = (C920980Zxt) next;
                if (c920980Zxt != null && (lValueOf = Long.valueOf(c920980Zxt.LIZ)) != null) {
                    lValueOf.longValue();
                    LiveRoomDurationRetrieveLogger.LIZJ().remove(lValueOf);
                }
            }
            ConcurrentHashMap concurrentHashMapLIZJ = LiveRoomDurationRetrieveLogger.LIZJ();
            C920980Zxt c920980Zxt2 = new C920980Zxt(lValueOf2.longValue(), strLIZJ, enterMethod);
            c920980Zxt2.LIZLLL = str;
            c920980Zxt2.LJII = SystemClock.elapsedRealtime();
            concurrentHashMapLIZJ.put(lValueOf2, c920980Zxt2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordLogRoomStart ");
            sb.append(lValueOf2);
            sb.append(", roomRetrieveMap.size:");
            sb.append(LiveRoomDurationRetrieveLogger.LIZJ().size());
            LiveRoomDurationRetrieveLogger.LJI(StringBuilderCache.release(sb));
        }
    }

    public final long LJIILIIL(long j) {
        long j2 = this.LJIIIIZZ;
        if (j2 <= 0) {
            return -1L;
        }
        long j3 = this.LIZLLL;
        if (j3 > 0) {
            return Math.max(j2, j3);
        }
        if (j <= 0) {
            return j;
        }
        return Math.max(j2, j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C920920Zxn(C920930Zxo liveRoomLoggerV2, RoomSession session) {
        super(liveRoomLoggerV2, session);
        Intrinsics.checkNotNullParameter(liveRoomLoggerV2, "liveRoomLoggerV2");
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZLLL = -1L;
        this.LJFF = -1L;
        this.LJII = -1L;
        this.LJIIIIZZ = -1L;
        this.LJIIJ = true;
        this.LJIIL = -1;
        WeakReference weakReference = new WeakReference(this.LIZIZ.LJLLILLLL);
        Boolean value = C921060Zy1.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue() || C635550Opa.LIZ() || LIVE_SESSION_LOG.INSTANCE.getValue().booleanValue() || LIVE_SESSION_LOG2.INSTANCE.getValue().booleanValue()) {
            C789810Uro c789810Uro = new C789810Uro();
            this.LJIILL = c789810Uro;
            if (C635550Opa.LIZ() && weakReference.get() != null) {
                MutableLiveData<Boolean> mutableLiveData = c789810Uro.LJII;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) weakReference.get();
                Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData.observe(lifecycleOwner, new AObjectS78S0200000_22(c789810Uro, this, 1));
                MutableLiveData<Boolean> mutableLiveData2 = c789810Uro.LJIIIIZZ;
                LifecycleOwner lifecycleOwner2 = (LifecycleOwner) weakReference.get();
                Intrinsics.checkNotNull(lifecycleOwner2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData2.observe(lifecycleOwner2, new AObjectS160S0100000_22(this, 36));
            }
            c789810Uro.LJIIIZ.observeForever(this.LIZ.LJIILIIL.LJ);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJFF(boolean z, boolean z2, boolean z3) {
        RoomContext roomContextLIZLLL;
        RoomContext roomContextLIZLLL2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (z && this.LJIIIIZZ == -1) {
            this.LJIIIIZZ = SystemClock.elapsedRealtime();
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                iPerformanceManager.onFirstFrameReady(this.LIZIZ.LJIIL, String.valueOf(System.currentTimeMillis()));
            }
        }
        if (z2 && C07NN.LIZLLL(this.LIZIZ.LJI).Ag()) {
            this.LJIILIIL = true;
        }
        C920930Zxo c920930Zxo = this.LIZ;
        if (c920930Zxo.LJII && c920930Zxo.LJI && !z3) {
            long jLJIILIIL = LJIILIIL(c920930Zxo.LJIIIZ);
            if (jLJIILIIL > 0) {
                C04YG c04yg = RoomContext.R9;
                if (C04YG.LIZLLL(c04yg, this.LIZIZ.LJI, 0L, 2) != null && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.LIZIZ.LJI, 0L, 2)) != null && roomContextLIZLLL.o6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[191]) != null && (roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.LIZIZ.LJI, 0L, 2)) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL2.o6.LIZ(roomContextLIZLLL2, MiddlewareRoomContext.z8[191])) != null) {
                    interfaceC1162304Zu.setValue(Long.valueOf(jLJIILIIL));
                }
            }
        }
    }
}
