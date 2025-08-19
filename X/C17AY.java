package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.multianchor.pk.team.TeamStatus;
import com.bytedance.android.livesdk.link.model.IBattleBarConfig;
import com.bytedance.android.livesdk.link.model.IBattleDataScore;
import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.android.livesdk.link.model.IBattleMessageScore;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IMultiTeamInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17AY, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17AY {
    public final C21031517Bu LIZ;
    public final C268150AWc LIZIZ;

    public C17AY(C21031517Bu scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = scope;
        this.LIZIZ = C268150AWc.LIZ;
    }

    public static void LIZ(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mul1.f.br.res42.fee179", "gcolsaf", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final Map<String, Long> LJFF(IBattleStatsMeta meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        C268150AWc c268150AWc = this.LIZIZ;
        Map<Long, IMultiTeamInfo> multiPkTeam = meta.getMultiPkTeam();
        c268150AWc.getClass();
        return C268150AWc.LIZIZ(multiPkTeam);
    }

    public final C21026917Aa LIZIZ(IBattleStatsMeta meta) {
        Map<String, ? extends C17DN> mapLIZIZ;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(meta, "meta");
        C21026917Aa c21026917Aa = new C21026917Aa();
        c21026917Aa.LIZ = LJFF(meta);
        c21026917Aa.LIZIZ = LIZLLL(meta.getBattleScorePairList(), LJFF(meta));
        c21026917Aa.LIZJ = LIZJ(meta.getBattleScorePairList(), LJFF(meta));
        List<IBattleDataScore> battleScorePairList = meta.getBattleScorePairList();
        Integer numValueOf = null;
        if (battleScorePairList == null) {
            mapLIZIZ = null;
        } else {
            mapLIZIZ = new C20920516n2(C21036617Dt.LIZIZ, C21036517Ds.LIZIZ, C21036417Dr.LIZIZ).LIZIZ(battleScorePairList);
        }
        c21026917Aa.LIZLLL = mapLIZIZ;
        IBattleDataSetting battleSetting = meta.getBattleSetting();
        if (battleSetting != null) {
            boolValueOf = Boolean.valueOf(battleSetting.getPunishOptimizeOn());
        } else {
            boolValueOf = null;
        }
        c21026917Aa.LJ = boolValueOf;
        IBattleDataSetting battleSetting2 = meta.getBattleSetting();
        if (battleSetting2 != null) {
            numValueOf = Integer.valueOf((int) RangesKt___RangesKt.coerceAtMost(battleSetting2.get_bloodDisplayDuration(), C20892816iZ.LIZIZ(battleSetting2)));
        }
        c21026917Aa.LJFF = numValueOf;
        LJI(c21026917Aa, meta.getBattleSetting());
        return c21026917Aa;
    }

    public static void LJI(C21026917Aa c21026917Aa, InterfaceC20910516lQ interfaceC20910516lQ) {
        IBattleBarConfig barConfig;
        String rightColor = null;
        if (interfaceC20910516lQ != null && (barConfig = interfaceC20910516lQ.getBarConfig()) != null && barConfig.getLeftColor().length() != 0 && barConfig.getRightColor().length() != 0 && barConfig.getLeftScoreViewColor().length() != 0 && barConfig.getRightScoreViewColor().length() != 0) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(barConfig.getLeftColor());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(barConfig.getRightColor());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(barConfig.getLeftScoreViewColor());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(barConfig.getRightScoreViewColor());
                LIZ(barConfig.getLeftColor());
                if (barConfig != null) {
                    rightColor = barConfig.getRightColor();
                }
                LIZ(rightColor);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.lin.mo.iba2", "val5teapk", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final Map LIZLLL(List list, Map map) {
        IBaseUser owner;
        String strLIZ;
        IRoom iRoom = this.LIZ.LIZJ;
        HashMap map2 = null;
        if (iRoom != null && (owner = iRoom.getOwner()) != null && (strLIZ = C1639270seQ.LIZ(owner)) != null && list != null && map != null) {
            map2 = new HashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC20899116ja interfaceC20899116ja = (InterfaceC20899116ja) it.next();
                String strLIZ2 = C20884216hB.LIZ(interfaceC20899116ja);
                if (strLIZ2 != null) {
                    C21027317Ae c21027317Ae = new C21027317Ae();
                    LJ(strLIZ, strLIZ2, map);
                    interfaceC20899116ja.getScoreText();
                    c21027317Ae.LIZ = Integer.valueOf((int) C20884216hB.LIZIZ(interfaceC20899116ja));
                    map2.put(strLIZ2, c21027317Ae);
                }
            }
        }
        return map2;
    }

    public final C21027117Ac LIZJ(List list, Map map) {
        IRoom iRoom;
        IBaseUser owner;
        String strLIZ;
        int multiPkTeamScore;
        if (map != null && list != null && (iRoom = this.LIZ.LIZJ) != null && (owner = iRoom.getOwner()) != null && (strLIZ = C1639270seQ.LIZ(owner)) != null) {
            Iterator it = list.iterator();
            InterfaceC20899116ja interfaceC20899116ja = null;
            InterfaceC20899116ja interfaceC20899116ja2 = null;
            while (it.hasNext()) {
                InterfaceC20899116ja interfaceC20899116ja3 = (InterfaceC20899116ja) it.next();
                if (Intrinsics.areEqual(C20884216hB.LIZ(interfaceC20899116ja3), strLIZ)) {
                    interfaceC20899116ja = interfaceC20899116ja3;
                }
                if (LJ(strLIZ, C20884216hB.LIZ(interfaceC20899116ja3), map) == TeamStatus.RIGHT) {
                    interfaceC20899116ja2 = interfaceC20899116ja3;
                }
            }
            if (interfaceC20899116ja != null) {
                C21027117Ac c21027117Ac = new C21027117Ac();
                c21027117Ac.LIZIZ = Integer.valueOf((int) interfaceC20899116ja.getMultiPkTeamScore());
                if (interfaceC20899116ja2 != null) {
                    multiPkTeamScore = (int) interfaceC20899116ja2.getMultiPkTeamScore();
                } else {
                    multiPkTeamScore = 0;
                }
                c21027117Ac.LIZJ = Integer.valueOf(multiPkTeamScore);
                Boolean boolValueOf = Boolean.valueOf(interfaceC20899116ja.isMultiPkTeamRelativeText());
                c21027117Ac.LIZ = boolValueOf;
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    interfaceC20899116ja.getMultiPkTeamScoreText();
                }
                Boolean bool = c21027117Ac.LIZ;
                Boolean bool2 = Boolean.FALSE;
                if (Intrinsics.areEqual(bool, bool2)) {
                    interfaceC20899116ja.getMultiPkTeamScoreText();
                }
                if (Intrinsics.areEqual(c21027117Ac.LIZ, bool2) && interfaceC20899116ja2 != null) {
                    interfaceC20899116ja2.getMultiPkTeamScoreText();
                }
                if (interfaceC20899116ja instanceof IBattleMessageScore) {
                    ((IBattleMessageScore) interfaceC20899116ja).getCurAddScoreText();
                    ((IBattleMessageScore) interfaceC20899116ja).getBuffScoreRatio();
                }
                System.currentTimeMillis();
                return c21027117Ac;
            }
        }
        return null;
    }

    public static TeamStatus LJ(String str, String str2, Map userIdToTeamId) {
        Intrinsics.checkNotNullParameter(userIdToTeamId, "userIdToTeamId");
        Long l = (Long) userIdToTeamId.get(str);
        Long l2 = (Long) userIdToTeamId.get(str2);
        if (l != null && l.longValue() != 0 && l2 != null && l2.longValue() != 0) {
            if (Intrinsics.areEqual(l2, l)) {
                return TeamStatus.LEFT;
            }
            return TeamStatus.RIGHT;
        }
        return null;
    }
}
