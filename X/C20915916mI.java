package X;

import com.bytedance.android.livesdk.link.model.IBattleBarConfig;
import com.bytedance.android.livesdk.link.model.IBattleDataScore;
import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.IBattleStarActivityGradeChange;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishExtra;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.link.model.IMultiTeamInfo;
import com.bytedance.android.livesdk.link.model.ISurvivalInfo;
import com.bytedance.android.livesdk.link.model.ITeamTask;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20915916mI {
    public static C20912516lk LIZ(IBattleStatsMeta iBattleStatsMeta) {
        IBattleBarConfig barConfig;
        long finished;
        List list;
        Map map;
        if (iBattleStatsMeta != null) {
            IBattleDataSetting battleSetting = iBattleStatsMeta.getBattleSetting();
            List<IBattleDataScore> battleScorePairList = iBattleStatsMeta.getBattleScorePairList();
            Map<Long, IMultiTeamInfo> multiPkTeam = iBattleStatsMeta.getMultiPkTeam();
            IBattleDataSetting battleSetting2 = iBattleStatsMeta.getBattleSetting();
            Map map2 = null;
            if (battleSetting2 != null) {
                barConfig = battleSetting2.getBarConfig();
            } else {
                barConfig = null;
            }
            C20917316mW c20917316mW = new C20917316mW(iBattleStatsMeta.getSkinType(), iBattleStatsMeta.getSkinConfig());
            ITeamTask teamTask = iBattleStatsMeta.getTeamTask();
            String teamTaskJson = iBattleStatsMeta.getTeamTaskJson();
            IBreakthroughInfo breakthroughInfo = iBattleStatsMeta.getBreakthroughInfo();
            Map<String, IBattleUserInfo> battleUserInfoMap = iBattleStatsMeta.getBattleUserInfoMap();
            ISurvivalInfo survivalInfo = iBattleStatsMeta.getSurvivalInfo();
            IBattleDataSetting battleSetting3 = iBattleStatsMeta.getBattleSetting();
            if (battleSetting3 != null) {
                finished = battleSetting3.getFinished();
            } else {
                finished = 0;
            }
            Map<String, String> mapLIZ = C0Q6H.LIZ(iBattleStatsMeta.getEventTrackingInfo());
            if (battleScorePairList != null) {
                list = CollectionsKt___CollectionsKt.toList(battleScorePairList);
            } else {
                list = null;
            }
            if (multiPkTeam != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(multiPkTeam.size()));
                Iterator<T> it = multiPkTeam.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap.put(Long.valueOf(((Number) entry.getKey()).longValue()), entry.getValue());
                }
                map = MapsKt__MapsKt.toMap(linkedHashMap);
            } else {
                map = null;
            }
            if (battleUserInfoMap != null) {
                map2 = MapsKt__MapsKt.toMap(battleUserInfoMap);
            }
            return new C20912516lk(battleSetting, map2, list, map, finished, barConfig, c20917316mW, null, breakthroughInfo, survivalInfo, teamTask, teamTaskJson, mapLIZ, null, null, 24704);
        }
        return new C20912516lk(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, 32767);
    }

    public static C20912516lk LIZIZ(ILinkMicBattleFinishMessage battleFinishMessage, IBattleBarConfig iBattleBarConfig, C20917316mW c20917316mW) {
        Map map;
        Intrinsics.checkNotNullParameter(battleFinishMessage, "battleFinishMessage");
        IBattleMessageSetting battleSetting = battleFinishMessage.getBattleSetting();
        List<IBattleDataScore> battleScorePairList = battleFinishMessage.getBattleScorePairList();
        Map<String, IBattleUserInfo> battleUserInfoMap = battleFinishMessage.getBattleUserInfoMap();
        Map<String, IBattleStarActivityGradeChange> gradeChanges = battleFinishMessage.getGradeChanges();
        IBreakthroughInfo breakthroughInfo = battleFinishMessage.getBreakthroughInfo();
        ISurvivalInfo survivalInfo = battleFinishMessage.getSurvivalInfo();
        Map<String, String> mapLIZ = C0Q6H.LIZ(battleFinishMessage.getEventTrackingInfo());
        ILinkMicBattleFinishExtra battleFinishExtra = battleFinishMessage.getBattleFinishExtra();
        List list = CollectionsKt___CollectionsKt.toList(battleScorePairList);
        Map map2 = null;
        if (battleUserInfoMap != null) {
            map = MapsKt__MapsKt.toMap(battleUserInfoMap);
        } else {
            map = null;
        }
        if (gradeChanges != null) {
            map2 = MapsKt__MapsKt.toMap(gradeChanges);
        }
        return new C20912516lk(battleSetting, map, list, null, 0L, iBattleBarConfig, c20917316mW, map2, breakthroughInfo, survivalInfo, null, null, mapLIZ, battleFinishExtra, null, 19480);
    }
}
