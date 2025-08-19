package X;

import com.bytedance.android.live.api.IFansClubData;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserBadge;
import com.bytedance.android.live.profit.fansclub.FansClubUserStatus;
import com.bytedance.android.live.profit.fansclub.GuardStatus;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17X6, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17X6 {
    public static final C17X1 LIZIZ(IFansClubData iFansClubData) {
        C296130BcO c296130BcO;
        IImageModel toShowIcon;
        Intrinsics.checkNotNullParameter(iFansClubData, "<this>");
        String clubName = iFansClubData.getClubName();
        String str = "";
        if (clubName == null) {
            clubName = "";
        }
        int level = iFansClubData.getLevel();
        C21086617Wz c21086617WzLIZ = LIZ(iFansClubData.getUserFansClubStatus(), iFansClubData.getUserGuardStatus());
        IUserBadge badge = iFansClubData.getBadge();
        C17X0 c17x0 = null;
        if (badge != null && (toShowIcon = badge.getToShowIcon()) != null) {
            String title = badge.getTitle();
            if (title != null) {
                str = title;
            }
            c296130BcO = new C296130BcO(toShowIcon, str);
        } else {
            c296130BcO = null;
        }
        if (iFansClubData.getUserGuardStatus() > 0) {
            c17x0 = new C17X0(iFansClubData.getUserGuardStatus(), iFansClubData.getGuardExpiredTime(), 6);
        }
        return new C17X1(clubName, level, c21086617WzLIZ, c296130BcO, c17x0, false, null);
    }

    public static final C17X2 LIZJ(C0AR6 c0ar6) {
        C17X1 c17x1LIZIZ;
        C17X1 c17x1LIZIZ2;
        IFansClubData iFansClubData;
        IFansClubData iFansClubData2;
        IFansClubData data = c0ar6.getData();
        C17X1 c17x1LIZIZ3 = null;
        if (data != null) {
            c17x1LIZIZ = LIZIZ(data);
        } else {
            c17x1LIZIZ = null;
        }
        Map<Integer, ? extends IFansClubData> preferData = c0ar6.getPreferData();
        if (preferData != null && (iFansClubData2 = preferData.get(0)) != null) {
            c17x1LIZIZ2 = LIZIZ(iFansClubData2);
        } else {
            c17x1LIZIZ2 = null;
        }
        Map<Integer, ? extends IFansClubData> preferData2 = c0ar6.getPreferData();
        if (preferData2 != null && (iFansClubData = preferData2.get(1)) != null) {
            c17x1LIZIZ3 = LIZIZ(iFansClubData);
        }
        return new C17X2(c17x1LIZIZ, c17x1LIZIZ2, c17x1LIZIZ3, true);
    }

    public static final C21086617Wz LIZ(int i, int i2) {
        FansClubUserStatus.Companion.getClass();
        FansClubUserStatus fansClubUserStatus = FansClubUserStatus.Active;
        if (i != fansClubUserStatus.getValue()) {
            fansClubUserStatus = FansClubUserStatus.Inactive;
            if (i != fansClubUserStatus.getValue()) {
                fansClubUserStatus = FansClubUserStatus.Unknown;
            }
        }
        GuardStatus.Companion.getClass();
        GuardStatus guardStatus = GuardStatus.NoGuard;
        if (i2 != guardStatus.getValue()) {
            guardStatus = GuardStatus.ActiveGuard;
            if (i2 != guardStatus.getValue()) {
                guardStatus = GuardStatus.InactiveGuard;
                if (i2 != guardStatus.getValue()) {
                    guardStatus = GuardStatus.NotParticipateGuard;
                }
            }
        }
        return new C21086617Wz(fansClubUserStatus, guardStatus);
    }
}
