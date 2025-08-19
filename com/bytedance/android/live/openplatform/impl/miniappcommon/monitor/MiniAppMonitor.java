package com.bytedance.android.live.openplatform.impl.miniappcommon.monitor;

import X.C2359291HGy;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniAppMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExceptionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExceptionType[] $VALUES;
        public static final ExceptionType Mount;
        public static final ExceptionType Room;
        public static final ExceptionType Unmount;

        public static EnumEntries<ExceptionType> getEntries() {
            return $ENTRIES;
        }

        public static ExceptionType[] values() {
            return (ExceptionType[]) $VALUES.clone();
        }

        static {
            ExceptionType exceptionType = new ExceptionType("Mount", 0);
            Mount = exceptionType;
            ExceptionType exceptionType2 = new ExceptionType("Unmount", 1);
            Unmount = exceptionType2;
            ExceptionType exceptionType3 = new ExceptionType("Room", 2);
            Room = exceptionType3;
            ExceptionType[] exceptionTypeArr = {exceptionType, exceptionType2, exceptionType3};
            $VALUES = exceptionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(exceptionTypeArr);
        }

        public static ExceptionType valueOf(String str) {
            return (ExceptionType) Enum.valueOf(ExceptionType.class, str);
        }

        public ExceptionType(String str, int i) {
        }
    }

    public static void LIZ(ExceptionType exceptionType, String exceptionMsg) {
        Intrinsics.checkNotNullParameter(exceptionType, "exceptionType");
        Intrinsics.checkNotNullParameter(exceptionMsg, "exceptionMsg");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("exception_type", exceptionType.name());
        linkedHashMap.put("exception_msg", exceptionMsg);
        iLiveLoggerLIZLLL.sendLog("livesdk_miniapp_exception_monitor", linkedHashMap, Room.class);
    }
}
