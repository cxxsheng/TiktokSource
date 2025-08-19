package X;

import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1614706Du {
    public static ElementConstraint LIZ(C1567205y7 layerContext) {
        int iLJIIIIZZ;
        DataCenter dataCenter;
        IVSPlayerService iVSPlayerService;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        float f;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJm1;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        int iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dbe);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, layerContext.getDataCenter(), 0L, 2);
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162204ZtJm1 = roomContextLIZLLL2.jm1()) != null && interfaceC1162204ZtJm1.getValue().booleanValue() && C668970Q5s.LJJIZ()) {
            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b58);
        } else if (C1618306Fe.LJII(layerContext)) {
            if (C1618306Fe.LJIIIIZZ(layerContext)) {
                iLJIIIIZZ2 = 0;
            }
            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b18);
        } else if (C1618306Fe.LJIIL(layerContext) && C1618306Fe.LJIILL(layerContext) && (dataCenter = layerContext.getDataCenter()) != null && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter)) != null && (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter)) != null && (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
            int i = C1614806Dv.LIZLLL;
            if (roomContextLIZLLL != null) {
                f = roomContextLIZLLL.P;
            } else {
                f = 0.0f;
            }
            iLJIIIIZZ = i + C1621630sBy.LIZJ(f);
        } else {
            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(C1808606vx.LIZ(Boolean.valueOf(C1618306Fe.LIZJ(layerContext))));
        }
        if (PadConfigUtils.LIZJ()) {
            iLJIIIIZZ += C1621630sBy.LIZJ(8.0f);
        }
        ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
        ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
        elementConstraint.LJ(side, side, UtilityKotlinExtentionsKt.LJIIJJI(iLJIIIIZZ2));
        ElementConstraint.Side side2 = ElementConstraint.Side.BOTTOM;
        elementConstraint.LJ(side2, side2, UtilityKotlinExtentionsKt.LJIIJJI(iLJIIIIZZ));
        return elementConstraint;
    }
}
