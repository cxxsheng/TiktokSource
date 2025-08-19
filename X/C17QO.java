package X;

import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.recharge.nopassword.NoPasswordScene;
import com.bytedance.android.live.recharge.util.SendGiftNoBalanceScene;
import com.bytedance.android.live.revlink.api.ILinkService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.17QO, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17QO {
    public static final boolean LIZIZ() {
        ILinkService iLinkService = (ILinkService) C1486800ogV.LIZ(ILinkService.class);
        InterfaceC1647280srL pkService = iLinkService.getPkService();
        InterfaceC20898516jU interfaceC20898516jULJIILL = iLinkService.getMultiAnchorService().LJIILL();
        if (pkService.LJII() != RevPkState.PK || pkService.LJJLI() || (interfaceC20898516jULJIILL != null && interfaceC20898516jULJIILL.xi())) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(C21155217jn c21155217jn) {
        String str;
        if (c21155217jn != null) {
            str = c21155217jn.LIZIZ;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, NoPasswordScene.SCENE_FANS_CLUB_JOIN.getValue());
    }

    public static final boolean LIZ(C21155217jn c21155217jn) {
        Object objInvoke;
        C21150017ix c21150017ix;
        C1647620srt c1647620srt;
        if (c21155217jn != null && (c21150017ix = c21155217jn.LJIIIZ) != null && (c1647620srt = c21150017ix.LJI) != null) {
            C1647690ss0 c1647690ss0 = c1647620srt.b;
            KProperty<Object> property = C1647620srt.d[0];
            c1647690ss0.getClass();
            Intrinsics.checkNotNullParameter(property, "property");
            objInvoke = c1647620srt.get(c1647690ss0.LIZ);
            if (objInvoke == null) {
                objInvoke = c1647690ss0.LIZIZ.invoke();
            }
        } else {
            objInvoke = null;
        }
        return Intrinsics.areEqual(objInvoke, SendGiftNoBalanceScene.FANS_CLUB_LIGHT_BOARD.getSceneName());
    }
}
