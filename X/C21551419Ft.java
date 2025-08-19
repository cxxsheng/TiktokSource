package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.ies.android.base.runtime.depend.IUserDepend;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21551419Ft {
    public static IRoomState LIZIZ;
    public static boolean LIZLLL;
    public static AbstractC21550019Ff LIZ = C21550119Fg.LIZ;
    public static String LIZJ = "";
    public static final List<InterfaceC21551719Fw> LJ = new ArrayList();

    public static boolean LIZ() {
        AbstractC21550019Ff abstractC21550019Ff = LIZ;
        if (!(abstractC21550019Ff instanceof C21550519Fk)) {
            return true;
        }
        Intrinsics.checkNotNull(abstractC21550019Ff, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live_ad.lottery.model.LotteryState.Show");
        return !Intrinsics.areEqual(LIZJ, ((C21550519Fk) abstractC21550019Ff).LIZ.LJFF());
    }

    public static Map LIZIZ() {
        Map<String, String> reportParams;
        String userId;
        IRoomState iRoomState = LIZIZ;
        if (iRoomState != null && (reportParams = iRoomState.getReportParams()) != null) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(reportParams);
            if (mutableMap != null) {
                mutableMap.put("request_page", "ad_icon");
                IUserDepend iUserDepend = C1544500qBZ.LJIIJ;
                if (iUserDepend == null || (userId = iUserDepend.getUserId()) == null) {
                    userId = "";
                }
                mutableMap.put("user_id", userId);
            }
            return mutableMap;
        }
        return null;
    }

    public static void LIZJ(AbstractC21550019Ff state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if ((state instanceof C21550519Fk) && (LIZ instanceof C21550519Fk)) {
            String strLJFF = ((C21550519Fk) state).LIZ.LJFF();
            AbstractC21550019Ff abstractC21550019Ff = LIZ;
            Intrinsics.checkNotNull(abstractC21550019Ff, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live_ad.lottery.model.LotteryState.Show");
            String strLJFF2 = ((C21550519Fk) abstractC21550019Ff).LIZ.LJFF();
            if (!TextUtils.isEmpty(strLJFF2) && TextUtils.equals(strLJFF2, strLJFF)) {
                return;
            }
        }
        LIZ = state;
        Iterator it = ((ArrayList) LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC21551719Fw) it.next()).LJJI(LIZ);
        }
    }
}
