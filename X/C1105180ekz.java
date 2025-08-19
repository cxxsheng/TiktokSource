package X;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105180ekz implements InterfaceC1082000e9b {
    public static final C1105180ekz LIZ = new C1105180ekz();
    public static final ICoinShareManagerService LIZIZ = CoinShareManagerServiceImpl.LJJIJLIJ();

    @Override // X.InterfaceC1082000e9b
    public final boolean LIZ() {
        return LIZIZ.LIZ();
    }

    @Override // X.InterfaceC1082000e9b
    public final Drawable LIZIZ() {
        return LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC1082000e9b
    public final void LIZJ(boolean z) {
        LIZIZ.LJIIJJI();
    }

    @Override // X.InterfaceC1082000e9b
    public final void LIZLLL(InterfaceC559030LpS eventMapBuilder) {
        CoinReplaceTaskData coinReplaceTaskDataLIZJ;
        C1104980ekf c1104980ekfLJ;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        EventMapBuilder eventMapBuilder2 = (EventMapBuilder) eventMapBuilder.LJIJ();
        ICoinShareManagerService iCoinShareManagerService = LIZIZ;
        if (iCoinShareManagerService != null && (coinReplaceTaskDataLIZJ = iCoinShareManagerService.LIZJ()) != null && (c1104980ekfLJ = coinReplaceTaskDataLIZJ.LJ()) != null) {
            String str = "";
            if (eventMapBuilder2 != null) {
                String strLJIIIIZZ = c1104980ekfLJ.LJIIIIZZ();
                if (strLJIIIIZZ == null) {
                    strLJIIIIZZ = "";
                }
                eventMapBuilder2.appendParam("task_id", strLJIIIIZZ);
                String strLIZ = c1104980ekfLJ.LIZ();
                if (strLIZ != null) {
                    str = strLIZ;
                }
                eventMapBuilder2.appendParam("activity_name", str);
            }
        }
    }
}
