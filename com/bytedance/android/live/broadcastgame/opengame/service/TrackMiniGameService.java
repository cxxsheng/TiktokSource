package com.bytedance.android.live.broadcastgame.opengame.service;

import X.C1428370nAG;
import X.C1456670ntu;
import X.C1859907Ac;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1466590o9u;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.utils.KtExtensionKt;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class TrackMiniGameService extends TrackCommonService implements InterfaceC1466590o9u {
    public static final /* synthetic */ int g = 0;
    public final /* synthetic */ C1428370nAG e;
    public final PluginContext f;

    static {
        new C1456670ntu();
    }

    @Override // X.InterfaceC1466590o9u
    public final void fail(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // X.InterfaceC1466590o9u
    public final void hide() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void launch() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void show(Map<String, String> map) {
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.service.TrackCommonService
    public final PluginContext LIZIZ() {
        return this.f;
    }

    @Override // X.InterfaceC1466590o9u
    public final void start() {
        this.b = System.currentTimeMillis();
        LJ();
    }

    @Override // X.InterfaceC1466590o9u
    public final void stop() {
        LIZLLL();
        LIZJ();
        this.e.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackMiniGameService(PluginContext pluginContext) {
        super(pluginContext);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        C1428370nAG c1428370nAG = new C1428370nAG();
        this.e = c1428370nAG;
        this.f = pluginContext;
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1859907Ac.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        Disposable disposableLIZIZ = KtExtensionKt.LIZIZ(observableLIZIZ, new ALambdaS914S0100000_30(this, 644));
        Intrinsics.checkNotNullParameter(disposableLIZIZ, "<this>");
        c1428370nAG.LIZ(disposableLIZIZ);
    }

    public final void LJFF(String str) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> map = (Map) this.c.getValue();
        map.put("source", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_small_program_audience_icon_click", map, Room.class, C274780Aj3.class);
    }
}
