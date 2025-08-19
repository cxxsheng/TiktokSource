package com.bytedance.android.live.broadcastgame.widget;

import X.C1438930nRI;
import X.C1463530o4y;
import X.InterfaceC1438860nRB;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveGameControlWidget$processEffectGameSticker$1 implements InterfaceC1438860nRB {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(9));
    public final /* synthetic */ InterfaceC1438860nRB LIZIZ;
    public final /* synthetic */ C1438930nRI LIZJ;
    public final /* synthetic */ C1463530o4y LIZLLL;

    @Override // X.InterfaceC1438860nRB
    public final void LIZ(int i, Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start type=");
        sb.append(i);
        sb.append(' ');
        sb.append(sticker.getName());
        ALogger.i("LiveGameControlWidget", StringBuilderCache.release(sb));
        InterfaceC1438860nRB interfaceC1438860nRB = this.LIZIZ;
        if (interfaceC1438860nRB != null) {
            interfaceC1438860nRB.LIZ(i, sticker);
        }
        ((Map) this.LIZ.getValue()).put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
    }

    public LiveGameControlWidget$processEffectGameSticker$1(InterfaceC1438860nRB interfaceC1438860nRB, C1438930nRI c1438930nRI, C1463530o4y c1463530o4y) {
        this.LIZIZ = interfaceC1438860nRB;
        this.LIZJ = c1438930nRI;
        this.LIZLLL = c1463530o4y;
    }

    @Override // X.InterfaceC1438860nRB
    public final void LIZLLL(int i, Sticker sticker, ExceptionResult exceptionResult) {
        long jCurrentTimeMillis;
        String msg;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail type=");
        sb.append(i);
        sb.append(' ');
        sb.append(sticker.getName());
        ALogger.i("LiveGameControlWidget", StringBuilderCache.release(sb));
        InterfaceC1438860nRB interfaceC1438860nRB = this.LIZIZ;
        if (interfaceC1438860nRB != null) {
            interfaceC1438860nRB.LIZLLL(i, sticker, exceptionResult);
        }
        Long l = (Long) ((Map) this.LIZ.getValue()).get(Integer.valueOf(i));
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (i == 1) {
            C1438930nRI c1438930nRI = this.LIZJ;
            C1463530o4y c1463530o4y = this.LIZLLL;
            c1438930nRI.getClass();
            int errorCode = 0;
            C1438930nRI.Jg(c1463530o4y, jCurrentTimeMillis, false);
            IInteractGameMonitorService iInteractGameMonitorService = (IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class);
            C1463530o4y c1463530o4y2 = this.LIZLLL;
            if (exceptionResult != null) {
                errorCode = exceptionResult.getErrorCode();
            }
            if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                msg = "no error msg";
            }
            iInteractGameMonitorService.logEffectGameResourceLoad(1, c1463530o4y2, 3, jCurrentTimeMillis, errorCode, msg);
        }
    }

    @Override // X.InterfaceC1438860nRB
    public final void LIZJ(int i, int i2, long j, Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC1438860nRB interfaceC1438860nRB = this.LIZIZ;
        if (interfaceC1438860nRB != null) {
            interfaceC1438860nRB.LIZJ(i, i2, j, sticker);
        }
    }

    @Override // X.InterfaceC1438860nRB
    public final void LIZIZ(int i, boolean z, int i2, Sticker sticker) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success type=");
        sb.append(i);
        sb.append(' ');
        sb.append(sticker.getName());
        ALogger.i("LiveGameControlWidget", StringBuilderCache.release(sb));
        InterfaceC1438860nRB interfaceC1438860nRB = this.LIZIZ;
        if (interfaceC1438860nRB != null) {
            interfaceC1438860nRB.LIZIZ(i, z, i2, sticker);
        }
        Long l = (Long) ((Map) this.LIZ.getValue()).get(Integer.valueOf(i));
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (i == 1) {
            C1438930nRI c1438930nRI = this.LIZJ;
            C1463530o4y c1463530o4y = this.LIZLLL;
            c1438930nRI.getClass();
            C1438930nRI.Jg(c1463530o4y, jCurrentTimeMillis, true);
            ((IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class)).logEffectGameResourceLoad(0, this.LIZLLL, i2, jCurrentTimeMillis, 0, "");
        }
    }
}
