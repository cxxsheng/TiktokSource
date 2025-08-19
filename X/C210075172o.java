package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS3S0101100_43;
import Y.AObjectS46S0000000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab;
import com.bytedance.android.livesdk.link.model.IGroupRivals;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.172o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210075172o {
    public final InterfaceC20896516jA LIZ;
    public final InterfaceC20901816k1 LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public long LJ;
    public boolean LJFF;
    public int LJI;
    public C210081172u LJII;
    public Disposable LJIIIIZZ;
    public Disposable LJIIIZ;
    public boolean LJIIJ = true;
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(330));

    public final C210082172v LIZJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.n1();
        }
        return null;
    }

    public final C20902216k5 LIZLLL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.A2();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJ() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210075172o.LJ():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJI() {
        int i;
        Object value;
        InterfaceC20912116lg interfaceC20912116lgU1;
        String str;
        int iLJIIIIZZ;
        int i2;
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        Observable observableLJJJJJ;
        C20900116jk c20900116jkI;
        C20939316q4 c20939316q4X1;
        AbstractC20930516oe abstractC20930516oeOv0;
        InterfaceC20912116lg interfaceC20912116lgU12;
        MutableLiveData mutableLiveDataIa0;
        String strLJ = LJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_msg", strLJ);
        if (strLJ.length() == 0) {
            i = 1;
        } else {
            i = 0;
        }
        linkedHashMap.put("error_code", Integer.valueOf(i ^ 1));
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        Disposable disposableSubscribe = null;
        if (interfaceC20901816k1 != null && (interfaceC20912116lgU12 = interfaceC20901816k1.U1()) != null && (mutableLiveDataIa0 = interfaceC20912116lgU12.Ia0()) != null) {
            value = mutableLiveDataIa0.getValue();
        } else {
            value = null;
        }
        linkedHashMap.put("couple_pk_time_left", String.valueOf(value));
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
        if (interfaceC20901816k12 != null) {
            interfaceC20912116lgU1 = interfaceC20901816k12.U1();
        } else {
            interfaceC20912116lgU1 = null;
        }
        String str2 = "";
        if (interfaceC20912116lgU1 == null || (abstractC20930516oeOv0 = interfaceC20912116lgU1.Ov0()) == null || (str = abstractC20930516oeOv0.LIZJ) == null) {
            str = "";
        }
        linkedHashMap.put("couple_pk_stage", str);
        C20902216k5 c20902216k5LIZLLL = LIZLLL();
        if (c20902216k5LIZLLL != null) {
            iLJIIIIZZ = c20902216k5LIZLLL.LJIIIIZZ();
        } else {
            iLJIIIIZZ = 0;
        }
        linkedHashMap.put("link_anchor_cnt", Integer.valueOf(iLJIIIIZZ));
        linkedHashMap.put("top_rev_linker", Boolean.valueOf(((Boolean) AnonymousClass1768.LJJIZ.getValue(null, AnonymousClass1768.LIZ[38])).booleanValue()));
        linkedHashMap.put("invite_panel_open_cnt", Integer.valueOf(this.LIZJ));
        linkedHashMap.put("team_pk_invite_panel_open_cnt", Integer.valueOf(this.LIZLLL));
        if (LIZJ() != null) {
            AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
            anonymousClass1701.getClass();
            InterfaceC210084172x interfaceC210084172x = (InterfaceC210084172x) AnonymousClass1701.LJIIJ.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[8]);
            if (interfaceC210084172x != null) {
                str2 = "InvitePreloadStrategy{aggressive=" + interfaceC210084172x.getAggressivePreload() + ",pk_time=" + interfaceC210084172x.getCheckPkTime() + ",mute_state=" + interfaceC210084172x.getCheckMuteState() + ",never_open_invite=" + interfaceC210084172x.getCheckNeverOpenInvite() + ",active_user=" + interfaceC210084172x.getCheckActiveUser() + "}";
                Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
            }
        }
        linkedHashMap.put("strategy", str2);
        InterfaceC20901816k1 interfaceC20901816k13 = this.LIZIZ;
        if (interfaceC20901816k13 != null && (c20939316q4X1 = interfaceC20901816k13.x1()) != null) {
            c20939316q4X1.LJJJJIZL("preload_inviting_list", linkedHashMap);
        }
        if (strLJ.length() == 0) {
            InterfaceC20901816k1 interfaceC20901816k14 = this.LIZIZ;
            if (interfaceC20901816k14 != null && (c20900116jkI = interfaceC20901816k14.i()) != null && c20900116jkI.LIZJ()) {
                i2 = 3;
            } else {
                i2 = 6;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload recommendList tabType=");
            sb.append(i2);
            C21223317um.LJ("ttlive_anchor_link_preload", StringBuilderCache.release(sb), null);
            this.LJFF = true;
            this.LJI = i2;
            this.LJ = System.currentTimeMillis();
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC20901816k1 interfaceC20901816k15 = this.LIZIZ;
            if (interfaceC20901816k15 != null && (interfaceC20981816wvLLZ = interfaceC20901816k15.LLZ()) != null && (observableLJJJJJ = interfaceC20981816wvLLZ.LJJJJJ(3, i2, false, 3, "", IRivalRankRecommendResponse.LoadType.All.ordinal())) != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableLJJJJJ.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null) {
                        disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS3S0101100_43(jCurrentTimeMillis, i2, this, 1), 717), new AConsumerS130S0100000_43((Object) new AObjectS3S0101100_43(jCurrentTimeMillis, i2, this, 2), 718));
                    }
                }
            }
            this.LJIIIIZZ = disposableSubscribe;
            return strLJ;
        }
        LIZIZ("noPreload");
        return strLJ;
    }

    public final void LIZIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearCache from ");
        sb.append(source);
        C21223317um.LIZLLL("ttlive_anchor_link_preload", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(source, "preloadFailed")) {
            Disposable disposable = this.LJIIIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJIIJ = true;
        }
        Disposable disposable2 = this.LJIIIIZZ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LJIIIIZZ = null;
        C210082172v c210082172vLIZJ = LIZJ();
        if (c210082172vLIZJ == null || !c210082172vLIZJ.LIZIZ() || (!Intrinsics.areEqual(source, "cacheConsumed") && !Intrinsics.areEqual(source, "preloadFailed"))) {
            this.LJII = null;
            this.LJ = 0L;
            ((HashSet) this.LJIIJJI.getValue()).clear();
        }
        this.LJFF = false;
        this.LJI = 0;
    }

    public final Pair<String, IRivalRankRecommendResponse> LIZ(int i) {
        long validInterval;
        Map<Long, IGroupRivals> groupRivals;
        IGroupRivals iGroupRivals;
        List<IBattleRival> rivals;
        String idStr;
        C210081172u c210081172u = this.LJII;
        if (c210081172u != null) {
            if (c210081172u.LIZIZ != i) {
                return TuplesKt.to("tabType mismatch", null);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - c210081172u.LIZJ;
            InterfaceC210083172w interfaceC210083172wLIZLLL = AnonymousClass1701.LIZ.LIZLLL();
            Intrinsics.checkNotNullParameter(interfaceC210083172wLIZLLL, "<this>");
            if (interfaceC210083172wLIZLLL.getValidInterval() <= 0) {
                validInterval = 6000;
            } else {
                validInterval = interfaceC210083172wLIZLLL.getValidInterval();
            }
            if (jCurrentTimeMillis > validInterval) {
                return TuplesKt.to("time expired", null);
            }
            IRivalRankRecommendResponse iRivalRankRecommendResponse = c210081172u.LIZ;
            C210082172v c210082172vLIZJ = LIZJ();
            if (c210082172vLIZJ != null && c210082172vLIZJ.LIZIZ()) {
                int iOrdinal = IGroupRivals.GroupType.GroupFeedRecommend.ordinal();
                IBattleRivalsWithTab tabRivals = iRivalRankRecommendResponse.getTabRivals();
                if (tabRivals != null && (groupRivals = tabRivals.getGroupRivals()) != null && (iGroupRivals = groupRivals.get(Long.valueOf(iOrdinal))) != null && (rivals = iGroupRivals.getRivals()) != null && (true ^ ((HashSet) this.LJIIJJI.getValue()).isEmpty())) {
                    ArrayList arrayList = new ArrayList();
                    for (IBattleRival iBattleRival : CollectionsKt___CollectionsKt.toList(rivals)) {
                        if (iBattleRival != null) {
                            HashSet hashSet = (HashSet) this.LJIIJJI.getValue();
                            IRoom room = iBattleRival.getRoom();
                            if (room != null) {
                                idStr = room.getIdStr();
                            } else {
                                idStr = null;
                            }
                            if (!CollectionsKt___CollectionsKt.contains(hashSet, idStr)) {
                                arrayList.add(iBattleRival);
                            }
                        }
                    }
                    if (arrayList.size() >= AnonymousClass1701.LIZ.LIZLLL().getValidRecCount() && iGroupRivals != null) {
                        iGroupRivals.setRivals(arrayList);
                    }
                }
            }
            return TuplesKt.to("", c210081172u.LIZ);
        }
        return TuplesKt.to("no cache", null);
    }

    public C210075172o(InterfaceC20896516jA interfaceC20896516jA, InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20896516jA;
        this.LIZIZ = interfaceC20901816k1;
    }

    public final void LJFF(int i, String statusMsg) {
        int iLJIIIIZZ;
        C20939316q4 c20939316q4X1;
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("first refresh recommend list, status: ");
        sb.append(statusMsg);
        C21223317um.LIZJ(4, "ttlive_anchor_link_preload", StringBuilderCache.release(sb), null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_msg", statusMsg);
        linkedHashMap.put("error_code", Integer.valueOf(i));
        C20902216k5 c20902216k5LIZLLL = LIZLLL();
        if (c20902216k5LIZLLL != null) {
            iLJIIIIZZ = c20902216k5LIZLLL.LJIIIIZZ();
        } else {
            iLJIIIIZZ = 0;
        }
        linkedHashMap.put("link_anchor_cnt", Integer.valueOf(iLJIIIIZZ));
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
            c20939316q4X1.LJJJJIZL("first_refresh_status", linkedHashMap);
        }
    }
}
