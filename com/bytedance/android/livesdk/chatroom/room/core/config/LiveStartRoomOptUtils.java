package com.bytedance.android.livesdk.chatroom.room.core.config;

import X.AbstractC212611182c;
import X.C1139104Qw;
import X.C921440Zyd;
import com.bytedance.android.livesdk.config.LIVE_START_ROOM_OPT_SWITCH;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveStartRoomOptUtils {
    public static final C1139104Qw LIZ;
    public static final C921440Zyd LIZIZ;
    public static long LIZJ;

    @JvmStatic
    public static final void setEnterRoomDuration(long j) {
    }

    @JvmStatic
    public static final void traceRemoveEnterRequestTime(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @JvmStatic
    public static final void traceTime(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @JvmStatic
    public static final long getStartRoomTime() {
        return LIZJ;
    }

    @JvmStatic
    public static final long delayEnterRoom() {
        return LIZIZ.LIZ();
    }

    @JvmStatic
    public static final boolean enablePreEnterRoom() {
        return LIZIZ.LIZJ();
    }

    @JvmStatic
    public static final boolean enableWidgetOpt() {
        return LIZIZ.LIZLLL();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.04Qw] */
    static {
        new LiveStartRoomOptUtils();
        LIZ = new AbstractC212611182c() { // from class: X.04Qw
            @Override // X.AbstractC212611182c
            public final JSONObject LJIIIZ() {
                return new JSONObject();
            }
        };
        C921440Zyd value = LIVE_START_ROOM_OPT_SWITCH.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZIZ = value;
        LIZJ = -1L;
    }

    @JvmStatic
    public static final void start(long j) {
        LIZJ = j;
    }

    @JvmStatic
    public static final void log(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LIZ.getClass();
        AbstractC212611182c.LJIIJ("LiveStartRoomOpt", info);
    }
}
