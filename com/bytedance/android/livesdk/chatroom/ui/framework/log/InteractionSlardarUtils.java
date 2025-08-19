package com.bytedance.android.livesdk.chatroom.ui.framework.log;

import X.C1556405wN;
import X.C274780Aj3;
import X.C944720aaB;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class InteractionSlardarUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INTERACTION_LOAD_ERROR' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Event {
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event INTERACTION_CORE_PROCESS_COST;
        public static final Event INTERACTION_CORE_WIDGET_COST;
        public static final Event INTERACTION_LOAD_ERROR;
        public final LiveTracingMonitor.EventModule eventModule;
        public final String eventName;
        public final boolean extraALog;
        public final boolean reportInLocalTest;

        public Event() {
            throw null;
        }

        public final LiveTracingMonitor.EventModule getEventModule() {
            return this.eventModule;
        }

        public final String getEventName() {
            return this.eventName;
        }

        public final boolean getExtraALog() {
            return this.extraALog;
        }

        public final boolean getReportInLocalTest() {
            return this.reportInLocalTest;
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        static {
            LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.INTERACTION;
            Event event = new Event("INTERACTION_LOAD_ERROR", 0, "ttlive_interaction_load_error", eventModule, true, false, 8, null);
            INTERACTION_LOAD_ERROR = event;
            Event event2 = new Event("INTERACTION_CORE_PROCESS_COST", 1, "ttlive_interaction_core_process_cost", eventModule, true, false, 8, null);
            INTERACTION_CORE_PROCESS_COST = event2;
            Event event3 = new Event("INTERACTION_CORE_WIDGET_COST", 2, "ttlive_interaction_core_widget_cost", eventModule, true, false, 8, null);
            INTERACTION_CORE_WIDGET_COST = event3;
            $VALUES = new Event[]{event, event2, event3};
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public Event(String str, int i, String str2, LiveTracingMonitor.EventModule eventModule, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            z = (i2 & 4) != 0 ? true : z;
            z2 = (i2 & 8) != 0 ? true : z2;
            this.eventName = str2;
            this.eventModule = eventModule;
            this.extraALog = z;
            this.reportInLocalTest = z2;
        }
    }

    public static C944720aaB LIZIZ(Event event) {
        C944720aaB c944720aaB = new C944720aaB(event.getEventName(), event.getEventModule());
        c944720aaB.LJFF = event.getExtraALog();
        c944720aaB.LJI = event.getReportInLocalTest();
        return c944720aaB;
    }

    public static void LIZ(C944720aaB c944720aaB, C1556405wN c1556405wN) {
        String str;
        String str2;
        Object userId;
        if (!c1556405wN.LIZIZ) {
            str = "anchor";
        } else {
            str = "audience";
        }
        c944720aaB.LJ("interaction_type", str);
        if (c1556405wN.LIZJ) {
            str2 = "portrait";
        } else {
            str2 = "landscape";
        }
        c944720aaB.LJ("orientation_type", str2);
        c944720aaB.LJ("live_mode", LiveMode.convertLiveModeToString(c1556405wN.LJIIJ));
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        String str3 = filter.getMap().get("action_type");
        String str4 = "null";
        if (str3 == null) {
            str3 = "null";
        }
        c944720aaB.LJ("action_type", str3);
        String str5 = filter.getMap().get("enter_from_merge");
        if (str5 == null) {
            str5 = "null";
        }
        c944720aaB.LJ("enter_from_merge", str5);
        String str6 = filter.getMap().get("enter_method");
        if (str6 != null) {
            str4 = str6;
        }
        c944720aaB.LJ("enter_method", str4);
        c944720aaB.LJIIIIZZ(Long.valueOf(c1556405wN.LIZJ().getId()), "room_id");
        User owner = c1556405wN.LIZJ().getOwner();
        if (owner == null || (userId = owner.getUserId()) == null) {
            userId = 0L;
        }
        c944720aaB.LJIIIIZZ(userId, "anchor_id");
    }

    public static void LIZJ(C1556405wN context, String errorScene, String errorType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorScene, "errorScene");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        C944720aaB c944720aaBLIZIZ = LIZIZ(Event.INTERACTION_LOAD_ERROR);
        LIZ(c944720aaBLIZIZ, context);
        c944720aaBLIZIZ.LJ("error_scene", errorScene);
        c944720aaBLIZIZ.LJ(PushMessageHelper.ERROR_TYPE, errorType);
        c944720aaBLIZIZ.LIZ().LIZ();
    }
}
