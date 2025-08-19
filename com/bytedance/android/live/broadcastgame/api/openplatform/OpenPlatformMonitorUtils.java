package com.bytedance.android.live.broadcastgame.api.openplatform;

import X.C1463530o4y;
import X.C1464410o6O;
import X.C1465630o8M;
import X.C1468430oCs;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1030000_30;
import kotlin.jvm.internal.ALambdaS23S1101000_30;
import kotlin.jvm.internal.ALambdaS29S0000100_30;
import kotlin.jvm.internal.ALambdaS2S2301000_30;
import kotlin.jvm.internal.ALambdaS38S0010000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS81S1000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class OpenPlatformMonitorUtils {
    public static final OpenPlatformMonitorUtils LIZ = new OpenPlatformMonitorUtils();
    public static long LIZIZ = -1;
    public static long LIZJ = -1;

    public final void LJII(C1464410o6O appInfo, C1465630o8M launchParam) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        getClass();
        LIZJ("ttlive_open_platform_audience_entrence_hide", eventType, appInfo, launchParam, 0, null, null, null).LIZLLL();
    }

    public final void LJI(C1464410o6O appInfo, C1465630o8M launchParam, String clickLocation) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        Intrinsics.checkNotNullParameter(clickLocation, "clickLocation");
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        getClass();
        C1468430oCs c1468430oCsLIZJ = LIZJ("ttlive_open_platform_audience_entrance_click", eventType, appInfo, launchParam, 0, null, null, null);
        new ALambdaS81S1000000_30(clickLocation, 3).invoke(c1468430oCsLIZJ);
        c1468430oCsLIZJ.LIZLLL();
    }

    public final void LJIIJJI(C1463530o4y item, C1465630o8M launchParam, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        getClass();
        C1468430oCs c1468430oCsLIZ = LIZ("ttlive_open_platform_icon_click", eventType, item, launchParam, 0, null, null);
        new ALambdaS38S0010000_30(z, 5).invoke(c1468430oCsLIZ);
        c1468430oCsLIZ.LIZLLL();
    }

    public static void LJIILJJIL(Map appInfo, C1465630o8M launchParam, int i) {
        String str;
        String str2;
        C1463530o4y c1463530o4y;
        OpenPlatformMonitorUtils openPlatformMonitorUtils = LIZ;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        Object obj = appInfo.get("game");
        String str3 = null;
        if ((obj instanceof C1463530o4y) && (c1463530o4y = (C1463530o4y) obj) != null) {
            LIZ("ttlive_open_platform_parse_schema", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, c1463530o4y, launchParam, i, null, null).LIZLLL();
            return;
        }
        Object obj2 = appInfo.get(Constants.APP_ID);
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        Object obj3 = appInfo.get("OPEN_APP_NAME");
        if (obj3 instanceof String) {
            str2 = (String) obj3;
        } else {
            str2 = null;
        }
        Object obj4 = appInfo.get("schema");
        if (obj4 instanceof String) {
            str3 = (String) obj4;
        }
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        C1464410o6O c1464410o6O = new C1464410o6O(str, str2, str3);
        openPlatformMonitorUtils.getClass();
        LIZJ("ttlive_open_platform_parse_schema", eventType, c1464410o6O, launchParam, 0, null, null, null).LIZLLL();
    }

    public final void LJIIIZ(C1464410o6O appInfo, C1465630o8M launchParam, boolean z) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        getClass();
        Object objLIZJ = LIZJ("ttlive_open_platform_audience_entrance_prepare", eventType, appInfo, launchParam, 0, null, null, null);
        try {
            new ALambdaS38S0010000_30(z, 3).invoke(objLIZJ);
            Result.m1866constructorimpl(objLIZJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.api.o.ope22", "lentpre2", "java/lang/Throwable", ProfileManager.VERSION);
            objLIZJ = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objLIZJ);
        }
        if (Result.m1872isFailureimpl(objLIZJ)) {
            objLIZJ = null;
        }
        C1468430oCs c1468430oCs = (C1468430oCs) objLIZJ;
        if (c1468430oCs != null) {
            c1468430oCs.LIZLLL();
        }
    }

    public final void LJIIJ(C1464410o6O appInfo, C1465630o8M launchParam, long j) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        getClass();
        Object objLIZJ = LIZJ("ttlive_open_platform_audience_entrance_show", eventType, appInfo, launchParam, 0, null, null, null);
        try {
            new ALambdaS29S0000100_30(j, 4).invoke(objLIZJ);
            Result.m1866constructorimpl(objLIZJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.api.o.ope22", "lents", "java/lang/Throwable", ProfileManager.VERSION);
            objLIZJ = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objLIZJ);
        }
        if (Result.m1872isFailureimpl(objLIZJ)) {
            objLIZJ = null;
        }
        C1468430oCs c1468430oCs = (C1468430oCs) objLIZJ;
        if (c1468430oCs != null) {
            c1468430oCs.LIZLLL();
        }
    }

    public static C1468430oCs LJ(String service, LiveTracingMonitor.EventType eventType, int i, String launchFrom) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        C1468430oCs c1468430oCs = new C1468430oCs(service, eventType, i);
        JSONObject jSONObject = c1468430oCs.LIZLLL;
        jSONObject.put("launch_from", launchFrom);
        jSONObject.put("status", i);
        return c1468430oCs;
    }

    public static void LJIIL(C1463530o4y item, C1465630o8M launchParam, int i, Integer num, String str) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        LIZ("ttlive_open_platform_launch_check", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, item, launchParam, i, num, str).LIZLLL();
    }

    public final void LJIILIIL(C1464410o6O appInfo, C1465630o8M launchParam, boolean z, String entranceStatus, boolean z2) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        getClass();
        Object objLIZJ = LIZJ("ttlive_open_platform_audience_receive_entrance", eventType, appInfo, launchParam, 0, null, null, null);
        try {
            new ALambdaS0S1030000_30(false, z, entranceStatus, z2, 1).invoke(objLIZJ);
            Result.m1866constructorimpl(objLIZJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.api.o.ope22", "lrec1ent", "java/lang/Throwable", ProfileManager.VERSION);
            objLIZJ = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objLIZJ);
        }
        if (Result.m1872isFailureimpl(objLIZJ)) {
            objLIZJ = null;
        }
        C1468430oCs c1468430oCs = (C1468430oCs) objLIZJ;
        if (c1468430oCs != null) {
            c1468430oCs.LIZLLL();
        }
    }

    public static C1468430oCs LIZ(String str, LiveTracingMonitor.EventType eventType, final C1463530o4y c1463530o4y, final C1465630o8M c1465630o8M, final int i, final Integer num, final String str2) {
        C1468430oCs c1468430oCsLJ = LJ(str, eventType, i, "anchor");
        new Function1<C1468430oCs, Unit>() { // from class: com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils$anchorEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1468430oCs c1468430oCs) {
                C1468430oCs params = c1468430oCs;
                Intrinsics.checkNotNullParameter(params, "$this$params");
                params.LIZ(new ALambdaS503S0200000_30(c1463530o4y, c1465630o8M, 56));
                new ALambdaS23S1101000_30(i, num, str2, 4).invoke(params.LJFF);
                return Unit.INSTANCE;
            }
        }.invoke(c1468430oCsLJ);
        return c1468430oCsLJ;
    }

    public static C1468430oCs LIZJ(String str, LiveTracingMonitor.EventType eventType, C1464410o6O c1464410o6O, C1465630o8M c1465630o8M, int i, Integer num, String str2, String str3) {
        C1468430oCs c1468430oCsLJ = LJ(str, eventType, i, "audience");
        new ALambdaS2S2301000_30(c1464410o6O, c1465630o8M, i, num, str2, str3, 1).invoke(c1468430oCsLJ);
        return c1468430oCsLJ;
    }

    public static void LJIIIIZZ(C1464410o6O appInfo, C1465630o8M launchParam, int i, final boolean z, final long j, Integer num, String str, String str2, int i2) {
        String str3 = str2;
        String str4 = str;
        Integer num2 = num;
        Object obj = null;
        if ((i2 & 32) != 0) {
            num2 = null;
        }
        if ((i2 & 64) != 0) {
            str4 = null;
        }
        if ((i2 & 128) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        Object objLIZJ = LIZJ("ttlive_open_platform_audience_entrance_info", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, appInfo, launchParam, i, num2, str4, str3);
        try {
            new Function1<C1468430oCs, Unit>() { // from class: com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils$logEntranceInfo$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C1468430oCs c1468430oCs) {
                    C1468430oCs params = c1468430oCs;
                    Intrinsics.checkNotNullParameter(params, "$this$params");
                    params.LIZ(new ALambdaS38S0010000_30(z, 1));
                    params.LIZJ(new ALambdaS29S0000100_30(j, 2));
                    return Unit.INSTANCE;
                }
            }.invoke(objLIZJ);
            Result.m1866constructorimpl(objLIZJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.api.o.ope22", "lenti", "java/lang/Throwable", ProfileManager.VERSION);
            objLIZJ = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objLIZJ);
        }
        if (!Result.m1872isFailureimpl(objLIZJ)) {
            obj = objLIZJ;
        }
        C1468430oCs c1468430oCs = (C1468430oCs) obj;
        if (c1468430oCs != null) {
            c1468430oCs.LIZLLL();
        }
    }

    public static void LJFF(C1464410o6O appInfo, C1465630o8M launchParam, int i, final boolean z, boolean z2, long j, Integer num, String str, String str2, int i2) {
        String str3 = str;
        Integer num2 = num;
        final long j2 = j;
        String str4 = str2;
        final boolean z3 = z2;
        if ((i2 & 16) != 0) {
            z3 = false;
        }
        if ((i2 & 32) != 0) {
            j2 = 0;
        }
        Object obj = null;
        if ((i2 & 64) != 0) {
            num2 = null;
        }
        if ((i2 & 128) != 0) {
            str3 = null;
        }
        if ((i2 & 256) != 0) {
            str4 = null;
        }
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        Object objLIZJ = LIZJ("ttlive_open_platform_entrance_visible_check", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, appInfo, launchParam, i, num2, str3, str4);
        try {
            new Function1<C1468430oCs, Unit>() { // from class: com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils$logAudienceVisibleCheck$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C1468430oCs c1468430oCs) {
                    C1468430oCs params = c1468430oCs;
                    Intrinsics.checkNotNullParameter(params, "$this$params");
                    final boolean z4 = z;
                    final boolean z5 = z3;
                    params.LIZ(new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils$logAudienceVisibleCheck$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                            Object obj2;
                            JSONObject category = jSONObject;
                            Intrinsics.checkNotNullParameter(category, "$this$category");
                            boolean z6 = z4;
                            String str5 = ProfileManager.VERSION;
                            if (!z6) {
                                obj2 = "0";
                            } else {
                                obj2 = ProfileManager.VERSION;
                            }
                            category.put("disable_entrance", obj2);
                            if (!z5) {
                                str5 = "0";
                            }
                            category.put("is_v2", str5);
                            return Unit.INSTANCE;
                        }
                    });
                    params.LIZJ(new ALambdaS29S0000100_30(j2, 1));
                    return Unit.INSTANCE;
                }
            }.invoke(objLIZJ);
            Result.m1866constructorimpl(objLIZJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.api.o.ope22", "laudvisch", "java/lang/Throwable", ProfileManager.VERSION);
            objLIZJ = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objLIZJ);
        }
        if (!Result.m1872isFailureimpl(objLIZJ)) {
            obj = objLIZJ;
        }
        C1468430oCs c1468430oCs = (C1468430oCs) obj;
        if (c1468430oCs != null) {
            c1468430oCs.LIZLLL();
        }
    }
}
