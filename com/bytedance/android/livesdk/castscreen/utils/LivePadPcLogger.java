package com.bytedance.android.livesdk.castscreen.utils;

import X.C07HL;
import X.C07HM;
import X.C2359291HGy;
import X.C274780Aj3;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LivePadPcLogger {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LJ(DataCenter dataCenter, String str) {
        LIZLLL("pad_screen_share_receive", dataCenter, null, new ALambdaS129S1100000_3(dataCenter, str, 4));
    }

    public static void LIZJ(String str, DataCenter dataCenter, Function1 function1) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        LIZLLL(str, dataCenter, null, function1);
    }

    @JvmStatic
    public static final void LIZ(String str, DataCenter dataCenter, Function1<? super C07HM, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C07HM c07hm = new C07HM();
        if (function1 == null) {
            function1 = AFLambdaS355S0000000_3.get$arr$(92);
        }
        function1.invoke(c07hm);
        C07HL c07hlLIZIZ = c07hm.LIZIZ();
        c07hlLIZIZ.LIZIZ = dataCenter;
        iLiveLoggerLIZLLL.sendLog(str, c07hlLIZIZ.LIZ(null), new C274780Aj3(), Room.class);
    }

    @JvmStatic
    public static final void LIZIZ(String str, DataCenter dataCenter, String str2, Function1<? super C07HM, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        LIZLLL(str, dataCenter, str2, function1);
    }

    public static void LIZLLL(String eventName, DataCenter dataCenter, String str, Function1 function1) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C07HM c07hm = new C07HM();
        if (function1 == null) {
            function1 = AFLambdaS355S0000000_3.get$arr$(93);
        }
        function1.invoke(c07hm);
        C07HL c07hlLIZIZ = c07hm.LIZIZ();
        c07hlLIZIZ.LIZIZ = dataCenter;
        iLiveLoggerLIZLLL.sendLogNoPrefix(eventName, c07hlLIZIZ.LIZ(str), new C274780Aj3(), Room.class);
    }
}
