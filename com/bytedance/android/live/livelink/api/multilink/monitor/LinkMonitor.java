package com.bytedance.android.live.livelink.api.multilink.monitor;

import X.C0CLN;
import X.C668970Q5s;
import X.C936650aNA;
import android.util.Log;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.livelink.api.multilink.config.MultiLinkConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkMonitor {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static boolean LJII;
    public static String LJIIIIZZ = "null";
    public static MultiLinkConfig.LinkSource LJIIIZ = MultiLinkConfig.LinkSource.NONE;
    public static long LJIIJ;
    public static long LJIIJJI;
    public static long LJIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LogLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LogLevel[] $VALUES;
        public static final LogLevel DEBUG;
        public static final LogLevel ERROR;
        public static final LogLevel INFO;
        public static final LogLevel VERBOSE;
        public static final LogLevel WARN;

        public static EnumEntries<LogLevel> getEntries() {
            return $ENTRIES;
        }

        public static LogLevel[] values() {
            return (LogLevel[]) $VALUES.clone();
        }

        static {
            LogLevel logLevel = new LogLevel("VERBOSE", 0);
            VERBOSE = logLevel;
            LogLevel logLevel2 = new LogLevel("DEBUG", 1);
            DEBUG = logLevel2;
            LogLevel logLevel3 = new LogLevel("INFO", 2);
            INFO = logLevel3;
            LogLevel logLevel4 = new LogLevel("WARN", 3);
            WARN = logLevel4;
            LogLevel logLevel5 = new LogLevel("ERROR", 4);
            ERROR = logLevel5;
            LogLevel[] logLevelArr = {logLevel, logLevel2, logLevel3, logLevel4, logLevel5};
            $VALUES = logLevelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(logLevelArr);
        }

        public static LogLevel valueOf(String str) {
            return (LogLevel) Enum.valueOf(LogLevel.class, str);
        }

        public LogLevel(String str, int i) {
        }
    }

    @JvmStatic
    public static final void LIZIZ() {
        LIZ = 0L;
        LIZJ = 0L;
        LJ = 0L;
        LIZLLL = 0L;
        LJFF = 0L;
        LIZIZ = 0L;
        LJI = 0L;
        LJII = false;
        LJIIIIZZ = "null";
        LJIIIZ = MultiLinkConfig.LinkSource.NONE;
        LJIIJ = 0L;
        LJIIJJI = 0L;
        LJIIL = 0L;
    }

    public static void LIZ(String msgPrefix, String event, String str, Throwable th, LogLevel logLevel, boolean z, int i) {
        boolean z2;
        String str2 = "";
        if ((i & 1) != 0) {
            msgPrefix = "";
        }
        if ((i & 4) != 0) {
            str = "";
        }
        if ((i & 8) != 0) {
            th = null;
        }
        if ((i & 16) != 0) {
            logLevel = LogLevel.INFO;
        }
        boolean z3 = false;
        if ((i & 32) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 64) == 0) {
            z3 = z;
        }
        Intrinsics.checkNotNullParameter(msgPrefix, "msgPrefix");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msgPrefix);
        sb.append(':');
        if (z3) {
            str2 = "KeyEvent ";
        }
        sb.append(str2);
        sb.append(event);
        sb.append(' ');
        sb.append(str);
        sb.append(' ');
        sb.append(Log.getStackTraceString(th));
        String strRelease = StringBuilderCache.release(sb);
        int i2 = C0CLN.LIZ[logLevel.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            ALogger.v("multi_link_service", strRelease);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        ALogger.d("multi_link_service", strRelease);
                    }
                } else {
                    ALogger.w("multi_link_service", strRelease);
                }
            } else {
                ALogger.i("multi_link_service", strRelease);
            }
        } else {
            ALogger.e("multi_link_service", strRelease);
        }
        if (z2) {
            ReadOnlyProperty readOnlyProperty = C668970Q5s.q0;
            KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
            if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[301])).booleanValue() && ((List) C668970Q5s.V1.getValue(null, kPropertyArr[384])).contains(msgPrefix)) {
                Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(msgPrefix);
                sb2.append(':');
                sb2.append(event);
                String event2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append(Log.getStackTraceString(th));
                String strRelease2 = StringBuilderCache.release(sb3);
                Intrinsics.checkNotNullParameter(event2, "event");
                JSONObject jSONObject = new JSONObject();
                InteractLinkFullLinkMonitor.LIZ(jSONObject);
                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.LinkPipeline, event2, 0, strRelease2, jSONObject, 72);
            }
        }
    }
}
