package com.bytedance.android.live.broadcastgame.opengame.service;

import X.C1468430oCs;
import X.InterfaceC1466590o9u;
import X.InterfaceC1466690oA4;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0000010_30;
import kotlin.jvm.internal.ALambdaS23S1201000_30;
import kotlin.jvm.internal.ALambdaS29S0000100_30;
import kotlin.jvm.internal.ALambdaS38S0010000_30;
import kotlin.jvm.internal.ALambdaS81S1000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class OpenPlatformMonitorService implements InterfaceC1466690oA4, InterfaceC1466590o9u {
    public final PluginContext a;
    public long b;
    public final Function1<JSONObject, Unit> c;
    public final Function1<JSONObject, Unit> d;
    public final Lazy e;

    @Override // X.InterfaceC1466590o9u
    public final void fail(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // X.InterfaceC1466590o9u
    public final void hide() {
    }

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void show(Map<String, String> map) {
    }

    @Override // X.InterfaceC1466590o9u
    public final void start() {
        LIZ("ttlive_open_platform_ready", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
    }

    @Override // X.InterfaceC1466590o9u
    public final void launch() {
        LIZ("ttlive_open_platform_app_launch_start", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
        this.b = System.currentTimeMillis();
    }

    @Override // X.InterfaceC1466590o9u
    public final void stop() {
        OpenPlatformMonitorUtils.LIZIZ = -1L;
        OpenPlatformMonitorUtils.LIZJ = -1L;
        LIZ("ttlive_open_platform_exit", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
    }

    public final void LJ() {
        LIZ("ttlive_open_platform_first_screen", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
        this.b = -1L;
        if (this.a.getPluginInfo().LJII == PluginType.LYNX) {
            OpenPlatformMonitorUtils.LIZJ = System.currentTimeMillis();
            if (OpenPlatformMonitorUtils.LIZIZ > 0) {
                LJIIJ(OpenPlatformMonitorUtils.LIZJ - OpenPlatformMonitorUtils.LIZIZ);
            }
        }
        if (this.a.getPluginInfo().LJII == PluginType.SONIC_GAME) {
            LJIIJ(System.currentTimeMillis() - OpenPlatformMonitorUtils.LIZIZ);
        }
    }

    public final void LJFF(double d) {
        C1468430oCs c1468430oCsLIZ = LIZ("ttlive_open_platform_game_casting", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null);
        c1468430oCsLIZ.LIZJ(new ALambdaS0S0000010_30(d, 0));
        c1468430oCsLIZ.LIZLLL();
    }

    public final void LJI(double d) {
        C1468430oCs c1468430oCsLIZ = LIZ("ttlive_open_platform_game_running_fps", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null);
        c1468430oCsLIZ.LIZJ(new ALambdaS0S0000010_30(d, 1));
        c1468430oCsLIZ.LIZLLL();
    }

    public OpenPlatformMonitorService(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = pluginContext;
        this.b = -1L;
        this.c = new ALambdaS914S0100000_30(this, 638);
        this.d = new ALambdaS914S0100000_30(this, 641);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 397));
    }

    public final void LJIIJ(long j) {
        if (this.a.isAnchor() || OpenPlatformMonitorUtils.LIZIZ < 0) {
            return;
        }
        C1468430oCs c1468430oCsLIZ = LIZ("ttlive_open_platform_perceived_launch_time", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null);
        new ALambdaS29S0000100_30(j, 6).invoke(c1468430oCsLIZ);
        c1468430oCsLIZ.LIZLLL();
        OpenPlatformMonitorUtils.LIZIZ = -1L;
    }

    public static void LJIIJJI(OpenPlatformMonitorService openPlatformMonitorService, int i) {
        openPlatformMonitorService.getClass();
        openPlatformMonitorService.LIZ("ttlive_open_platform_app_start", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, i, null, null).LIZLLL();
    }

    public static void LJIIIIZZ(OpenPlatformMonitorService openPlatformMonitorService, String method, int i) {
        openPlatformMonitorService.getClass();
        Intrinsics.checkNotNullParameter(method, "method");
        openPlatformMonitorService.LJIIL(method, "ttlive_open_platform_pay_condition_check", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, i, null, null).LIZLLL();
    }

    public static void LJIIIZ(OpenPlatformMonitorService openPlatformMonitorService, String method, int i) {
        openPlatformMonitorService.getClass();
        Intrinsics.checkNotNullParameter(method, "method");
        openPlatformMonitorService.LJIIL(method, "ttlive_open_platform_pay_user_confirm", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, i, null, null).LIZLLL();
    }

    public final void LIZLLL(int i, Integer num, String str, boolean z) {
        C1468430oCs c1468430oCsLIZ = LIZ("ttlive_open_platform_bootconfig", LiveTracingMonitor.EventType.SERVER_API_CALL, i, num, str);
        new ALambdaS38S0010000_30(z, 7).invoke(c1468430oCsLIZ);
        c1468430oCsLIZ.LIZLLL();
    }

    public final void LJII(int i, Integer num, String method, String str) {
        Intrinsics.checkNotNullParameter(method, "method");
        LJIIL(method, "ttlive_open_platform_openapi_check_permission", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, i, num, str).LIZLLL();
    }

    public final C1468430oCs LIZ(String str, LiveTracingMonitor.EventType eventType, int i, Integer num, String str2) {
        C1468430oCs c1468430oCsLJ = OpenPlatformMonitorUtils.LJ(str, eventType, i, (String) this.e.getValue());
        new ALambdaS23S1201000_30(this, i, num, str2, 0).invoke(c1468430oCsLJ);
        return c1468430oCsLJ;
    }

    public final C1468430oCs LJIIL(String str, String str2, LiveTracingMonitor.EventType eventType, int i, Integer num, String str3) {
        C1468430oCs c1468430oCsLIZ = LIZ(str2, eventType, i, num, str3);
        new ALambdaS81S1000000_30(str, 5).invoke(c1468430oCsLIZ);
        return c1468430oCsLIZ;
    }

    public final void LIZJ(int i, final long j, final boolean z, final int i2, final String loadResult, final String str) {
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        C1468430oCs c1468430oCsLIZ = LIZ("ttlive_open_platform_black_screen_monitor", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, i, null, null);
        new Function1<C1468430oCs, Unit>() { // from class: com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService$logBlackScreenCheck$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1468430oCs c1468430oCs) {
                C1468430oCs params = c1468430oCs;
                Intrinsics.checkNotNullParameter(params, "$this$params");
                final int i3 = i2;
                final boolean z2 = z;
                final String str2 = loadResult;
                final String str3 = str;
                params.LIZ(new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService$logBlackScreenCheck$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                        JSONObject category = jSONObject;
                        Intrinsics.checkNotNullParameter(category, "$this$category");
                        category.put("black_screen_check_count", i3);
                        category.put("has_first_screen_for_black_screen", z2);
                        category.put("load_result_for_black_screen", str2);
                        String str4 = str3;
                        if (str4 != null) {
                            category.put("black_screen_color", str4);
                        }
                        return Unit.INSTANCE;
                    }
                });
                params.LIZJ(new ALambdaS29S0000100_30(j, 5));
                return Unit.INSTANCE;
            }
        }.invoke(c1468430oCsLIZ);
        c1468430oCsLIZ.LIZLLL();
    }
}
