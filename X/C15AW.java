package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.FamiliarAndNoticeDiffDefaultImpl;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarAndNoticeDuoShanDiffService;
import com.ss.android.ugc.aweme.socialnotice.expriment.MineDanmakuNoticeAB;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueStore;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.15AW, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15AW {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ() {
        ArrayList arrayList = new ArrayList();
        Lazy lazy = NoticeConstantsHelper.LIZ;
        arrayList.add(new C2241861Ci5(520, R.string.__res_0x7f110b4e, R.drawable.__res_0x7f080957));
        C1387840m6t.LIZ.getClass();
        if (((Boolean) MineDanmakuNoticeAB.LIZ.getValue()).booleanValue()) {
            arrayList.add(new C2241861Ci5(-102, R.string.__res_0x7f110b4c, R.drawable.__res_0x7f080958));
        }
        return arrayList;
    }

    public static List LIZIZ(boolean z) {
        boolean z2;
        int i;
        int i2;
        IFamiliarAndNoticeDuoShanDiffService iFamiliarAndNoticeDuoShanDiffServiceLIZIZ;
        Boolean bool;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2241861Ci5(NoticeConstantsHelper.LJII(), R.string.__res_0x7f1163cd, R.drawable.__res_0x7f080953));
        C205139158s c205139158s = C205139158s.LIZIZ;
        if (c205139158s.LIZIZ().LIZIZ()) {
            InteractiveGroupValueStore.LIZ.getClass();
            arrayList.add(new C2241861Ci5(InteractiveGroupValueStore.LIZ("24"), R.string.__res_0x7f1163d2, R.drawable.__res_0x7f080959));
        }
        if (AnonymousClass0187.LIZ == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            arrayList.add(new C2241861Ci5(NoticeConstantsHelper.LJIIIIZZ(), R.string.__res_0x7f110b2f, R.drawable.__res_0x7f08095b));
        } else {
            if (z) {
                i = R.string.__res_0x7f1163d4;
            } else {
                i = R.string.__res_0x7f1163d3;
            }
            arrayList.add(new C2241861Ci5(NoticeConstantsHelper.LJIIIIZZ(), i, R.drawable.__res_0x7f08095b));
        }
        int iLJ = NoticeConstantsHelper.LJ();
        if (z) {
            i2 = R.string.__res_0x7f110bb0;
        } else {
            i2 = R.string.__res_0x7f110baf;
        }
        arrayList.add(new C2241861Ci5(iLJ, i2, R.drawable.__res_0x7f080954));
        arrayList.add(new C2241861Ci5(NoticeConstantsHelper.LJFF(), R.string.__res_0x7f1163d8, R.drawable.__res_0x7f080956));
        arrayList.add(new C2241861Ci5(-101, R.string.__res_0x7f1163d5, R.drawable.__res_0x7f080955));
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarAndNoticeDuoShanDiffService.class, false);
        if (serviceFromMap != null) {
            iFamiliarAndNoticeDuoShanDiffServiceLIZIZ = (IFamiliarAndNoticeDuoShanDiffService) serviceFromMap;
        } else {
            iFamiliarAndNoticeDuoShanDiffServiceLIZIZ = FamiliarAndNoticeDiffDefaultImpl.LIZIZ();
        }
        if (iFamiliarAndNoticeDuoShanDiffServiceLIZIZ != null) {
            iFamiliarAndNoticeDuoShanDiffServiceLIZIZ.LIZ();
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        if (!C0G0D.LIZLLL(bool)) {
            arrayList.addAll(LIZ());
        }
        if (NoticeConstantsHelper.LIZIZ() != -1 && !C205133158m.LIZ() && !c205139158s.isBlockIncentiveSendEntrance()) {
            arrayList.add(new C2241861Ci5(NoticeConstantsHelper.LIZIZ(), R.string.__res_0x7f11427b, R.drawable.__res_0x7f08095a));
        }
        return arrayList;
    }
}
