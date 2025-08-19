package com.bytedance.android.live.revlink.impl.pk.dialog.vm;

import X.C0ZSE;
import X.C1758440vkd;
import X.C176Q;
import X.C176R;
import X.C20877716g8;
import X.C20901916k2;
import X.C20955616sh;
import X.C210148175j;
import X.C210159175u;
import X.C210166176b;
import X.C210174176j;
import X.C210175176k;
import X.C951570alE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS345S0200000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleRivalInviteButton;
import com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab;
import com.bytedance.android.livesdk.link.model.IGroupRivals;
import com.bytedance.android.livesdk.link.model.IPanelArea;
import com.bytedance.android.livesdk.link.model.IPkSubTab;
import com.bytedance.android.livesdk.link.model.IPkSubTabKey;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class RevLinkAnchorSubViewModel extends C176R {
    public boolean h;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f6107m;
    public boolean o;
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();
    public final MutableLiveData<List<Object>> j = new MutableLiveData<>();
    public final MutableLiveData<List<IPanelArea>> k = new MutableLiveData<>();
    public String n = "0";

    public final void initData() {
        Pair<String, C210175176k> pairLIZ;
        C210166176b.s.getClass();
        C210166176b c210166176bLIZIZ = C20877716g8.LIZIZ();
        if (c210166176bLIZIZ != null) {
            if (this.o) {
                C951570alE c951570alE = c210166176bLIZIZ.o;
                KProperty<?>[] kPropertyArr = C210166176b.f4389t;
                DisposableKt.bind(C0ZSE.LIZIZ((InterfaceC1162704Zy) c951570alE.LIZ(c210166176bLIZIZ, kPropertyArr[5]), new RevLinkAnchorSubViewModel$initData$1$1(this)), this.c);
                DisposableKt.bind(C0ZSE.LIZIZ((InterfaceC1162704Zy) c210166176bLIZIZ.p.LIZ(c210166176bLIZIZ, kPropertyArr[6]), new RevLinkAnchorSubViewModel$initData$1$2(this)), this.c);
            } else {
                DisposableKt.bind(c210166176bLIZIZ.al1().onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new RevLinkAnchorSubViewModel$initData$1$3(this), MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)), this.c);
                DisposableKt.bind(((InterfaceC1616790s4A) c210166176bLIZIZ.n.LIZ(c210166176bLIZIZ, C210166176b.f4389t[4])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new RevLinkAnchorSubViewModel$initData$1$4(this), MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE)), this.c);
            }
        }
        if (!this.o) {
            C210174176j c210174176jFl1 = C176R.fl1();
            if (c210174176jFl1 != null && (pairLIZ = c210174176jFl1.LIZ(this.f6107m, this.n)) != null) {
                il1(this.f6107m, new AObjectS345S0200000_43(this, pairLIZ, 25));
                return;
            }
            C210174176j c210174176jFl12 = C176R.fl1();
            if (c210174176jFl12 != null && c210174176jFl12.LJI(this.f6107m, this.n)) {
                return;
            }
            this.i.setValue(Boolean.TRUE);
            this.h = false;
            C176R.al1(this, this.f6107m, "init", this.n, 8);
        }
    }

    public final void jl1(Pair<String, C1758440vkd> pair) {
        if (pair == null) {
            return;
        }
        String first = pair.getFirst();
        int i = pair.getSecond().LIZ;
        String str = pair.getSecond().LIZIZ;
        if (Intrinsics.areEqual(first, "init")) {
            IRivalRankRecommendResponse.LoadType loadType = IRivalRankRecommendResponse.LoadType.OnlyCommonPanel;
            if ((i == loadType.ordinal() && i == this.f6107m && Intrinsics.areEqual(str, this.n)) || (i != loadType.ordinal() && i == this.f6107m)) {
                this.i.setValue(Boolean.FALSE);
            }
        }
    }

    public final void ll1(Pair<String, C210175176k> pair) {
        if (pair == null) {
            return;
        }
        String first = pair.getFirst();
        int i = pair.getSecond().LIZ;
        if ((Intrinsics.areEqual(pair.getSecond().LIZIZ, this.n) && this.l) || this.o || (i != IRivalRankRecommendResponse.LoadType.OnlyCommonPanel.ordinal() && i == this.f6107m)) {
            if (this.h) {
                if (this.f6107m == IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal()) {
                    if (Intrinsics.areEqual(first, "init") || Intrinsics.areEqual(first, "cache")) {
                        return;
                    }
                } else if (Intrinsics.areEqual(first, "init") || Intrinsics.areEqual(first, "cache") || Intrinsics.areEqual(first, "timer")) {
                    return;
                }
            }
            kl1(pair);
        }
    }

    public final void kl1(Pair<String, C210175176k> pair) {
        IBattleRivalsWithTab tabRivals;
        Map<Long, IGroupRivals> groupRivals;
        IGroupRivals iGroupRivals;
        List<IBattleRival> rivals;
        HashSet hashSet;
        C20955616sh c20955616shLJJJLIIL;
        IBattleRivalInviteButton inviteButton;
        String ownerUserIdString;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Object next;
        String activityId;
        IPkSubTabKey key;
        this.h = true;
        if (this.l) {
            List<IPkSubTab> subTabs = pair.getSecond().LIZJ.getSubTabs();
            if (subTabs != null) {
                Iterator<T> it = subTabs.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        IPkSubTab iPkSubTab = (IPkSubTab) next;
                        if (iPkSubTab != null && (key = iPkSubTab.getKey()) != null) {
                            activityId = key.getActivityId();
                        } else {
                            activityId = null;
                        }
                        if (Intrinsics.areEqual(activityId, this.n)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                IPkSubTab iPkSubTab2 = (IPkSubTab) next;
                if (iPkSubTab2 != null) {
                    this.k.setValue(iPkSubTab2.getAreas());
                    return;
                }
                return;
            }
            return;
        }
        if (this.f6107m == IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal() && (tabRivals = pair.getSecond().LIZJ.getTabRivals()) != null && (groupRivals = tabRivals.getGroupRivals()) != null && (iGroupRivals = groupRivals.get(Long.valueOf(IGroupRivals.GroupType.GroupFeedRecommend.ordinal()))) != null && (rivals = iGroupRivals.getRivals()) != null) {
            C210166176b c210166176bDl1 = C176R.dl1();
            if (c210166176bDl1 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c210166176bDl1.k.LIZ(c210166176bDl1, C210166176b.f4389t[1])) != null) {
                interfaceC1162304Zu.setValue(iGroupRivals.getImprId());
            }
            C210166176b c210166176bDl12 = C176R.dl1();
            if (c210166176bDl12 != null) {
                c210166176bDl12.g = iGroupRivals.getSelectType();
            }
            MutableLiveData<List<Object>> mutableLiveData = this.j;
            String imprId = iGroupRivals.getImprId();
            long skinType = pair.getSecond().LIZJ.getSkinType();
            String source = pair.getFirst();
            Intrinsics.checkNotNullParameter(source, "source");
            ArrayList arrayList = new ArrayList();
            C210166176b c210166176bDl13 = C176R.dl1();
            if (c210166176bDl13 != null) {
                hashSet = (HashSet) c210166176bDl13.h.getValue();
            } else {
                hashSet = null;
            }
            int i = 0;
            int i2 = 0;
            for (IBattleRival iBattleRival : rivals) {
                IRoom room = iBattleRival.getRoom();
                if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null || hashSet == null || !hashSet.contains(ownerUserIdString)) {
                    int i3 = 105;
                    if (iBattleRival.getServerInviteType() != 105) {
                        i3 = 1;
                    }
                    C210148175j c210148175jZk1 = C176R.Zk1(i3, skinType, iBattleRival, imprId);
                    c210148175jZk1.LJIILLIIL = i2;
                    c210148175jZk1.LJIIIIZZ = true;
                    if (iBattleRival.getServerInviteType() == 106) {
                        c210148175jZk1.LJ = iBattleRival.getServerInviteType();
                    } else {
                        c210148175jZk1.LJ = 2;
                    }
                    c210148175jZk1.LJIIZILJ = iBattleRival.getRankSeasonInfo();
                    IBattleRival iBattleRival2 = c210148175jZk1.LIZ;
                    if (iBattleRival2 == null || (inviteButton = iBattleRival2.getInviteButton()) == null || !inviteButton.getForbidden()) {
                        arrayList.add(c210148175jZk1);
                    }
                    if (C210159175u.LIZ(c210148175jZk1, 0)) {
                        i++;
                    }
                    i2++;
                }
            }
            if ((true ^ arrayList.isEmpty()) && (c20955616shLJJJLIIL = C20901916k2.LJJJLIIL()) != null) {
                c20955616shLJJJLIIL.LJII = (i + 0.0f) / arrayList.size();
            }
            mutableLiveData.setValue(arrayList);
        }
        if (hl1() != null) {
            C176Q.LIZJ(this.f6107m, pair.getSecond().LIZLLL, pair.getFirst());
        }
        C210174176j c210174176jFl1 = C176R.fl1();
        if (c210174176jFl1 == null) {
            return;
        }
        C210174176j.LJIIIZ(this.f6107m, c210174176jFl1, pair.getFirst());
    }
}
