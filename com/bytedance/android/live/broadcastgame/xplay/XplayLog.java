package com.bytedance.android.live.broadcastgame.xplay;

import X.C639410Ovo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class XplayLog {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Severity {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Severity[] $VALUES;
        public static final Severity Debug;
        public static final Severity Error;
        public static final Severity Info;

        public static EnumEntries<Severity> getEntries() {
            return $ENTRIES;
        }

        public static Severity[] values() {
            return (Severity[]) $VALUES.clone();
        }

        static {
            Severity severity = new Severity("Debug", 0);
            Debug = severity;
            Severity severity2 = new Severity("Info", 1);
            Info = severity2;
            Severity severity3 = new Severity("Error", 2);
            Error = severity3;
            Severity[] severityArr = {severity, severity2, severity3};
            $VALUES = severityArr;
            $ENTRIES = EnumEntriesKt.enumEntries(severityArr);
        }

        public static Severity valueOf(String str) {
            return (Severity) Enum.valueOf(Severity.class, str);
        }

        public Severity(String str, int i) {
        }
    }

    public static void LIZ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LIZLLL(Severity.Debug, tag, message);
    }

    public static void LIZIZ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LIZLLL(Severity.Error, tag, message);
    }

    public static void LIZJ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LIZLLL(Severity.Info, tag, message);
    }

    public static void LIZLLL(Severity severity, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(':');
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append("] ");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        int i = C639410Ovo.LIZ[severity.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ALogger.e(str, strRelease);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            ALogger.i(str, strRelease);
            return;
        }
        ALogger.d(str, strRelease);
    }
}
