package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.link.model.IBattleDataScore;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.17AZ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17AZ {
    public static C21027017Ab LIZIZ(IBattleStatsMeta iBattleStatsMeta) {
        Map<String, C21027217Ad> mapLIZ;
        Map<String, ? extends C17DN> mapLIZ2 = null;
        if (iBattleStatsMeta == null) {
            mapLIZ = null;
        } else {
            mapLIZ = LIZ(iBattleStatsMeta.getBattleScorePairList());
            List<IBattleDataScore> battleScorePairList = iBattleStatsMeta.getBattleScorePairList();
            if (battleScorePairList != null) {
                mapLIZ2 = new C20920516n2(C21036617Dt.LIZIZ, C21036517Ds.LIZIZ, C21036417Dr.LIZIZ).LIZ(battleScorePairList);
            }
        }
        C21027017Ab c21027017Ab = new C21027017Ab();
        c21027017Ab.LIZ = mapLIZ;
        c21027017Ab.LIZIZ = mapLIZ2;
        return c21027017Ab;
    }

    public static Map LIZ(List list) {
        if (list == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC20899116ja interfaceC20899116ja = (InterfaceC20899116ja) it.next();
            String strLIZ = C20884216hB.LIZ(interfaceC20899116ja);
            if (strLIZ != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    TextUtils.equals(((InterfaceC20899116ja) it2.next()).getScoreText(), "0");
                }
                if (interfaceC20899116ja.isHugeRewardPk()) {
                    interfaceC20899116ja.getScoreRelativeText();
                } else {
                    interfaceC20899116ja.getScoreText();
                }
                if (!interfaceC20899116ja.isHugeRewardPk()) {
                    interfaceC20899116ja.getScoreRelativeText();
                }
                C21027217Ad c21027217Ad = new C21027217Ad();
                interfaceC20899116ja.getBattleRank();
                interfaceC20899116ja.isHugeRewardPk();
                interfaceC20899116ja.getScoreText();
                c21027217Ad.LIZ = Integer.valueOf((int) C20884216hB.LIZIZ(interfaceC20899116ja));
                map.put(strLIZ, c21027217Ad);
            }
        }
        return map;
    }
}
