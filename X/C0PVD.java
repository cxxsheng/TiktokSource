package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PVD, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0PVD {
    public abstract void LIZJ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY);

    public abstract void LJFF(C0PV8 c0pv8);

    public abstract void LJI(C0PV8 c0pv8, JSONObject jSONObject);

    public abstract void LJII(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY);

    public void LJIIIIZZ() {
    }

    public static boolean LJ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        return Intrinsics.areEqual(currentUserIdStr, userId);
    }

    public static boolean LIZLLL(KtvMusic ktvMusic) {
        String idString;
        OrderInfo orderInfoLJJ;
        InteractiveSongUserInfo interactiveSongUserInfo;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        if (ktvMusic == null || (orderInfoLJJ = ktvMusic.LJJ()) == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
            idString = "";
        }
        return Intrinsics.areEqual(currentUserIdStr, idString);
    }
}
