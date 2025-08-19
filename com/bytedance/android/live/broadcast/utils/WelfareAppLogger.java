package com.bytedance.android.live.broadcast.utils;

import X.C2359291HGy;
import X.C274780Aj3;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS13S0000100_5;
import kotlin.jvm.internal.ALambdaS1S1010100_30;
import kotlin.jvm.internal.ALambdaS38S0010000_30;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class WelfareAppLogger {
    @JvmStatic
    public static final void LJ() {
        LJFF("livesdk_anchor_welfare_show", new ALambdaS38S0010000_30(false, 0));
    }

    @JvmStatic
    public static final void LIZIZ(long j) {
        LJFF("livesdk_anchor_welfare_delete", new ALambdaS13S0000100_5(j, 0));
    }

    @JvmStatic
    public static final void LIZJ(long j) {
        LJFF("livesdk_anchor_welfare_frequency", new ALambdaS13S0000100_5(j, 1));
    }

    @JvmStatic
    public static final void LIZLLL(Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        LJFF("livesdk_anchor_welfare_click", new ALambdaS889S0100000_5(extra, (Map<String, String>) 12));
    }

    @JvmStatic
    public static final void LIZ(long j, String listPage) {
        Intrinsics.checkNotNullParameter(listPage, "listPage");
        LJFF("livesdk_anchor_welfare_confirm", new ALambdaS1S1010100_30(j, false, listPage, 0));
    }

    public static void LJFF(String str, Function1 function1) {
        try {
            HashMap map = new HashMap();
            function1.invoke(map);
            C2359291HGy.LIZLLL().sendLog(str, map, new C274780Aj3(), Room.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ut.wel6", "sene", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
