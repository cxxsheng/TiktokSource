package com.bytedance.android.livesdk.config;

import X.C2378181HwT;
import kotlin.jvm.JvmStatic;

/* loaded from: classes49.dex */
public final class LiveEnterPerformanceOpt {
    public static final C2378181HwT LIZ;

    static {
        new LiveEnterPerformanceOpt();
        LIZ = new SSettingKey<C2378181HwT>() { // from class: X.1HwS
            {
                new C2378181HwT();
                new C2378181HwT();
            }
        }.getValue();
    }

    @JvmStatic
    public static final boolean enableDesktopOpt() {
        C2378181HwT c2378181HwT = LIZ;
        if (c2378181HwT.LIZIZ() && c2378181HwT.LIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean enableLoggerOpt() {
        C2378181HwT c2378181HwT = LIZ;
        if (c2378181HwT.LIZIZ() && c2378181HwT.LIZJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean enableVsOpt() {
        C2378181HwT c2378181HwT = LIZ;
        if (c2378181HwT.LIZIZ() && c2378181HwT.LIZLLL()) {
            return true;
        }
        return false;
    }
}
