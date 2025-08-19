package X;

import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleBarConfig;
import com.bytedance.android.livesdk.link.model.IBattleDataScore;
import com.bytedance.android.livesdk.link.model.IBattleStarActivityGradeChange;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishExtra;
import com.bytedance.android.livesdk.link.model.IMultiTeamInfo;
import com.bytedance.android.livesdk.link.model.ISurvivalInfo;
import com.bytedance.android.livesdk.link.model.ITeamTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20912516lk {
    public static final /* synthetic */ int LJIILL = 0;
    public final InterfaceC20910516lQ LIZ;
    public final Map<String, IBattleUserInfo> LIZIZ;
    public final List<IBattleDataScore> LIZJ;
    public final Map<Long, IMultiTeamInfo> LIZLLL;
    public final long LJ;
    public final IBattleBarConfig LJFF;
    public final C20917316mW LJI;
    public final Map<String, IBattleStarActivityGradeChange> LJII;
    public final IBreakthroughInfo LJIIIIZZ;
    public final ISurvivalInfo LJIIIZ;
    public final ITeamTask LJIIJ;
    public final String LJIIJJI;
    public final Map<String, String> LJIIL;
    public final ILinkMicBattleFinishExtra LJIILIIL;
    public final IBattleAttachedInfo LJIILJJIL;

    public C20912516lk() {
        this(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, 32767);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20912516lk)) {
            return false;
        }
        C20912516lk c20912516lk = (C20912516lk) obj;
        return Intrinsics.areEqual(this.LIZ, c20912516lk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20912516lk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20912516lk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20912516lk.LIZLLL) && this.LJ == c20912516lk.LJ && Intrinsics.areEqual(this.LJFF, c20912516lk.LJFF) && Intrinsics.areEqual(this.LJI, c20912516lk.LJI) && Intrinsics.areEqual(this.LJII, c20912516lk.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20912516lk.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20912516lk.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20912516lk.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20912516lk.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c20912516lk.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c20912516lk.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c20912516lk.LJIILJJIL);
    }

    public final int hashCode() {
        InterfaceC20910516lQ interfaceC20910516lQ = this.LIZ;
        int iHashCode = (interfaceC20910516lQ == null ? 0 : interfaceC20910516lQ.hashCode()) * 31;
        Map<String, IBattleUserInfo> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<IBattleDataScore> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Map<Long, IMultiTeamInfo> map2 = this.LIZLLL;
        int iHashCode4 = map2 == null ? 0 : map2.hashCode();
        long j = this.LJ;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        IBattleBarConfig iBattleBarConfig = this.LJFF;
        int iHashCode5 = (i + (iBattleBarConfig == null ? 0 : iBattleBarConfig.hashCode())) * 31;
        C20917316mW c20917316mW = this.LJI;
        int iHashCode6 = (iHashCode5 + (c20917316mW == null ? 0 : c20917316mW.hashCode())) * 31;
        Map<String, IBattleStarActivityGradeChange> map3 = this.LJII;
        int iHashCode7 = (iHashCode6 + (map3 == null ? 0 : map3.hashCode())) * 31;
        IBreakthroughInfo iBreakthroughInfo = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (iBreakthroughInfo == null ? 0 : iBreakthroughInfo.hashCode())) * 31;
        ISurvivalInfo iSurvivalInfo = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (iSurvivalInfo == null ? 0 : iSurvivalInfo.hashCode())) * 31;
        ITeamTask iTeamTask = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (iTeamTask == null ? 0 : iTeamTask.hashCode())) * 31;
        String str = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map4 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (map4 == null ? 0 : map4.hashCode())) * 31;
        ILinkMicBattleFinishExtra iLinkMicBattleFinishExtra = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (iLinkMicBattleFinishExtra == null ? 0 : iLinkMicBattleFinishExtra.hashCode())) * 31;
        IBattleAttachedInfo iBattleAttachedInfo = this.LJIILJJIL;
        return iHashCode13 + (iBattleAttachedInfo != null ? iBattleAttachedInfo.hashCode() : 0);
    }

    public final long LIZ() {
        long duration;
        long jLIZ;
        InterfaceC20910516lQ interfaceC20910516lQ = this.LIZ;
        if (interfaceC20910516lQ == null) {
            return 0L;
        }
        interfaceC20910516lQ.setPunishDuration(C20892816iZ.LIZIZ(interfaceC20910516lQ));
        if (interfaceC20910516lQ.getPunishStartTimeMs() != 0) {
            duration = (interfaceC20910516lQ.getPunishDuration() * 1000) + interfaceC20910516lQ.getPunishStartTimeMs();
            jLIZ = C946800adX.LIZ();
        } else {
            duration = ((interfaceC20910516lQ.getDuration() + interfaceC20910516lQ.getPunishDuration()) * 1000) + interfaceC20910516lQ.getStartTimeMs();
            jLIZ = C946800adX.LIZ();
        }
        return duration - jLIZ;
    }

    public final String toString() {
        String strLJ;
        LinkedHashMap linkedHashMap;
        StringBuilder sb = new StringBuilder("PKStateInfo {battleSetting : ");
        InterfaceC20910516lQ interfaceC20910516lQ = this.LIZ;
        ArrayList arrayList = null;
        if (interfaceC20910516lQ != null) {
            strLJ = C20892816iZ.LJ(interfaceC20910516lQ);
        } else {
            strLJ = null;
        }
        sb.append(strLJ);
        sb.append(", battleUserInfoMap : ");
        Map<String, IBattleUserInfo> map = this.LIZIZ;
        if (map != null) {
            linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), C268160AWd.LIZ((IBattleUserInfo) entry.getValue()));
            }
        } else {
            linkedHashMap = null;
        }
        sb.append(linkedHashMap);
        sb.append(", battleScorePairList : ");
        List<IBattleDataScore> list = this.LIZJ;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(C20880816gd.LIZ((IBattleDataScore) it2.next()));
            }
        }
        sb.append(arrayList);
        sb.append(", multiPKTeam : ");
        sb.append(this.LIZLLL);
        sb.append(", finished : ");
        sb.append(this.LJ);
        return sb.toString();
    }

    public C20912516lk(InterfaceC20910516lQ interfaceC20910516lQ, Map map, List list, Map map2, long j, IBattleBarConfig iBattleBarConfig, C20917316mW c20917316mW, Map map3, IBreakthroughInfo iBreakthroughInfo, ISurvivalInfo iSurvivalInfo, ITeamTask iTeamTask, String str, Map map4, ILinkMicBattleFinishExtra iLinkMicBattleFinishExtra, IBattleAttachedInfo iBattleAttachedInfo, int i) {
        List list2 = list;
        Map map5 = map;
        long j2 = j;
        Map map6 = map2;
        C20917316mW c20917316mW2 = c20917316mW;
        IBattleBarConfig iBattleBarConfig2 = iBattleBarConfig;
        ISurvivalInfo iSurvivalInfo2 = iSurvivalInfo;
        IBreakthroughInfo iBreakthroughInfo2 = iBreakthroughInfo;
        Map map7 = map3;
        Map map8 = map4;
        String str2 = str;
        ITeamTask iTeamTask2 = iTeamTask;
        IBattleAttachedInfo iBattleAttachedInfo2 = iBattleAttachedInfo;
        ILinkMicBattleFinishExtra iLinkMicBattleFinishExtra2 = iLinkMicBattleFinishExtra;
        InterfaceC20910516lQ interfaceC20910516lQ2 = (i & 1) != 0 ? null : interfaceC20910516lQ;
        map5 = (i & 2) != 0 ? null : map5;
        list2 = (i & 4) != 0 ? null : list2;
        map6 = (i & 8) != 0 ? null : map6;
        j2 = (i & 16) != 0 ? 0L : j2;
        iBattleBarConfig2 = (i & 32) != 0 ? null : iBattleBarConfig2;
        c20917316mW2 = (i & 64) != 0 ? null : c20917316mW2;
        map7 = (i & 128) != 0 ? null : map7;
        iBreakthroughInfo2 = (i & 256) != 0 ? null : iBreakthroughInfo2;
        iSurvivalInfo2 = (i & 512) != 0 ? null : iSurvivalInfo2;
        iTeamTask2 = (i & 1024) != 0 ? null : iTeamTask2;
        str2 = (i & 2048) != 0 ? null : str2;
        map8 = (i & 4096) != 0 ? null : map8;
        iLinkMicBattleFinishExtra2 = (i & 8192) != 0 ? null : iLinkMicBattleFinishExtra2;
        iBattleAttachedInfo2 = (i & 16384) != 0 ? null : iBattleAttachedInfo2;
        this.LIZ = interfaceC20910516lQ2;
        this.LIZIZ = map5;
        this.LIZJ = list2;
        this.LIZLLL = map6;
        this.LJ = j2;
        this.LJFF = iBattleBarConfig2;
        this.LJI = c20917316mW2;
        this.LJII = map7;
        this.LJIIIIZZ = iBreakthroughInfo2;
        this.LJIIIZ = iSurvivalInfo2;
        this.LJIIJ = iTeamTask2;
        this.LJIIJJI = str2;
        this.LJIIL = map8;
        this.LJIILIIL = iLinkMicBattleFinishExtra2;
        this.LJIILJJIL = iBattleAttachedInfo2;
    }
}
