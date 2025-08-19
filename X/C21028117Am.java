package X;

import android.os.CountDownTimer;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.feed.bridge.FeedMultiBridgePresenter;
import com.bytedance.android.live.revlink.impl.multianchor.feed.viewstate.FeedMultiPlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.pk.team.TeamStatus;
import com.bytedance.android.livesdk.link.model.IAnchorEffect;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.android.livesdk.link.model.IBattleEffectContainerMessage;
import com.bytedance.android.livesdk.link.model.IBattleEffectInfo;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IBattleTitleConfig;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.livesdk.link.model.IEffectInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessage;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreAnchorInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21028117Am implements C17EP, C17EO, C17DA, C17EM, InterfaceC21033517Co {
    public final C17BR LIZ;
    public final C21028017Al LIZIZ;
    public final FeedMultiBridgePresenter LIZJ;
    public final C21027617Ah LIZLLL;
    public final C17AZ LJ;
    public final C17AY LJFF;
    public boolean LJI;
    public boolean LJII;
    public InterfaceC20910516lQ LJIIIIZZ;
    public final MutableLiveData<Integer> LJIIIZ;
    public final MutableLiveData<PlayMode> LJIIJ;
    public final MutableLiveData<Long> LJIIJJI;
    public final MutableLiveData<Long> LJIIL;
    public final MutableLiveData<Long> LJIILIIL;
    public final MutableLiveData<C20965616uJ> LJIILJJIL;
    public final MutableLiveData<Integer> LJIILL;
    public final MutableLiveData<String> LJIILLIIL;
    public final MutableLiveData<String> LJIIZILJ;
    public Disposable LJIJ;
    public C20917316mW LJIJI;
    public Map<String, ? extends IBattleUserInfo> LJIJJ;
    public IRoom LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public CountDownTimer LJJIFFI;
    public C17BS LJJII;
    public final ConcurrentLinkedQueue<C17CE> LJJIII;
    public final LinkedList<IEffectInfo> LJJIIJ;
    public C17CE LJJIIJZLJL;
    public final C21030017Bf LJJIIZ;
    public Map<String, ? extends IProfitInteractionScoreAnchorInfo> LJJIIZI;

    public final void LJIIIIZZ() {
        CountDownTimer countDownTimer = this.LJJIFFI;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        C17BS c17bs = this.LJJII;
        if (c17bs != null) {
            c17bs.cancel();
        }
        this.LJJIIJZLJL = null;
        this.LJIL = false;
        this.LJJ = false;
        ConcurrentLinkedQueue<C17CE> concurrentLinkedQueue = this.LJJIII;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        this.LJJI = false;
        LinkedList<IEffectInfo> linkedList = this.LJJIIJ;
        if (linkedList != null) {
            linkedList.clear();
        }
        C21030017Bf c21030017Bf = this.LJJIIZ;
        if (c21030017Bf != null) {
            Boolean bool = Boolean.FALSE;
            c21030017Bf.LIZIZ = bool;
            c21030017Bf.LIZ = null;
            c21030017Bf.LIZJ = null;
            c21030017Bf.LIZLLL = bool;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.17BS, android.os.CountDownTimer, java.lang.Object] */
    public final void LJIIJJI() {
        IEffectInfo iEffectInfoPeek;
        if (this.LJJI || (iEffectInfoPeek = this.LJJIIJ.peek()) == null) {
            return;
        }
        long jLIZIZ = C946800adX.LIZIZ();
        if (jLIZIZ <= iEffectInfoPeek.getStartTime()) {
            jLIZIZ = iEffectInfoPeek.getStartTime();
        }
        final long endTime = iEffectInfoPeek.getEndTime() - jLIZIZ;
        if (endTime < 1000) {
            this.LJJIIJ.remove();
            LJIIJJI();
            return;
        }
        C21030017Bf c21030017Bf = this.LJJIIZ;
        if (c21030017Bf != null) {
            c21030017Bf.LIZJ = iEffectInfoPeek;
        }
        this.LIZIZ.getClass();
        ?? r0 = new CountDownTimer(endTime) { // from class: X.17BS
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
            }

            public final void LIZ() {
                C21028117Am c21028117Am = this;
                C21030017Bf c21030017Bf2 = c21028117Am.LJJIIZ;
                if (c21030017Bf2 != null) {
                    c21030017Bf2.LIZLLL = Boolean.FALSE;
                    c21030017Bf2.LIZJ = null;
                }
                c21028117Am.LJJI = false;
                if (!c21028117Am.LJJIIJ.isEmpty()) {
                    this.LJJIIJ.remove();
                }
                this.LIZIZ.LIZLLL();
                this.LJIIJJI();
            }
        };
        this.LJJII = r0;
        CallbackContextCarrier.captureAndSet(r0);
        r0.start();
        this.LJJI = true;
        C21030017Bf c21030017Bf2 = this.LJJIIZ;
        if (c21030017Bf2 != null) {
            c21030017Bf2.LIZLLL = Boolean.TRUE;
        }
    }

    public final void LJIIJ() {
        long startTime;
        if (this.LJJIII.isEmpty()) {
            return;
        }
        long jLIZIZ = C946800adX.LIZIZ();
        Iterator<C17CE> it = this.LJJIII.iterator();
        while (it.hasNext()) {
            C17CE next = it.next();
            IEffectInfo iEffectInfo = next.LIZIZ;
            if (jLIZIZ <= iEffectInfo.getStartTime()) {
                startTime = iEffectInfo.getStartTime();
            } else {
                startTime = jLIZIZ;
            }
            final long endTime = iEffectInfo.getEndTime() - startTime;
            if (endTime < 1000) {
                this.LJJIII.remove(next);
                LJIIJ();
            } else if (jLIZIZ >= iEffectInfo.getStartTime() && jLIZIZ >= iEffectInfo.getStartTime() && jLIZIZ <= iEffectInfo.getEndTime()) {
                if (next.LIZ) {
                    if (!this.LJJ) {
                        CountDownTimer countDownTimer = this.LJJIFFI;
                        if (countDownTimer != null) {
                            countDownTimer.cancel();
                        }
                        this.LJJIIJZLJL = next;
                        CountDownTimer countDownTimer2 = new CountDownTimer(endTime) { // from class: X.17BT
                            public AsyncContext _async_context;

                            @Override // android.os.CountDownTimer
                            public final void onFinish() {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    C21028117Am c21028117Am = this;
                                    C21030017Bf c21030017Bf = c21028117Am.LJJIIZ;
                                    if (c21030017Bf != null) {
                                        c21030017Bf.LIZIZ = Boolean.FALSE;
                                        c21030017Bf.LIZ = null;
                                    }
                                    c21028117Am.LJJ = false;
                                    c21028117Am.LJJIII.remove(c21028117Am.LJJIIJZLJL);
                                    this.LIZIZ.LIZLLL();
                                    this.LJIIJ();
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }

                            @Override // android.os.CountDownTimer
                            public final void onTick(long j) {
                                this.LJIIJ();
                            }
                        };
                        this.LJJIFFI = countDownTimer2;
                        CallbackContextCarrier.captureAndSet(countDownTimer2);
                        countDownTimer2.start();
                        this.LJJ = true;
                        this.LJIL = false;
                        C21030017Bf c21030017Bf = this.LJJIIZ;
                        if (c21030017Bf != null) {
                            c21030017Bf.LIZIZ = Boolean.TRUE;
                            c21030017Bf.LIZ = iEffectInfo;
                            c21030017Bf.LJ = Boolean.TRUE;
                        }
                        this.LIZIZ.getClass();
                    }
                } else if (!this.LJJ && !this.LJIL) {
                    CountDownTimer countDownTimer3 = this.LJJIFFI;
                    if (countDownTimer3 != null) {
                        countDownTimer3.cancel();
                    }
                    this.LJJIIJZLJL = next;
                    CountDownTimer countDownTimer4 = new CountDownTimer(endTime) { // from class: X.17BU
                        public AsyncContext _async_context;

                        @Override // android.os.CountDownTimer
                        public final void onFinish() {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                C21028117Am c21028117Am = this;
                                C21030017Bf c21030017Bf2 = c21028117Am.LJJIIZ;
                                if (c21030017Bf2 != null) {
                                    c21030017Bf2.LIZIZ = Boolean.FALSE;
                                    c21030017Bf2.LIZ = null;
                                }
                                c21028117Am.LJIL = false;
                                c21028117Am.LJJIII.remove(c21028117Am.LJJIIJZLJL);
                                this.LIZIZ.LIZLLL();
                                this.LJIIJ();
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        @Override // android.os.CountDownTimer
                        public final void onTick(long j) {
                            this.LJIIJ();
                        }
                    };
                    this.LJJIFFI = countDownTimer4;
                    CallbackContextCarrier.captureAndSet(countDownTimer4);
                    countDownTimer4.start();
                    this.LJIL = true;
                    C21030017Bf c21030017Bf2 = this.LJJIIZ;
                    if (c21030017Bf2 != null) {
                        c21030017Bf2.LIZIZ = Boolean.TRUE;
                        c21030017Bf2.LIZ = iEffectInfo;
                        c21030017Bf2.LJ = Boolean.FALSE;
                    }
                    this.LIZIZ.getClass();
                }
            }
        }
    }

    @Override // X.InterfaceC21033517Co
    public final void LJFF(Map<String, ? extends IProfitInteractionScoreAnchorInfo> map) {
        this.LJJIIZI = map;
    }

    @Override // X.C17DA
    public final void LIZIZ(ILinkMicBattleTeamTaskMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.LIZ.LIZJ.LIZIZ() instanceof C17D5) {
            this.LJIILLIIL.setValue(message.getTeamTaskJson());
        }
    }

    @Override // X.C17DA
    public final void LIZ(IBattleEffectContainerMessage effectInfo) {
        Intrinsics.checkNotNullParameter(effectInfo, "effectInfo");
        C21028017Al c21028017Al = this.LIZIZ;
        if (c21028017Al.LIZLLL instanceof C17D5) {
            Long l = c21028017Al.LJIILIIL;
            long battleId = effectInfo.getBattleId();
            if (l != null && l.longValue() == battleId && !TextUtils.isEmpty(effectInfo.getBattleEffectInfo())) {
                LJIIIZ(effectInfo.getBattleEffectInfo());
            }
        }
    }

    @Override // X.C17EM
    public final void LIZJ(int i) {
        C17D6 c17d6LIZIZ = this.LIZ.LIZJ.LIZIZ();
        if (c17d6LIZIZ instanceof C17D7) {
            this.LIZIZ.LIZLLL = c17d6LIZIZ;
            this.LJIIJJI.setValue(Long.valueOf(i));
            this.LIZIZ.LIZLLL();
        }
    }

    @Override // X.InterfaceC21033517Co
    public final void LJ(long j) {
        this.LJIILIIL.setValue(Long.valueOf(j));
        if (ArraysKt___ArraysKt.contains(AnonymousClass1700.LIZ.LIZ(), "interact_timer_count")) {
            return;
        }
        this.LJIIZILJ.setValue(String.valueOf((System.currentTimeMillis() - j) / 1000));
    }

    @Override // X.C17EO
    public final void LJI(int i) {
        C17D6 c17d6LIZIZ = this.LIZ.LIZJ.LIZIZ();
        if (c17d6LIZIZ instanceof C17D4) {
            C21028017Al c21028017Al = this.LIZIZ;
            c21028017Al.LIZLLL = c17d6LIZIZ;
            c21028017Al.LJII = Integer.valueOf(i);
            this.LIZIZ.LIZLLL();
            this.LJIIL.setValue(Long.valueOf(i));
        }
        C21028017Al c21028017Al2 = this.LIZIZ;
        if (c21028017Al2.LJ == FeedMultiPlayMode.BREAK_THROUGH) {
            c21028017Al2.LIZJ(2);
        }
    }

    @Override // X.C17EP
    public final void LJII(int i) {
        C17D6 c17d6LIZIZ = this.LIZ.LIZJ.LIZIZ();
        if (c17d6LIZIZ instanceof C17D5) {
            C21028017Al c21028017Al = this.LIZIZ;
            c21028017Al.LIZLLL = c17d6LIZIZ;
            c21028017Al.LJII = Integer.valueOf(i);
            this.LIZIZ.LIZLLL();
            this.LJIIL.setValue(Long.valueOf(i));
        }
        C21028017Al c21028017Al2 = this.LIZIZ;
        if (c21028017Al2.LJ == FeedMultiPlayMode.BREAK_THROUGH) {
            c21028017Al2.LIZJ(2);
        }
    }

    public final void LJIIL(IBattleStatsMeta iBattleStatsMeta) {
        long finished;
        IBattleTitleConfig titleConfig;
        IBattleConfigSetting battleConfigSetting;
        IBattleTitleConfig punishConfig;
        IBattleDataSetting battleSetting = iBattleStatsMeta.getBattleSetting();
        if (battleSetting != null) {
            finished = battleSetting.getFinished();
        } else {
            finished = 0;
        }
        IBreakthroughConfig breakthroughConfig = null;
        if (finished > 0) {
            C21028017Al c21028017Al = this.LIZIZ;
            IBattleDataSetting battleSetting2 = iBattleStatsMeta.getBattleSetting();
            if (battleSetting2 != null) {
                punishConfig = battleSetting2.getPunishConfig();
            } else {
                punishConfig = null;
            }
            c21028017Al.LJIIIZ = punishConfig;
        } else {
            C21028017Al c21028017Al2 = this.LIZIZ;
            IBattleDataSetting battleSetting3 = iBattleStatsMeta.getBattleSetting();
            if (battleSetting3 != null) {
                titleConfig = battleSetting3.getTitleConfig();
            } else {
                titleConfig = null;
            }
            c21028017Al2.LJIIIZ = titleConfig;
        }
        C21028017Al c21028017Al3 = this.LIZIZ;
        IBattleDataSetting battleSetting4 = iBattleStatsMeta.getBattleSetting();
        if (battleSetting4 != null && (battleConfigSetting = battleSetting4.getBattleConfigSetting()) != null) {
            breakthroughConfig = battleConfigSetting.getBreakthroughConfig();
        }
        c21028017Al3.LJIIJ = breakthroughConfig;
        this.LIZIZ.LJIIJJI = iBattleStatsMeta.getBreakthroughInfo();
        this.LIZIZ.LJIIL = iBattleStatsMeta.getBattleScorePairList();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0101 A[EDGE_INSN: B:48:0x0101->B:49:0x0102 BREAK  A[LOOP:2: B:41:0x00dc->B:88:?]] */
    @Override // X.C17DA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.livesdk.link.model.ILinkMicMessage r12) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21028117Am.LIZLLL(com.bytedance.android.livesdk.link.model.ILinkMicMessage):void");
    }

    public final void LJIIIZ(String str) {
        String strLIZ;
        TeamStatus teamStatusLJ;
        List<IEffectInfo> effectList;
        List<IEffectInfo> effectList2;
        C21026917Aa c21026917Aa;
        Map<String, Long> map;
        IBaseUser owner;
        if (this.LIZIZ.LJ != FeedMultiPlayMode.TEAM_PK) {
            return;
        }
        IBattleEffectInfo iBattleEffectInfo = (IBattleEffectInfo) GsonProtectorUtils.fromJson(GsonHelper.get(), str, new TypeToken<IBattleEffectInfo>() { // from class: X.0AXj
        }.getType());
        IRoom iRoom = this.LJIJJLI;
        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
            strLIZ = C1639270seQ.LIZ(owner);
        } else {
            strLIZ = null;
        }
        this.LJJIII.clear();
        this.LJJIIJ.clear();
        if (iBattleEffectInfo != null && iBattleEffectInfo.getAnchorEffectMap() != null) {
            Map<String, IAnchorEffect> anchorEffectMap = iBattleEffectInfo.getAnchorEffectMap();
            Intrinsics.checkNotNull(anchorEffectMap);
            for (Map.Entry<String, IAnchorEffect> entry : anchorEffectMap.entrySet()) {
                String key = entry.getKey();
                IAnchorEffect value = entry.getValue();
                C17DL c17dl = this.LIZIZ.LJFF;
                if ((c17dl instanceof C21026917Aa) && (c21026917Aa = (C21026917Aa) c17dl) != null && (map = c21026917Aa.LIZ) != null) {
                    C17AY c17ay = this.LJFF;
                    key.toString();
                    c17ay.getClass();
                    teamStatusLJ = C17AY.LJ(strLIZ, key, map);
                } else {
                    teamStatusLJ = null;
                }
                if (teamStatusLJ == TeamStatus.LEFT) {
                    if (value != null && (effectList = value.getEffectList()) != null) {
                        key.toString();
                        if (TextUtils.equals(key, strLIZ)) {
                            Iterator<T> it = effectList.iterator();
                            while (it.hasNext()) {
                                this.LJJIII.add(new C17CE(true, (IEffectInfo) it.next()));
                            }
                        } else {
                            for (IEffectInfo iEffectInfo : effectList) {
                                if (iEffectInfo.getEffectType() == 1) {
                                    this.LJJIII.add(new C17CE(false, iEffectInfo));
                                }
                            }
                        }
                    }
                } else if (value != null && (effectList2 = value.getEffectList()) != null) {
                    for (IEffectInfo iEffectInfo2 : effectList2) {
                        if (iEffectInfo2.getEffectType() == 1) {
                            this.LJJIIJ.add(iEffectInfo2);
                        }
                    }
                }
            }
            LJIIJ();
            LJIIJJI();
        }
    }

    public C21028117Am(C21031517Bu scope, C17BR machine, C21028017Al viewState) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(machine, "machine");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        this.LIZ = machine;
        this.LIZIZ = viewState;
        this.LIZJ = new FeedMultiBridgePresenter(scope);
        this.LIZLLL = new C21027617Ah(scope);
        this.LJ = new C17AZ();
        this.LJFF = new C17AY(scope);
        this.LJIIIZ = new MutableLiveData<>();
        this.LJIIJ = new MutableLiveData<>();
        this.LJIIJJI = new MutableLiveData<>();
        this.LJIIL = new MutableLiveData<>();
        this.LJIILIIL = new MutableLiveData<>();
        this.LJIILJJIL = new MutableLiveData<>();
        this.LJIILL = new MutableLiveData<>();
        this.LJIILLIIL = new MutableLiveData<>();
        this.LJIIZILJ = new MutableLiveData<>();
        this.LJJIII = new ConcurrentLinkedQueue<>();
        this.LJJIIJ = new LinkedList<>();
        this.LJJIIZ = new C21030017Bf(null, null, null);
    }
}
