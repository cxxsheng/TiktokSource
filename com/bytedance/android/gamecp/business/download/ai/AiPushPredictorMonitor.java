package com.bytedance.android.gamecp.business.download.ai;

import X.C1884340z1h;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class AiPushPredictorMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status FAIL;
        public static final Status PREDICT;
        public static final Status START;
        public static final Status SUCCESS;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("START", 0);
            START = status;
            Status status2 = new Status("PREDICT", 1);
            PREDICT = status2;
            Status status3 = new Status("SUCCESS", 2);
            SUCCESS = status3;
            Status status4 = new Status("FAIL", 3);
            FAIL = status4;
            Status[] statusArr = {status, status2, status3, status4};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i) {
        }
    }

    public static void LIZ(int i, Status status, String str, Integer num, String str2, HashMap extra, int i2) {
        Object obj;
        Object obj2;
        String string;
        if ((i2 & 4) != 0) {
            str = "";
        }
        if ((i2 & 8) != 0) {
            num = -1;
        }
        if ((i2 & 16) != 0) {
            str2 = "";
        }
        if ((i2 & 32) != 0) {
            extra = new HashMap();
        }
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(extra, "extra");
        try {
            String strName = status.name();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = strName.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            extra.put("status", lowerCase);
            C1884340z1h c1884340z1h = C1884340z1h.LIZ;
            String str3 = "0";
            if (!c1884340z1h.getValue().LIZIZ()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            extra.put("enable", obj);
            if (!c1884340z1h.getValue().LJIIJJI()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            extra.put("intercept", obj2);
            if (HostProxy.getHostService().getHostBusiness().isEnablePersonalRecommend()) {
                str3 = ProfileManager.VERSION;
            }
            extra.put("personal_recommend_open", str3);
            extra.put(MiPushCommandMessage.KEY_REASON, str);
            extra.put("sense", String.valueOf(i));
            extra.put("game_id", str2);
            extra.put("fail_code", String.valueOf(num));
            Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
            if (roomLIZJ != null) {
                Long roomId = roomLIZJ.getRoomId();
                if (roomId != null && (string = roomId.toString()) != null && (!StringsKt__StringsKt.isBlank(string))) {
                    extra.put("room_id", string);
                }
                String ownerUserId = roomLIZJ.getOwnerUserId();
                if (ownerUserId != null && (!StringsKt__StringsKt.isBlank(ownerUserId))) {
                    extra.put("promoter_id", ownerUserId);
                }
            }
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJJII("dygame_tech_ai_push_predictor_result", extra);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.ai.aip2", "raipussta", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
