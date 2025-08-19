package com.bytedance.android.gamecp.business;

import X.C09QT;
import X.C09RQ;
import X.C09RS;
import X.C09RY;
import X.C09SB;
import X.C09SD;
import X.C09U5;
import X.C19629911kM;
import X.C1IFS;
import X.C21125317ey;
import X.C21139717hI;
import X.C2411809Qj;
import X.C2412409Qp;
import X.C2413709Rc;
import X.C2415409Rt;
import X.C2420809Tv;
import X.C2422509Um;
import X.C2538709qQ;
import X.C2547009rl;
import X.InterfaceC19630111kO;
import Y.AConsumerS93S0100000_5;
import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.IGameCpGameService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.minigamebar.OpenMiniGameEffect;
import com.bytedance.android.gamecp.business.gamedetail.component.minigameplay.MiniGamePlayLauncher;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS97S1200000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes51.dex */
public final class GameCpGameService implements IGameCpGameService {
    public GameCpGameService() {
        C2538709qQ.LJ.LIZIZ();
        if (Intrinsics.areEqual("modelx", "modelx")) {
            C2411809Qj.LJ.LIZIZ();
            C09SB.LJ.LIZIZ();
            C2412409Qp.LJ.LIZIZ();
            C21125317ey.LJ.LIZIZ();
            C09SD.LJ.LIZIZ();
            C09U5.LJ.LIZIZ();
            C2413709Rc.LJ.LIZIZ();
            C21139717hI.LJ.LIZIZ();
            C09RS.LJ.LIZIZ();
            C09RY.LJ.LIZIZ();
            C2420809Tv.LJ.LIZIZ();
            C09RQ.LJ.LIZIZ();
            C2547009rl.LJ.LIZIZ();
            C2415409Rt.LJ.LIZIZ();
            C2422509Um.LJ.LIZIZ();
            C1IFS.LJ.LIZIZ();
            C09QT.LJ.LIZIZ();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpGameService
    public final void preloadMiniGame(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload mini game: ");
        sb.append(str);
        GameCPLogger.LIZJ("MiniGame", StringBuilderCache.release(sb));
        HostProxy.getHostService().getHostBusiness().preloadMiniApp(str);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpGameService
    public final void openExternalBrowser(Context context, String url, String gameId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        HostProxy.getHostService().getActionHandleService().openExternalBrowser(context, url, gameId);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpGameService
    public final void preloadInteractGame(String str, String str2, Function0<Unit> suc, Function0<Unit> failCheck) {
        Intrinsics.checkNotNullParameter(suc, "suc");
        Intrinsics.checkNotNullParameter(failCheck, "failCheck");
        if (str2 != null) {
            MiniGamePlayLauncher.LIZ(str2).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS97S1200000_15(str, (String) suc, failCheck, (Function0<Unit>) 0), 1), new AConsumerS93S0100000_5((Function1) new ALambdaS888S0100000_4(failCheck, (Function0<Unit>) 18), 1));
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpGameService
    public final void openLiveMiniPlay(Context ctx, String schema, Map<String, ? extends Object> meta, Function0<Unit> suc, Function0<Unit> failCheck) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(suc, "suc");
        Intrinsics.checkNotNullParameter(failCheck, "failCheck");
        MiniGamePlayLauncher.LIZLLL(ctx, schema, meta, suc, failCheck);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpGameService
    public final void openMiniApp(int i, String str, boolean z, String str2, String str3, Integer num, InterfaceC19630111kO interfaceC19630111kO, Map<String, String> map) {
        if (str != null && !StringsKt__StringsKt.isBlank(str) && num != null) {
            if (num.intValue() == 0) {
                OpenMiniGameEffect.Companion.LIZIZ(i, str, new C19629911kM(str, num.toString(), z, str2, null, str3, 16), interfaceC19630111kO, map);
            } else {
                if (num.intValue() != 1) {
                    return;
                }
                OpenMiniGameEffect.Companion.LIZIZ(i, str, new C19629911kM(str, num.toString(), false, null, str2, str3, 12), interfaceC19630111kO, map);
            }
        }
    }
}
