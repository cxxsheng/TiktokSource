package X;

import com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage;
import com.bytedance.android.livesdk.link.model.IMvpListInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2528309ok {
    public static final List<IMvpListInfo> LIZ(ILinkMicArmiesMessage iLinkMicArmiesMessage) {
        Intrinsics.checkNotNullParameter(iLinkMicArmiesMessage, "<this>");
        ArrayList arrayList = new ArrayList();
        if (iLinkMicArmiesMessage.getUserArmiesList().isEmpty()) {
            return null;
        }
        for (ILinkMicArmiesMessage.IUserArmies iUserArmies : iLinkMicArmiesMessage.getUserArmiesList()) {
            IMvpListInfo iMvpListInfo = (IMvpListInfo) ((FlexModel) C21248617yr.LIZLLL(IMvpListInfo.class));
            ArrayList arrayList2 = new ArrayList();
            for (ILinkMicArmiesMessage.IUserArmies.IUserArmy iUserArmy : iUserArmies.getUserArmies()) {
                IMvpListInfo.IMvpExtra iMvpExtra = (IMvpListInfo.IMvpExtra) ((FlexModel) C21248617yr.LIZLLL(IMvpListInfo.IMvpExtra.class));
                iMvpExtra.setUserId(iUserArmy.getUserId());
                iMvpExtra.setScore(iUserArmy.getScore());
                iMvpExtra.setNickname(iUserArmy.getNickname());
                iMvpExtra.setAvatar(iUserArmy.getAvatar());
                arrayList2.add(iMvpExtra);
            }
            iMvpListInfo.setRankList(arrayList2);
            arrayList.add(iMvpListInfo);
        }
        return arrayList;
    }
}
