package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.stats;

import X.C04YE;
import X.C274780Aj3;
import X.C944720aaB;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1617040s4Z;
import X.InterfaceC1631180sRN;
import X.InterfaceC918970Zue;
import Y.AConsumerS90S0100000_2;
import android.os.SystemClock;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.LIVE_TOOLBAR_LOAD_TIME_STATS_MODE;
import com.bytedance.android.livesdk.config.LIVE_TOOLBAR_LOAD_TIME_STATS_SAMPLING;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONException;

/* loaded from: classes34.dex */
public final class ToolbarLoadTimeStatsVM extends ViewModel implements InterfaceC1617040s4Z {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f6383m = 0;
    public long a = -1;
    public long b = -1;
    public long c = -1;
    public long d = -1;
    public long e = -1;
    public long f = -1;
    public long g = -1;
    public long h = -1;
    public long i = -1;
    public final ArrayList<String> j = new ArrayList<>();
    public final HashMap<Integer, Long> k = new HashMap<>();
    public final HashMap<Integer, Long> l = new HashMap<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.j.clear();
    }

    /* loaded from: classes23.dex */
    public static final class Companion {
        @JvmStatic
        public static int LIZJ() {
            Integer value = LIVE_TOOLBAR_LOAD_TIME_STATS_MODE.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value.intValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0032 A[PHI: r4
          0x0032: PHI (r4v1 com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext) = 
          (r4v0 com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext)
          (r4v3 com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext)
         binds: [B:12:0x0022, B:14:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static X.InterfaceC1617040s4Z LIZIZ(com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r4) {
            /*
                if (r4 == 0) goto L1b
                X.06eo r0 = r4.isAnchor()
                if (r0 == 0) goto L1b
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r1 = r0.booleanValue()
                r0 = 1
                if (r1 != r0) goto L1b
            L15:
                X.04YD r0 = new X.04YD
                r0.<init>()
                return r0
            L1b:
                int r0 = LIZJ()
                if (r0 <= 0) goto L15
                r1 = 0
                if (r4 != 0) goto L32
                X.04YF r4 = com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext.y8
                r2 = 0
                r0 = 0
                r4.getClass()
                com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r4 = X.C04YF.LIZ(r2, r0)
                if (r4 == 0) goto L3e
            L32:
                X.06ep r0 = r4.cn1()
                if (r0 == 0) goto L3e
                java.lang.Object r1 = r0.getValue()
                androidx.lifecycle.ViewModel r1 = (androidx.lifecycle.ViewModel) r1
            L3e:
                boolean r0 = r1 instanceof X.InterfaceC1617040s4Z
                if (r0 == 0) goto L47
                X.0s4Z r1 = (X.InterfaceC1617040s4Z) r1
                if (r1 == 0) goto L47
                return r1
            L47:
                X.04YD r0 = new X.04YD
                r0.<init>()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.stats.ToolbarLoadTimeStatsVM.Companion.LIZIZ(com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext):X.0s4Z");
        }

        @JvmStatic
        public static void LIZ(InterfaceC1631180sRN dispose, MiddlewareRoomContext middlewareRoomContext, C04YE action) {
            Intrinsics.checkNotNullParameter(dispose, "dispose");
            Intrinsics.checkNotNullParameter(action, "action");
            if (middlewareRoomContext == null) {
                return;
            }
            Room value = middlewareRoomContext.Rl1().getValue();
            if (value != null) {
                action.accept(value);
            } else {
                ((InterfaceC918970Zue) middlewareRoomContext.Rl1().onValueChanged().as(dispose)).LIZ(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(action, (C04YE<Room>) 94), 59));
            }
        }
    }

    @Override // X.InterfaceC1617040s4Z
    public final boolean iD0() {
        InterfaceC1162704Zy<IRoom> interactionDataPrepared;
        InterfaceC1591810rPs roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L);
        if (roomDataContext != null && (interactionDataPrepared = roomDataContext.getInteractionDataPrepared()) != null && interactionDataPrepared.getValue() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1617040s4Z
    public final void recordStatus(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.j.add(status);
    }

    @Override // X.InterfaceC1617040s4Z
    public final void YI0(int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.k.put(Integer.valueOf(i), Long.valueOf(jUptimeMillis));
    }

    @Override // X.InterfaceC1617040s4Z
    public final void cL0(int i) {
        Long l = this.k.get(Integer.valueOf(i));
        if (l != null) {
            long jLongValue = l.longValue();
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.l.put(Integer.valueOf(i), Long.valueOf(jUptimeMillis - jLongValue));
            Oz0("toolbar_all_load_end");
        }
    }

    @Override // X.InterfaceC1617040s4Z
    public final void Oz0(String tag) {
        String str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        long jUptimeMillis = SystemClock.uptimeMillis();
        switch (tag.hashCode()) {
            case -1740411043:
                if (!tag.equals("toolbar_pre_show")) {
                    return;
                }
                this.a = jUptimeMillis;
                recordStatus("PreShowToolbar");
                return;
            case -1350265757:
                if (!tag.equals("toolbar_add_view_end")) {
                    return;
                }
                this.e = jUptimeMillis;
                return;
            case -1067717132:
                tag.equals("room_init");
                return;
            case -120942504:
                if (!tag.equals("pre_enter_end")) {
                    return;
                }
                this.b = jUptimeMillis;
                recordStatus("PreEnterSplit");
                return;
            case 415562035:
                if (!tag.equals("toolbar_true_load")) {
                    return;
                }
                this.f = jUptimeMillis;
                ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
                if (iLiveUxTracer == null) {
                    return;
                }
                long timeStamp = iLiveUxTracer.getTimeStamp("enter_room", "start");
                if (timeStamp <= 0) {
                    return;
                }
                MiddlewareLiveLogger.inst().sendLog("ttlive_toolbar_time_stats_log", MapsKt__MapsKt.mapOf(TuplesKt.to("room_init", String.valueOf(timeStamp)), TuplesKt.to("toolbar_true_load", String.valueOf(jUptimeMillis))), Room.class, C274780Aj3.class);
                return;
            case 531641636:
                if (!tag.equals("toolbar_all_load_end")) {
                    return;
                }
                this.h = jUptimeMillis;
                return;
            case 790362256:
                if (!tag.equals("room_enter_end")) {
                    return;
                }
                this.c = jUptimeMillis;
                return;
            case 903797804:
                str = "start_part_show";
                break;
            case 1031866110:
                if (!tag.equals("toolbar_more_on_draw")) {
                    return;
                }
                this.i = jUptimeMillis;
                return;
            case 1371368827:
                if (!tag.equals("toolbar_sync_end")) {
                    return;
                }
                this.g = jUptimeMillis;
                return;
            case 1564273310:
                if (!tag.equals("toolbar_start")) {
                    return;
                }
                this.d = jUptimeMillis;
                return;
            case 2136552611:
                str = "room_p1_load_start";
                break;
            default:
                return;
        }
        tag.equals(str);
    }

    @Override // X.InterfaceC1617040s4Z
    public final void Ti0(boolean z) throws JSONException {
        String str;
        String str2;
        Object obj;
        if (Random.Default.nextInt(0, 100000) <= LIVE_TOOLBAR_LOAD_TIME_STATS_SAMPLING.INSTANCE.getValue().intValue()) {
            C944720aaB c944720aaB = new C944720aaB("ttlive_toolbar_load_time_stats", LiveTracingMonitor.EventModule.common);
            c944720aaB.LJIILIIL(0);
            long j = this.c;
            long j2 = this.a;
            if (j2 != -1) {
                c944720aaB.LJI(j2 - j, "ToolbarPreShowCost");
                c944720aaB.LJ("ToolbarPreShow", ProfileManager.VERSION);
            } else {
                c944720aaB.LJ("ToolbarPreShow", "0");
            }
            long j3 = this.b;
            if (j3 != -1) {
                c944720aaB.LJI(j3 - j, "PreEnterUsingTime");
                c944720aaB.LJ("PreEnter", ProfileManager.VERSION);
            } else {
                c944720aaB.LJ("PreEnter", "0");
            }
            long j4 = this.d;
            long j5 = j4 - j;
            long j6 = this.e - j4;
            long j7 = this.f;
            long j8 = j7 - j;
            long j9 = this.i - j;
            long j10 = this.g - j7;
            long j11 = this.h - j7;
            String str3 = "PartShow";
            if (!this.j.contains("PartShow")) {
                str3 = "DirectShow";
                if (!this.j.contains("DirectShow")) {
                    str3 = "UnKnown";
                }
            }
            c944720aaB.LJI(j5, "ToolbarStartCost");
            c944720aaB.LJI(j6, "ToolbarAddViewEndCost");
            c944720aaB.LJI(j8, "ToolbarLoadAfterEnterEndCost");
            c944720aaB.LJI(j9, "ToolbarMoreOnDrawCost");
            c944720aaB.LJI(j10, "ToolbarSyncEndCost");
            c944720aaB.LJI(j11, "ToolbarAllEndCost");
            if (!this.j.contains("EnterFinishWhenLoad")) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            c944720aaB.LJ("EnterEndWhenLoad", str);
            c944720aaB.LJ("ShowType", str3);
            if (!z) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c944720aaB.LJ("IsAnchor", str2);
            c944720aaB.LJ("StatsMode", String.valueOf(Companion.LIZJ()));
            c944720aaB.LIZ().LIZ();
            for (Map.Entry<Integer, Long> entry : this.l.entrySet()) {
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("id", String.valueOf(entry.getKey().intValue()));
                pairArr[1] = TuplesKt.to("cost", String.valueOf(entry.getValue().longValue()));
                if (!z) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                pairArr[2] = TuplesKt.to("isAnchor", obj);
                MiddlewareLiveLogger.inst().sendLog("ttlive_toolbar_component_load_time_stats", MapsKt__MapsKt.mapOf(pairArr), Room.class, C274780Aj3.class);
            }
        }
    }
}
