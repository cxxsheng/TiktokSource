package com.bytedance.android.livesdk.chatroom.room.engine;

import X.AbstractC904960ZVj;
import X.AbstractC919760Zvv;
import X.C0ZVM;
import X.C1144204Sv;
import X.C915070ZoM;
import X.C919460ZvR;
import X.C919470ZvS;
import X.C919520ZvX;
import X.C919530ZvY;
import X.C919540ZvZ;
import X.C919600Zvf;
import X.C919680Zvn;
import X.C919700Zvp;
import X.C919710Zvq;
import X.C919730Zvs;
import X.C919770Zvw;
import X.C919780Zvx;
import X.InterfaceC1139504Ra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.room.ILivePlatformPlayerRoomService;
import com.bytedance.android.live.platformplayer.room.IPullStreamTask;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.core.task.EnterRoomTaskV1;
import com.bytedance.android.livesdk.config.LIVE_ROOM_ENTER_LOG;
import com.bytedance.android.livesdk.room.RoomHookMethodMonitor;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RoomEngine implements IRoomEngine {
    public final List<InterfaceC1139504Ra> interceptors;
    public final RoomEngine$lifecycleObserver$1 lifecycleObserver;
    public final RoomHookMethodMonitor mCostMonitor;
    public final List<IRoomLifecycleObserver> observers;
    public final C919780Zvx roomALogHelper;
    public final AbstractC904960ZVj session;
    public final C919770Zvw taskGraph;

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public List<InterfaceC1139504Ra> getEndRoomInterceptorsV2() {
        return this.interceptors;
    }

    public final AbstractC904960ZVj getSession() {
        return this.session;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void destroyV2() {
        this.taskGraph.LIZJ = true;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public ILivePlatformPlayer roomPlayerContext() {
        return getRoomPlayerContext();
    }

    private final ILivePlatformPlayer getRoomPlayerContext() {
        AbstractC904960ZVj abstractC904960ZVj = this.session;
        return LivePlatformPlayerManager.findRoomPlayer(abstractC904960ZVj.LJIIL, abstractC904960ZVj.LJJLIIIIJ);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void enterRoomV2() {
        this.taskGraph.LIZ(C919600Zvf.class, MapsKt__MapsKt.emptyMap());
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void preBackend() {
        this.taskGraph.LIZ(C919530ZvY.class, MapsKt__MapsKt.emptyMap());
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void preEnterRoomV2() {
        this.taskGraph.LIZ(C915070ZoM.class, MapsKt__MapsKt.emptyMap());
    }

    public void preFetchRoomInfoV2() {
        this.taskGraph.LIZ(C919710Zvq.class, MapsKt__MapsKt.emptyMap());
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void preLoadV2() {
        ALogger.d("rtm_preload", "before start PreloadTask");
        this.taskGraph.LIZ(C0ZVM.class, MapsKt__MapsKt.emptyMap());
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void orientationChangeV2(int i) {
        this.lifecycleObserver.onOrientationChangeV2(i);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void addEndRoomInterceptorV2(InterfaceC1139504Ra interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.interceptors.add(interceptor);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void addLifecycleObserverV2(IRoomLifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.observers.add(observer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addTaskV2(AbstractC919760Zvv task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C919770Zvw c919770Zvw = this.taskGraph;
        c919770Zvw.getClass();
        AbstractC919760Zvv abstractC919760Zvv = new AbstractC919760Zvv[]{task}[0];
        c919770Zvw.LIZIZ.put(abstractC919760Zvv.getClass(), abstractC919760Zvv);
        abstractC919760Zvv.a = c919770Zvw;
    }

    public void endRoomV2(RoomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.taskGraph.LIZ(C919460ZvR.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key_error", error)));
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void innerPreloadV2(boolean z) {
        this.taskGraph.LIZ(C919730Zvs.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isFast", Boolean.valueOf(z))));
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void endRoomV2(EndReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason instanceof EndReason.PREVIEW_LIVE_MIX_SCROLL) {
            C919770Zvw c919770Zvw = this.taskGraph;
            RoomError roomError = new RoomError(-1);
            roomError.LJ = reason;
            c919770Zvw.LIZ(C919470ZvS.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key_error", roomError)));
            return;
        }
        C919770Zvw c919770Zvw2 = this.taskGraph;
        RoomError roomError2 = new RoomError(-1);
        roomError2.LJ = reason;
        c919770Zvw2.LIZ(C919460ZvR.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key_error", roomError2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoomEngine(final AbstractC904960ZVj session) {
        C919780Zvx c919780Zvx;
        ILivePlatformPlayerRoomService iLivePlatformPlayerRoomServiceCreatePlatformPlayerRoomService;
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
        if (LIVE_ROOM_ENTER_LOG.INSTANCE.getValue().booleanValue()) {
            c919780Zvx = new C919780Zvx(session.LJJIIZI);
        } else {
            c919780Zvx = null;
        }
        this.roomALogHelper = c919780Zvx;
        C919770Zvw c919770Zvw = new C919770Zvw(c919780Zvx);
        this.taskGraph = c919770Zvw;
        this.observers = new ArrayList();
        this.interceptors = new ArrayList();
        this.mCostMonitor = new RoomHookMethodMonitor();
        final RoomEngine$lifecycleObserver$1 roomEngine$lifecycleObserver$1 = new RoomEngine$lifecycleObserver$1(this);
        this.lifecycleObserver = roomEngine$lifecycleObserver$1;
        int i = 0;
        AbstractC919760Zvv[] abstractC919760ZvvArr = {new C919600Zvf(session, roomEngine$lifecycleObserver$1), new C919680Zvn(session), new EnterRoomTaskV1(session, roomEngine$lifecycleObserver$1), new C919460ZvR(this, session, roomEngine$lifecycleObserver$1), new C919700Zvp(session), new C919710Zvq(session), new C915070ZoM(session), new C919730Zvs(session), new C919460ZvR(this, session, roomEngine$lifecycleObserver$1) { // from class: X.0ZvS
            public final IRoomEngine o;
            public final IRoomLifecycleObserver p;

            @Override // X.C919460ZvR, X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
            public final String getSpm() {
                return "SplitEndRoomTask";
            }

            public final void LJIILJJIL(C1139604Rb c1139604Rb) {
                if (!Intrinsics.areEqual(c1139604Rb.LIZJ, EndReason.FINAL_CLEANUP.INSTANCE) || !LJI()) {
                    RoomError roomError = c1139604Rb.LIZLLL;
                    if (roomError == null) {
                        roomError = null;
                    }
                    LJIIIIZZ(roomError, c1139604Rb.LIZJ, this.n);
                }
            }

            public final void LJIILIIL(C1139604Rb c1139604Rb) {
                String string;
                EndReason endReason = c1139604Rb.LIZJ;
                RoomError roomError = c1139604Rb.LIZLLL;
                if (roomError == null || (string = roomError.LIZLLL) == null || string.length() <= 0) {
                    string = LJFF().getString(R.string.__res_0x7f11a110);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                LIZLLL(endReason, string);
            }

            @Override // X.C919460ZvR, X.InterfaceC1139504Ra
            public final void Yc(C1139604Rb chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                EndReason endReason = chain.LIZJ;
                if (endReason instanceof EndReason.PREVIEW_LIVE_MIX_SCROLL) {
                    LIZIZ();
                    String type = ((EndReason.PREVIEW_LIVE_MIX_SCROLL) endReason).getType();
                    int iHashCode = type.hashCode();
                    if (iHashCode != -786553476) {
                        if (iHashCode != -611330588) {
                            if (iHashCode == -611051704 && type.equals("previewLiveMixScrollPART")) {
                                LJIILIIL(chain);
                                return;
                            }
                        } else if (type.equals("previewLiveMixScrollFULL")) {
                            LJIILIIL(chain);
                            LJIILJJIL(chain);
                            LJ(chain.LIZJ);
                            return;
                        }
                    } else if (type.equals("previewLiveMixScrollCONTINUE")) {
                        LJIILJJIL(chain);
                        LJ(chain.LIZJ);
                        return;
                    }
                    LJIILIIL(chain);
                    LJIILJJIL(chain);
                    LJ(chain.LIZJ);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, session, roomEngine$lifecycleObserver$1);
                Intrinsics.checkNotNullParameter(this, "engine");
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(roomEngine$lifecycleObserver$1, "lifecycleObserver");
                this.o = this;
                this.p = roomEngine$lifecycleObserver$1;
            }
        }, new AbstractC919760Zvv(session) { // from class: X.0ZVM
            public final AbstractC904960ZVj b;

            @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
            public final String getSpm() {
                return "PreloadTask";
            }

            {
                Intrinsics.checkNotNullParameter(session, "session");
                this.b = session;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0243 A[PHI: r0
              0x0243: PHI (r0v104 java.lang.String) = (r0v103 java.lang.String), (r0v109 java.lang.String) binds: [B:101:0x024f, B:95:0x0240] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC919760Zvv
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.util.Map<java.lang.String, ? extends java.lang.Object> r16) {
                /*
                    Method dump skipped, instructions count: 751
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0ZVM.LIZ(java.util.Map):void");
            }
        }, new C919540ZvZ(session), new AbstractC919760Zvv(session) { // from class: X.0ZvY
            public final AbstractC904960ZVj b;

            {
                Intrinsics.checkNotNullParameter(session, "session");
                this.b = session;
            }

            @Override // X.AbstractC919760Zvv
            public final void LIZ(Map<String, ? extends Object> extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
                AbstractC919550Zva abstractC919550Zva = this.b.LJIJJ;
                if (abstractC919550Zva != null) {
                    abstractC919550Zva.LJ();
                }
                AbstractC904960ZVj abstractC904960ZVj = this.b;
                abstractC904960ZVj.LJIJJ = null;
                abstractC904960ZVj.LJIJJ = new C921380ZyX(abstractC904960ZVj.LJIIL, abstractC904960ZVj.LJFF);
                AbstractC919550Zva abstractC919550Zva2 = this.b.LJIJJ;
                if (abstractC919550Zva2 != null) {
                    abstractC919550Zva2.LIZLLL();
                }
            }
        }};
        do {
            AbstractC919760Zvv abstractC919760Zvv = abstractC919760ZvvArr[i];
            c919770Zvw.LIZIZ.put(abstractC919760Zvv.getClass(), abstractC919760Zvv);
            abstractC919760Zvv.a = c919770Zvw;
            i++;
        } while (i < 12);
        ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
        if (iLivePlatformPlayerService != null && (iLivePlatformPlayerRoomServiceCreatePlatformPlayerRoomService = iLivePlatformPlayerService.createPlatformPlayerRoomService()) != null) {
            IPullStreamTask task = iLivePlatformPlayerRoomServiceCreatePlatformPlayerRoomService.createPullStreamTask(session);
            Intrinsics.checkNotNullParameter(task, "task");
            c919770Zvw.LIZIZ.put(IPullStreamTask.class, task);
        }
        C919520ZvX c919520ZvX = C919520ZvX.a;
        Iterator<Function2<IRoomEngine, AbstractC904960ZVj, Unit>> it = C919520ZvX.b.iterator();
        while (it.hasNext()) {
            it.next().invoke(this, session);
        }
        addLifecycleObserverV2(new C1144204Sv(this, this.session));
        C919780Zvx c919780Zvx2 = this.roomALogHelper;
        if (c919780Zvx2 != null) {
            addLifecycleObserverV2(c919780Zvx2);
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void addLifecycleObserverV2(IRoomLifecycleObserver observer, int i) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.observers.add(i, observer);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void prePullStreamV2(String triggerType, boolean z) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        this.taskGraph.LIZ(IPullStreamTask.class, MapsKt__MapsKt.mapOf(TuplesKt.to("key_pre_pull", Boolean.TRUE), TuplesKt.to("key_need_set_as_current_player", Boolean.valueOf(z)), TuplesKt.to("trigger_type", triggerType)));
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void startPullStreamV2(String triggerType, boolean z) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        this.taskGraph.LIZ(IPullStreamTask.class, MapsKt__MapsKt.mapOf(TuplesKt.to("key_pull_in_background", Boolean.valueOf(z)), TuplesKt.to("trigger_type", triggerType)));
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void endRoomV2(EndReason reason, String key, String source) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(source, "source");
        C919770Zvw c919770Zvw = this.taskGraph;
        RoomError roomError = new RoomError(-1);
        roomError.LJ = reason;
        c919770Zvw.LIZ(C919460ZvR.class, MapsKt__MapsKt.mapOf(TuplesKt.to("key_error", roomError), TuplesKt.to(key, source)));
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngine
    public void endRoomV2(RoomError error, String key, String source) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(source, "source");
        this.taskGraph.LIZ(C919460ZvR.class, MapsKt__MapsKt.mapOf(TuplesKt.to("key_error", error), TuplesKt.to(key, source)));
    }
}
