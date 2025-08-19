package X;

import com.bytedance.android.livesdk.link.model.IBattleDataScore;
import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16fR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20873416fR {
    public static final String LIZ(IBattleStatsMeta iBattleStatsMeta) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(iBattleStatsMeta, "<this>");
        StringBuilder sb = new StringBuilder("BattleStatsMeta{channelId=");
        sb.append(iBattleStatsMeta.getChannelId());
        sb.append(", battleSetting=");
        IBattleDataSetting battleSetting = iBattleStatsMeta.getBattleSetting();
        ArrayList arrayList = null;
        if (battleSetting != null) {
            strLIZ = C20892616iX.LIZ(battleSetting);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(", battleScores=");
        List<IBattleDataScore> battleScorePairList = iBattleStatsMeta.getBattleScorePairList();
        if (battleScorePairList != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(battleScorePairList, 10));
            Iterator<T> it = battleScorePairList.iterator();
            while (it.hasNext()) {
                arrayList.add(C20880816gd.LIZ((IBattleDataScore) it.next()));
            }
        }
        sb.append(arrayList);
        sb.append(", multiPkTeam=");
        sb.append(iBattleStatsMeta.getMultiPkTeam());
        sb.append('}');
        return sb.toString();
    }
}
