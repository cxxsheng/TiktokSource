package X;

import android.os.CountDownTimer;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.pk.feedview.bridge.FeedPkBridgePresenter;
import com.bytedance.android.live.revlink.impl.pk.feedview.frame.ModeType;
import com.bytedance.android.livesdk.link.model.IAnchorEffect;
import com.bytedance.android.livesdk.link.model.IBattleBarConfig;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleDataScore;
import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.android.livesdk.link.model.IBattleEffectContainerMessage;
import com.bytedance.android.livesdk.link.model.IBattleEffectInfo;
import com.bytedance.android.livesdk.link.model.IBattleMessageScore;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IBattleStatsResult;
import com.bytedance.android.livesdk.link.model.IBattleTitleConfig;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.android.livesdk.link.model.IEffectInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17An, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21028217An implements C17EP, C17EO, InterfaceC21033917Cs, C17EN {
    public final C21028317Ao LIZ;
    public final C17BI LIZIZ;
    public final FeedPkBridgePresenter LIZJ;
    public IRoom LIZLLL;
    public boolean LJ;
    public final MutableLiveData<Integer> LJFF;
    public final MutableLiveData<AbstractC21034217Cv> LJI;
    public final MutableLiveData<C20965616uJ> LJII;
    public final MutableLiveData<String> LJIIIIZZ;
    public final MutableLiveData<AbstractC20962916ts> LJIIIZ;
    public final MutableLiveData<String> LJIIJ;
    public final MutableLiveData<String> LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public C17BV LJIILJJIL;
    public C17BW LJIILL;
    public final LinkedList<IEffectInfo> LJIILLIIL;
    public final LinkedList<IEffectInfo> LJIIZILJ;
    public final C21030017Bf LJIJ;

    @Override // X.InterfaceC21033917Cs
    public final void LJ() {
    }

    public final void LJFF() {
        C17BV c17bv = this.LJIILJJIL;
        if (c17bv != null) {
            c17bv.cancel();
        }
        C17BW c17bw = this.LJIILL;
        if (c17bw != null) {
            c17bw.cancel();
        }
        this.LJIIL = false;
        LinkedList<IEffectInfo> linkedList = this.LJIILLIIL;
        if (linkedList != null) {
            linkedList.clear();
        }
        this.LJIILIIL = false;
        LinkedList<IEffectInfo> linkedList2 = this.LJIIZILJ;
        if (linkedList2 != null) {
            linkedList2.clear();
        }
        C21030017Bf c21030017Bf = this.LJIJ;
        if (c21030017Bf != null) {
            Boolean bool = Boolean.FALSE;
            c21030017Bf.LIZIZ = bool;
            c21030017Bf.LIZ = null;
            c21030017Bf.LIZJ = null;
            c21030017Bf.LIZLLL = bool;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.17BV, android.os.CountDownTimer, java.lang.Object] */
    public final void LJIILIIL() {
        IEffectInfo iEffectInfoPeek;
        if (this.LJIIL || (iEffectInfoPeek = this.LJIILLIIL.peek()) == null) {
            return;
        }
        long jLIZIZ = C946800adX.LIZIZ();
        if (jLIZIZ <= iEffectInfoPeek.getStartTime()) {
            jLIZIZ = iEffectInfoPeek.getStartTime();
        }
        final long endTime = iEffectInfoPeek.getEndTime() - jLIZIZ;
        if (endTime < 1000) {
            this.LJIILLIIL.remove();
            LJIILIIL();
            return;
        }
        C21030017Bf c21030017Bf = this.LJIJ;
        if (c21030017Bf != null) {
            c21030017Bf.LIZ = iEffectInfoPeek;
        }
        this.LIZ.LJIILLIIL = c21030017Bf;
        ?? r0 = new CountDownTimer(endTime) { // from class: X.17BV
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    C21028217An c21028217An = this;
                    C21030017Bf c21030017Bf2 = c21028217An.LJIJ;
                    if (c21030017Bf2 != null) {
                        c21030017Bf2.LIZIZ = Boolean.FALSE;
                        c21030017Bf2.LIZ = null;
                    }
                    c21028217An.LJIIL = false;
                    c21028217An.LJIILLIIL.remove();
                    this.LIZ.LJI();
                    this.LJIILIIL();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        this.LJIILJJIL = r0;
        CallbackContextCarrier.captureAndSet(r0);
        r0.start();
        this.LJIIL = true;
        C21030017Bf c21030017Bf2 = this.LJIJ;
        if (c21030017Bf2 != null) {
            c21030017Bf2.LIZIZ = Boolean.TRUE;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.17BW, android.os.CountDownTimer, java.lang.Object] */
    public final void LJIILJJIL() {
        IEffectInfo iEffectInfoPeek;
        if (this.LJIILIIL || (iEffectInfoPeek = this.LJIIZILJ.peek()) == null) {
            return;
        }
        long jLIZIZ = C946800adX.LIZIZ();
        if (jLIZIZ <= iEffectInfoPeek.getStartTime()) {
            jLIZIZ = iEffectInfoPeek.getStartTime();
        }
        final long endTime = iEffectInfoPeek.getEndTime() - jLIZIZ;
        if (endTime < 1000) {
            this.LJIIZILJ.remove();
            LJIILJJIL();
            return;
        }
        C21030017Bf c21030017Bf = this.LJIJ;
        if (c21030017Bf != null) {
            c21030017Bf.LIZJ = iEffectInfoPeek;
        }
        this.LIZ.LJIILLIIL = c21030017Bf;
        ?? r0 = new CountDownTimer(endTime) { // from class: X.17BW
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    C21028217An c21028217An = this;
                    C21030017Bf c21030017Bf2 = c21028217An.LJIJ;
                    if (c21030017Bf2 != null) {
                        c21030017Bf2.LIZLLL = Boolean.FALSE;
                        c21030017Bf2.LIZJ = null;
                    }
                    c21028217An.LJIILIIL = false;
                    c21028217An.LJIIZILJ.remove();
                    this.LIZ.LJI();
                    this.LJIILJJIL();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        this.LJIILL = r0;
        CallbackContextCarrier.captureAndSet(r0);
        r0.start();
        this.LJIILIIL = true;
        C21030017Bf c21030017Bf2 = this.LJIJ;
        if (c21030017Bf2 != null) {
            c21030017Bf2.LIZLLL = Boolean.TRUE;
        }
    }

    @Override // X.InterfaceC21033917Cs
    public final void LIZIZ(ILinkMicBattleTeamTaskMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ.LJIIL = message.getTeamTaskJson();
        this.LJIIIIZZ.setValue(this.LIZ.LJIIL);
        this.LIZ.LJI();
    }

    @Override // X.C17EN
    public final void LIZJ(int i) {
        AbstractC21034217Cv abstractC21034217CvLIZ = this.LIZIZ.LIZ();
        if (abstractC21034217CvLIZ instanceof C17D1) {
            C21028317Ao c21028317Ao = this.LIZ;
            c21028317Ao.LJ = abstractC21034217CvLIZ;
            c21028317Ao.LJII = Integer.valueOf(i);
            this.LIZ.LJI();
        }
    }

    public static ModeType LJIIIIZZ(InterfaceC20910516lQ interfaceC20910516lQ) {
        Integer numValueOf;
        IBattleConfigSetting battleConfigSetting = interfaceC20910516lQ.getBattleConfigSetting();
        if (battleConfigSetting != null) {
            numValueOf = Integer.valueOf(battleConfigSetting.getModType());
        } else {
            numValueOf = null;
        }
        int iOrdinal = PkBaseDataContext.PKModType.BreakThrough.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal) {
            return ModeType.BreakThough;
        }
        int iOrdinal2 = PkBaseDataContext.PKModType.Vote.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal2) {
            return ModeType.Vote;
        }
        return ModeType.PK;
    }

    @Override // X.InterfaceC21033917Cs
    public final void LIZ(IBattleEffectContainerMessage effectInfo) {
        Intrinsics.checkNotNullParameter(effectInfo, "effectInfo");
        C21028317Ao c21028317Ao = this.LIZ;
        if (c21028317Ao.LJ instanceof C17D3) {
            Long l = c21028317Ao.LJIJ;
            long battleId = effectInfo.getBattleId();
            if (l != null && l.longValue() == battleId && !TextUtils.isEmpty(effectInfo.getBattleEffectInfo())) {
                LJIIJ(effectInfo.getBattleEffectInfo());
            }
        }
    }

    @Override // X.C17EO
    public final void LJI(int i) {
        this.LJFF.setValue(Integer.valueOf(i));
        AbstractC21034217Cv abstractC21034217CvLIZ = this.LIZIZ.LIZ();
        if (abstractC21034217CvLIZ instanceof C17D2) {
            C21028317Ao c21028317Ao = this.LIZ;
            c21028317Ao.LJ = abstractC21034217CvLIZ;
            c21028317Ao.LJI = Integer.valueOf(i);
            this.LIZ.LJI();
        }
        C21028317Ao c21028317Ao2 = this.LIZ;
        if (c21028317Ao2.LIZLLL == ModeType.BreakThough) {
            c21028317Ao2.LJFF(2);
        }
    }

    @Override // X.C17EP
    public final void LJII(int i) {
        this.LJFF.setValue(Integer.valueOf(i));
        AbstractC21034217Cv abstractC21034217CvLIZ = this.LIZIZ.LIZ();
        if (abstractC21034217CvLIZ instanceof C17D3) {
            C21028317Ao c21028317Ao = this.LIZ;
            c21028317Ao.LJ = abstractC21034217CvLIZ;
            c21028317Ao.LJI = Integer.valueOf(i);
            this.LIZ.LJI();
        }
        C21028317Ao c21028317Ao2 = this.LIZ;
        if (c21028317Ao2.LIZLLL == ModeType.BreakThough) {
            c21028317Ao2.LJFF(2);
        }
    }

    public final void LJIILLIIL(Map<String, ? extends IBattleUserInfo> map) {
        String strLIZ;
        IRoom iRoom = this.LIZLLL;
        if (iRoom != null && map != null) {
            for (Map.Entry<String, ? extends IBattleUserInfo> entry : map.entrySet()) {
                String key = entry.getKey();
                IBaseUser owner = iRoom.getOwner();
                if (owner != null) {
                    strLIZ = C1639270seQ.LIZ(owner);
                } else {
                    strLIZ = null;
                }
                if (!Intrinsics.areEqual(key, strLIZ)) {
                    this.LIZ.LJFF = entry.getValue();
                }
            }
        }
    }

    @Override // X.InterfaceC21033917Cs
    public final void LIZLLL(ILinkMicMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ArrayList arrayList = new ArrayList();
        List<IBattleMessageScore> userScores = message.getUserScores();
        if (userScores != null) {
            Iterator<IBattleMessageScore> it = userScores.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        AnonymousClass1703 anonymousClass1703 = AnonymousClass1703.LIZ;
        anonymousClass1703.getClass();
        if (!((Boolean) AnonymousClass1703.LJFF.getValue(anonymousClass1703, AnonymousClass1703.LIZIZ[3])).booleanValue()) {
            return;
        }
        List<IBattleMessageScore> userScores2 = message.getUserScores();
        if (userScores2 != null) {
            IBattleBarConfig battleBarConfig = message.getBattleBarConfig();
            IBaseUser fromUser = message.getFromUser();
            message.get_fromUserId();
            LJIJ(userScores2, battleBarConfig, fromUser);
        }
        IBreakthroughInfo breakthroughInfo = message.getBreakthroughInfo();
        if (breakthroughInfo != null) {
            C21028317Ao c21028317Ao = this.LIZ;
            c21028317Ao.LJIILJJIL = breakthroughInfo;
            c21028317Ao.LJIILL = message.getUserScores();
            this.LIZ.LJFF(3);
        }
        this.LIZ.LJI();
    }

    public final void LJIIJJI(IBattleStatsMeta iBattleStatsMeta) {
        IBattleBarConfig barConfig;
        this.LIZ.LIZJ = Long.valueOf(iBattleStatsMeta.getSkinType());
        LJIILLIIL(iBattleStatsMeta.getBattleUserInfoMap());
        LJIIZILJ(iBattleStatsMeta.getBattleUserInfoMap());
        List<IBattleDataScore> battleScorePairList = iBattleStatsMeta.getBattleScorePairList();
        IBattleDataSetting battleSetting = iBattleStatsMeta.getBattleSetting();
        if (battleSetting != null) {
            barConfig = battleSetting.getBarConfig();
        } else {
            barConfig = null;
        }
        LJIJ(battleScorePairList, barConfig, null);
        String teamTaskJson = iBattleStatsMeta.getTeamTaskJson();
        this.LIZ.LJIIL = teamTaskJson;
        this.LJIIIIZZ.setValue(teamTaskJson);
        LJIILL(iBattleStatsMeta.getBattleSetting(), iBattleStatsMeta.getBreakthroughInfo(), iBattleStatsMeta.getBattleScorePairList());
        String battleEffectInfo = iBattleStatsMeta.getBattleEffectInfo();
        if (!TextUtils.isEmpty(battleEffectInfo)) {
            Intrinsics.checkNotNull(battleEffectInfo);
            LJIIJ(battleEffectInfo);
        }
    }

    public final void LJIIL(IBattleStatsResult iBattleStatsResult) {
        IBattleBarConfig barConfig;
        this.LIZ.LIZJ = Long.valueOf(iBattleStatsResult.getSkinType());
        LJIILLIIL(iBattleStatsResult.getBattleUserInfoMap());
        LJIIZILJ(iBattleStatsResult.getBattleUserInfoMap());
        List<IBattleDataScore> battleScorePairList = iBattleStatsResult.getBattleScorePairList();
        IBattleDataSetting battleSetting = iBattleStatsResult.getBattleSetting();
        if (battleSetting != null) {
            barConfig = battleSetting.getBarConfig();
        } else {
            barConfig = null;
        }
        LJIJ(battleScorePairList, barConfig, null);
        String teamTaskJson = iBattleStatsResult.getTeamTaskJson();
        this.LIZ.LJIIL = teamTaskJson;
        this.LJIIIIZZ.setValue(teamTaskJson);
        LJIILL(iBattleStatsResult.getBattleSetting(), iBattleStatsResult.getBreakthroughInfo(), iBattleStatsResult.getBattleScorePairList());
    }

    public final void LJIIZILJ(Map<String, ? extends IBattleUserInfo> map) {
        IRoom iRoom;
        IBaseUser owner;
        String strLIZ;
        Integer numValueOf;
        AbstractC20962916ts abstractC20962916ts;
        if (map != null && (iRoom = this.LIZLLL) != null && (owner = iRoom.getOwner()) != null && (strLIZ = C1639270seQ.LIZ(owner)) != null && map.containsKey(strLIZ)) {
            IBattleUserInfo iBattleUserInfo = map.get(strLIZ);
            if (iBattleUserInfo != null) {
                numValueOf = Integer.valueOf(iBattleUserInfo.getPkResult());
            } else {
                numValueOf = null;
            }
            int iOrdinal = IBattleUserInfo.PKResult.PKUnCompute.ordinal();
            if (numValueOf != null && numValueOf.intValue() == iOrdinal) {
                abstractC20962916ts = C20963516ty.LIZ;
            } else {
                int iOrdinal2 = IBattleUserInfo.PKResult.PKVictory.ordinal();
                if (numValueOf != null && numValueOf.intValue() == iOrdinal2) {
                    abstractC20962916ts = C20963316tw.LIZ;
                } else {
                    int iOrdinal3 = IBattleUserInfo.PKResult.PKFail.ordinal();
                    if (numValueOf != null && numValueOf.intValue() == iOrdinal3) {
                        abstractC20962916ts = C20963416tx.LIZ;
                    } else {
                        int iOrdinal4 = IBattleUserInfo.PKResult.PKTie.ordinal();
                        if (numValueOf != null && numValueOf.intValue() == iOrdinal4) {
                            abstractC20962916ts = C20963216tv.LIZ;
                        } else {
                            abstractC20962916ts = C20963516ty.LIZ;
                        }
                    }
                }
            }
            this.LIZ.LJIIJJI = abstractC20962916ts;
            this.LJIIIZ.setValue(abstractC20962916ts);
        }
    }

    public final void LJIIJ(String str) {
        String strLIZ;
        Map<String, IAnchorEffect> anchorEffectMap;
        List<IEffectInfo> effectList;
        List<IEffectInfo> effectList2;
        IBaseUser owner;
        this.LJIIJ.setValue(str);
        IBattleEffectInfo iBattleEffectInfo = (IBattleEffectInfo) GsonProtectorUtils.fromJson(GsonHelper.get(), str, new TypeToken<IBattleEffectInfo>() { // from class: X.0AXi
        }.getType());
        IRoom iRoom = this.LIZLLL;
        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
            strLIZ = C1639270seQ.LIZ(owner);
        } else {
            strLIZ = null;
        }
        if (iBattleEffectInfo != null && (anchorEffectMap = iBattleEffectInfo.getAnchorEffectMap()) != null) {
            for (Map.Entry<String, IAnchorEffect> entry : anchorEffectMap.entrySet()) {
                String key = entry.getKey();
                IAnchorEffect value = entry.getValue();
                key.toString();
                if (TextUtils.equals(key, strLIZ)) {
                    if (value != null && (effectList = value.getEffectList()) != null && effectList.size() >= this.LJIILLIIL.size()) {
                        this.LJIILLIIL.clear();
                        this.LJIILLIIL.addAll(effectList);
                        LJIILIIL();
                    }
                } else if (value != null && (effectList2 = value.getEffectList()) != null && effectList2.size() >= this.LJIIZILJ.size()) {
                    this.LJIIZILJ.clear();
                    this.LJIIZILJ.addAll(effectList2);
                    LJIILJJIL();
                }
            }
        }
    }

    public C21028217An(C21028317Ao viewState, C17BI machine) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        Intrinsics.checkNotNullParameter(machine, "machine");
        this.LIZ = viewState;
        this.LIZIZ = machine;
        this.LIZJ = new FeedPkBridgePresenter();
        this.LJFF = new MutableLiveData<>();
        this.LJI = new MutableLiveData<>();
        this.LJII = new MutableLiveData<>();
        this.LJIIIIZZ = new MutableLiveData<>();
        this.LJIIIZ = new MutableLiveData<>();
        this.LJIIJ = new MutableLiveData<>();
        this.LJIIJJI = new MutableLiveData<>();
        this.LJIILLIIL = new LinkedList<>();
        this.LJIIZILJ = new LinkedList<>();
        this.LJIJ = new C21030017Bf(null, null, null);
    }

    public final void LJIJ(List list, IBattleBarConfig iBattleBarConfig, IBaseUser iBaseUser) {
        if (this.LIZLLL == null || list == null) {
            return;
        }
        this.LIZ.LJIIIZ = LJIIIZ(list, iBattleBarConfig, iBaseUser);
        this.LJII.setValue(new C20965616uJ(list, this.LIZ.LJIILJJIL, 0));
    }

    public final void LJIILL(IBattleDataSetting iBattleDataSetting, IBreakthroughInfo iBreakthroughInfo, List<? extends IBattleDataScore> list) {
        long finished;
        IBattleTitleConfig titleConfig;
        IBattleConfigSetting battleConfigSetting;
        IBattleTitleConfig punishConfig;
        if (iBattleDataSetting != null) {
            finished = iBattleDataSetting.getFinished();
        } else {
            finished = 0;
        }
        IBreakthroughConfig breakthroughConfig = null;
        if (finished > 0) {
            C21028317Ao c21028317Ao = this.LIZ;
            if (iBattleDataSetting != null) {
                punishConfig = iBattleDataSetting.getPunishConfig();
            } else {
                punishConfig = null;
            }
            c21028317Ao.LJIIIIZZ = punishConfig;
        } else {
            C21028317Ao c21028317Ao2 = this.LIZ;
            if (iBattleDataSetting != null) {
                titleConfig = iBattleDataSetting.getTitleConfig();
            } else {
                titleConfig = null;
            }
            c21028317Ao2.LJIIIIZZ = titleConfig;
        }
        C21028317Ao c21028317Ao3 = this.LIZ;
        if (iBattleDataSetting != null && (battleConfigSetting = iBattleDataSetting.getBattleConfigSetting()) != null) {
            breakthroughConfig = battleConfigSetting.getBreakthroughConfig();
        }
        c21028317Ao3.LJIILIIL = breakthroughConfig;
        C21028317Ao c21028317Ao4 = this.LIZ;
        c21028317Ao4.LJIILJJIL = iBreakthroughInfo;
        c21028317Ao4.LJIILL = list;
    }

    public final C21032717Cg LJIIIZ(List list, IBattleBarConfig iBattleBarConfig, IBaseUser iBaseUser) {
        IRoom iRoom;
        String strLIZ;
        if (list == null || (iRoom = this.LIZLLL) == null) {
            return null;
        }
        C21032717Cg c21032717Cg = new C21032717Cg();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC20899116ja interfaceC20899116ja = (InterfaceC20899116ja) it.next();
            String strLIZ2 = C20884216hB.LIZ(interfaceC20899116ja);
            IBaseUser owner = iRoom.getOwner();
            if (owner != null) {
                strLIZ = C1639270seQ.LIZ(owner);
            } else {
                strLIZ = null;
            }
            if (Intrinsics.areEqual(strLIZ2, strLIZ)) {
                interfaceC20899116ja.getScoreRelativeText();
                c21032717Cg.LIZ = Integer.valueOf((int) C20884216hB.LIZIZ(interfaceC20899116ja));
                c21032717Cg.LIZIZ = iBattleBarConfig;
                if (interfaceC20899116ja instanceof IBattleMessageScore) {
                    IBattleMessageScore iBattleMessageScore = (IBattleMessageScore) interfaceC20899116ja;
                    iBattleMessageScore.getCurAddScoreText();
                    c21032717Cg.LIZJ = iBaseUser;
                    iBattleMessageScore.getBuffScoreRatio();
                }
                interfaceC20899116ja.getScoreText();
            } else {
                c21032717Cg.LIZLLL = Integer.valueOf((int) C20884216hB.LIZIZ(interfaceC20899116ja));
                interfaceC20899116ja.getScoreText();
            }
        }
        return c21032717Cg;
    }
}
