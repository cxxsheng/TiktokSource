package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06sI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1785906sI {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(long j, DataCenter dataCenter) {
        InterfaceC1162204Zt<PaidSceneState> interfaceC1162204ZtNg;
        PaidSceneState value;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LIZ(dataCenter) && C07NN.LIZLLL(dataCenter).LIZJ().LJIIIZ(j, DataCenterExtensionsKt.room(dataCenter)) && !C07NN.LIZLLL(dataCenter).wg(j)) {
            return false;
        }
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI2 != null && interfaceC1876707GoLJIIJJI2.LIZ(dataCenter)) {
            C07PA c07paLIZLLL = C07NN.LIZLLL(dataCenter);
            PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_PRIVILEGE_CAMERA;
            if (c07paLIZLLL.mg(paidSceneEnum) && ((interfaceC1162204ZtNg = C07NN.LIZLLL(dataCenter).ng(paidSceneEnum)) == null || (value = interfaceC1162204ZtNg.getValue()) == null || !value.hasBuyTicket())) {
                return false;
            }
        }
        return true;
    }
}
