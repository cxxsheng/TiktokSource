package com.airbnb.lottie;

import androidx.core.os.TraceCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes32.dex */
public class L {
    public static boolean DBG;
    public static String[] sections;
    public static long[] startTimeNs;
    public static final Set<String> loggedMessages = new HashSet();
    public static boolean traceEnabled = false;
    public static int traceDepth = 0;
    public static int depthPastMaxDepth = 0;

    public static void debug(String str) {
    }

    public static void warn(String str) {
        Set<String> set = loggedMessages;
        if (set.contains(str)) {
            return;
        }
        set.add(str);
    }

    public static void setTraceEnabled(boolean z) {
        if (traceEnabled == z) {
            return;
        }
        traceEnabled = z;
        if (z) {
            sections = new String[20];
            startTimeNs = new long[20];
        }
    }

    public static void beginSection(String str) {
        if (!traceEnabled) {
            return;
        }
        int i = traceDepth;
        if (i == 20) {
            depthPastMaxDepth++;
            return;
        }
        sections[i] = str;
        startTimeNs[i] = System.nanoTime();
        TraceCompat.beginSection(str);
        traceDepth++;
    }

    public static float endSection(String str) {
        int i = depthPastMaxDepth;
        if (i > 0) {
            depthPastMaxDepth = i - 1;
            return 0.0f;
        }
        if (!traceEnabled) {
            return 0.0f;
        }
        int i2 = traceDepth - 1;
        traceDepth = i2;
        if (i2 != -1) {
            if (str.equals(sections[i2])) {
                TraceCompat.endSection();
                return (System.nanoTime() - startTimeNs[traceDepth]) / 1000000.0f;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unbalanced trace call ");
            sb.append(str);
            sb.append(". Expected ");
            sb.append(sections[traceDepth]);
            sb.append(".");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        throw new IllegalStateException("Can't end trace section. There are none.");
    }
}
