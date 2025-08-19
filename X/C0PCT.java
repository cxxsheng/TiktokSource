package X;

import Y.AConsumerS102S0100000_15;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.LIVE_REPORT_EXIT_WHEN_CRASH;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PCT, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PCT implements IRoomLifecycleObserver {
    public static final /* synthetic */ int f = 0;
    public final AbstractC904960ZVj b;
    public C659720PnT d;
    public C0PCY e;
    public final String a = "audience";
    public final CompositeDisposable c = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomCrashObserver";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(":room prepare");
        ALogger.i("LiveCrashTagRecorder", StringBuilderCache.release(sb));
        C636870Ori.LIZLLL(hashCode());
        C636870Ori.LIZJ(hashCode(), MapsKt__MapsKt.mapOf(TuplesKt.to("live_sdk_entered", "false"), TuplesKt.to("live_room_source", this.a)));
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public C0PCT(AbstractC904960ZVj abstractC904960ZVj) {
        this.b = abstractC904960ZVj;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [X.0PnT, com.bytedance.crash.ICrashCallback] */
    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        long roomId;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable;
        InterfaceC312270C5u value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe2;
        CompositeDisposable compositeDisposable2;
        C0CCE value2;
        BehaviorSubject behaviorSubjectLJJIIJ2;
        Disposable disposableSubscribe3;
        CompositeDisposable compositeDisposable3;
        int currentScene;
        AbstractC904960ZVj abstractC904960ZVj;
        Context context;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        Room room2 = (Room) ModelXCastToKt.toModel(room);
        if (new SSettingKey<C0PCV>() { // from class: X.0PCU
            {
                new C0PCV();
                new C0PCV();
            }
        }.getValue().LIZ() && room2 != null && (abstractC904960ZVj = this.b) != null && (context = abstractC904960ZVj.LIZ) != null) {
            ALogger.i("LiveCrashTagRecorder", "LiveRoomCrashRecover create");
            if (context instanceof Activity) {
                C0PCY c0pcy = new C0PCY((Activity) context, this.b);
                ALogger.i("LiveCrashTagRecorder", "LiveRoomCrashRecover enter room");
                c0pcy.LIZLLL = String.valueOf(room2.getId());
                c0pcy.LJ = System.currentTimeMillis();
                this.e = c0pcy;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(":room enter");
        ALogger.i("LiveCrashTagRecorder", StringBuilderCache.release(sb));
        Map mapLIZIZ = C927540a8T.LIZIZ(room2);
        mapLIZIZ.put("live_sdk_entered", "true");
        C636870Ori.LIZJ(hashCode(), mapLIZIZ);
        C04YF c04yf = MiddlewareRoomContext.y8;
        if (room2 != null) {
            roomId = room2.getRoomId();
        } else {
            roomId = 0;
        }
        c04yf.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(roomId, null);
        try {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (currentScene = iInteractService.getCurrentScene()) >= 0) {
                C636870Ori.LIZIZ(hashCode(), "live_room_scene", String.valueOf(currentScene));
            }
            if (middlewareRoomContextLIZ != null) {
                InterfaceC1702406ep<C0CCE> interfaceC1702406epHn1 = middlewareRoomContextLIZ.hn1();
                if (interfaceC1702406epHn1 != null && (value2 = interfaceC1702406epHn1.getValue()) != null && (behaviorSubjectLJJIIJ2 = value2.LJJIIJ()) != null && (disposableSubscribe3 = behaviorSubjectLJJIIJ2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 392), 171))) != null && (compositeDisposable3 = this.c) != null) {
                    compositeDisposable3.add(disposableSubscribe3);
                }
                InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn1 = middlewareRoomContextLIZ.in1();
                if (interfaceC1702406epIn1 != null && (value = interfaceC1702406epIn1.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe2 = behaviorSubjectLJJIIJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 393), 171))) != null && (compositeDisposable2 = this.c) != null) {
                    compositeDisposable2.add(disposableSubscribe2);
                }
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHn1 = middlewareRoomContextLIZ.Hn1();
                if (interfaceC1162204ZtHn1 != null && (observableOnValueChanged = interfaceC1162204ZtHn1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 394), 171))) != null && (compositeDisposable = this.c) != null) {
                    compositeDisposable.add(disposableSubscribe);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.liv278", "molivsce", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveCrashTagRecorder", "monitor live scene error:" + e);
        }
        LIVE_REPORT_EXIT_WHEN_CRASH live_report_exit_when_crash = LIVE_REPORT_EXIT_WHEN_CRASH.INSTANCE;
        if (live_report_exit_when_crash.getValue().booleanValue() && live_report_exit_when_crash.getValue().booleanValue()) {
            final WeakReference weakReference = new WeakReference(this.b);
            ?? r1 = new ICrashCallback() { // from class: X.0PnT
                /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x0189  */
                @Override // com.bytedance.crash.ICrashCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onCrash(com.bytedance.crash.CrashType r12, java.lang.String r13, java.lang.Thread r14) {
                    /*
                        Method dump skipped, instructions count: 425
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C659720PnT.onCrash(com.bytedance.crash.CrashType, java.lang.String, java.lang.Thread):void");
                }
            };
            this.d = r1;
            Npth.registerCrashCallback(r1, CrashType.ALL);
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        try {
            C0PCY c0pcy = this.e;
            if (c0pcy != null) {
                ALogger.i("LiveCrashTagRecorder", "LiveRoomCrashRecover exit room");
                c0pcy.LIZLLL = "";
            }
            this.e = null;
            ALogger.i("LiveCrashTagRecorder", hashCode() + ":room exit");
            C659720PnT c659720PnT = this.d;
            if (c659720PnT != null) {
                Npth.unregisterCrashCallback(c659720PnT, CrashType.ALL);
                this.d = null;
            }
            CompositeDisposable compositeDisposable = this.c;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
            C636870Ori.LIZ(hashCode());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.liv278", "exi", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveCrashTagRecorder", "exit room error:" + e);
        }
    }
}
