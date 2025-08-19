package X;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.model.SugMonitorBean;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.interaction.api.mention.IMentionView;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244161Cln implements InterfaceC1062900den, InterfaceC2243931ClQ, InterfaceC2244091Clg {
    public InterfaceC2244081Clf LIZ;
    public final C2244201Clr LIZIZ;
    public final IMentionView LIZJ;
    public final ConcurrentHashMap<String, C2244181Clp> LIZLLL;
    public final int LJ;
    public C2244181Clp LJFF;
    public String LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final Set<String> LJIIIZ;
    public final ArrayMap<String, String> LJIIJ;
    public String LJIIJJI;
    public final Set<InterfaceC1063170dfE> LJIIL;

    @Override // X.InterfaceC1062900den
    public final Set<String> LIZIZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1062900den
    public final String LIZ() {
        return this.LIZ.getName();
    }

    @Override // X.InterfaceC1062900den
    public final void LJIIL() {
        this.LIZLLL.clear();
    }

    @Override // X.InterfaceC1062900den
    public final void LIZLLL() {
        this.LJIIJJI = String.valueOf(System.currentTimeMillis());
    }

    @Override // X.InterfaceC1062900den
    public final SummonFriendList LJIIIIZZ() {
        SummonFriendList summonFriendList;
        C2244181Clp c2244181Clp = this.LJFF;
        if (c2244181Clp == null || (summonFriendList = c2244181Clp.LIZIZ) == null) {
            return new SummonFriendList(CollectionsKt__CollectionsKt.emptyList(), 0L, false, "");
        }
        return summonFriendList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Clo] */
    @Override // X.InterfaceC1062900den
    public final void onCreate() {
        this.LJI = "";
        this.LIZIZ.LIZIZ(new InterfaceC2244191Clq() { // from class: X.1Clo
            /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[PHI: r3
              0x007c: PHI (r3v3 boolean) = (r3v0 boolean), (r3v5 boolean) binds: [B:25:0x0069, B:30:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC2244191Clq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C1759310vm2 r14) {
                /*
                    Method dump skipped, instructions count: 320
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2244171Clo.LIZ(X.0vm2):void");
            }
        }, TimeUnit.MILLISECONDS);
    }

    @Override // X.InterfaceC1062900den
    public final void onDestroy() {
        this.LIZLLL.clear();
        this.LJIIIZ.clear();
        Disposable disposable = this.LIZIZ.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        IMentionView iMentionView = this.LIZJ;
        if (iMentionView != null) {
            iMentionView.onDestroy();
        }
    }

    @Override // X.InterfaceC1062900den
    public final void LJIILJJIL(boolean z) {
        this.LJIIIIZZ = z;
    }

    @Override // X.InterfaceC1062900den
    public final void LIZJ(Set<InterfaceC1063170dfE> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        this.LJIIL.addAll(listeners);
    }

    public final void LJIIZILJ(String keyword) {
        IMentionView iMentionView;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        boolean z = !Intrinsics.areEqual(this.LJI, keyword);
        this.LJII = z;
        if (z && (iMentionView = this.LIZJ) != null) {
            iMentionView.onSearchKeyChanged(this.LJI, keyword);
        }
        this.LJI = keyword;
    }

    public C2244161Cln(IMentionView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = new C2244031Cla("");
        this.LIZIZ = new C2244201Clr();
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = 50;
        this.LJI = "";
        this.LJIIIZ = new LinkedHashSet();
        this.LJIIJ = new ArrayMap<>();
        this.LJIIJJI = String.valueOf(System.currentTimeMillis());
        this.LJIIL = new LinkedHashSet();
        this.LIZJ = view;
    }

    @Override // X.InterfaceC1062900den
    public final User LJI(String uid) {
        String uid2;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Iterator<Map.Entry<String, C2244181Clp>> it = this.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            SummonFriendList summonFriendList = it.next().getValue().LIZIZ;
            List listLIZ = C0G0D.LIZ(summonFriendList.getItems());
            List<SummonFriendItem> recentlyAtItems = summonFriendList.getRecentlyAtItems();
            if (recentlyAtItems == null) {
                recentlyAtItems = CollectionsKt__CollectionsKt.emptyList();
            }
            for (SummonFriendItem summonFriendItem : CollectionsKt___CollectionsKt.plus((Collection) listLIZ, (Iterable) recentlyAtItems)) {
                User user = summonFriendItem.getUser();
                if (user != null) {
                    uid2 = user.getUid();
                } else {
                    uid2 = null;
                }
                if (Intrinsics.areEqual(uid2, uid)) {
                    return summonFriendItem.getUser();
                }
            }
        }
        return null;
    }

    public final void LJIILL(SugMonitorBean sugMonitorBean) {
        if (sugMonitorBean != null && !this.LJIIJ.containsKey(sugMonitorBean.getImprId())) {
            this.LJIIJ.put(sugMonitorBean.getImprId(), null);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("words_source", "mention_sug");
            eventMapBuilderNewBuilder.appendParam("search_position", UGCMonitor.EVENT_COMMENT);
            eventMapBuilderNewBuilder.appendParam("impr_id", sugMonitorBean.getImprId());
            eventMapBuilderNewBuilder.appendParam("query_id", sugMonitorBean.getQueryId());
            eventMapBuilderNewBuilder.appendParam("raw_query", sugMonitorBean.getRawQuery());
            eventMapBuilderNewBuilder.appendParam("sug_session_id", sugMonitorBean.getSugSessionId());
            eventMapBuilderNewBuilder.appendParam("words_num", sugMonitorBean.getWordsNum());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.mention.presenter.MentionBasePresenter", "com.ss.android.ugc.aweme.interaction.mention.presenter.MentionBasePresenter", "sendTrendingShowMob", "(Lcom/ss/android/ugc/aweme/friends/model/SugMonitorBean;)V", "0");
        }
    }

    @Override // X.InterfaceC2244091Clg
    public final void LJIIJ(int i, boolean z) {
        LJ(i, "", z);
    }

    @Override // X.InterfaceC1062900den
    public final void LJIILIIL(boolean z, boolean z2) {
        this.LIZIZ.LIZ("", z, z2);
    }

    @Override // X.InterfaceC2244091Clg
    public final void LJIIIZ(SummonFriendList users, boolean z) {
        Intrinsics.checkNotNullParameter(users, "users");
        LJII("", users, z);
    }

    @Override // X.InterfaceC1062900den
    public final void LJIIJJI(String uid, boolean z) {
        String uid2;
        IMentionView iMentionView;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (this.LJIIIIZZ && !TextUtils.isEmpty(uid)) {
            if (z) {
                this.LJIIIZ.add(uid);
            } else if (this.LJIIIZ.contains(uid)) {
                this.LJIIIZ.remove(uid);
            }
            for (Map.Entry<String, C2244181Clp> entry : this.LIZLLL.entrySet()) {
                SummonFriendList summonFriendList = entry.getValue().LIZIZ;
                List listLIZ = C0G0D.LIZ(summonFriendList.getItems());
                List<SummonFriendItem> recentlyAtItems = summonFriendList.getRecentlyAtItems();
                if (recentlyAtItems == null) {
                    recentlyAtItems = CollectionsKt__CollectionsKt.emptyList();
                }
                for (SummonFriendItem summonFriendItem : CollectionsKt___CollectionsKt.plus((Collection) listLIZ, (Iterable) recentlyAtItems)) {
                    User user = summonFriendItem.getUser();
                    if (user != null) {
                        uid2 = user.getUid();
                    } else {
                        uid2 = null;
                    }
                    if (Intrinsics.areEqual(uid2, uid)) {
                        summonFriendItem.setChecked(z);
                        if (Intrinsics.areEqual(this.LJI, entry.getKey()) && (iMentionView = this.LIZJ) != null) {
                            Intrinsics.checkNotNull(summonFriendItem);
                            iMentionView.refreshItem(summonFriendItem);
                        }
                    }
                }
            }
            Iterator<InterfaceC1063170dfE> it = this.LJIIL.iterator();
            while (it.hasNext()) {
                it.next().LIZ(uid, z);
            }
        }
    }

    @Override // X.InterfaceC1062900den
    public final void LJFF(String keyword, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZIZ.LIZ(keyword, z, z2);
    }

    public final void LJIILLIIL(String str, SummonFriendList summonFriendList, boolean z) {
        if (!Intrinsics.areEqual(str, this.LJI)) {
            return;
        }
        IMentionView iMentionView = this.LIZJ;
        if (iMentionView != null) {
            iMentionView.onUserListLoadComplete(str, z, true);
        }
        if (Intrinsics.areEqual(this.LJI, "")) {
            IMentionView iMentionView2 = this.LIZJ;
            if (iMentionView2 != null) {
                iMentionView2.showDefaultUserList(summonFriendList, z);
                return;
            }
            return;
        }
        IMentionView iMentionView3 = this.LIZJ;
        if (iMentionView3 == null) {
            return;
        }
        iMentionView3.showSearchUserList(str, summonFriendList, z);
    }

    @Override // X.InterfaceC2244091Clg
    public final void LJ(int i, String keyword, boolean z) {
        C2244181Clp c2244181Clp;
        SummonFriendList summonFriendList;
        List<SummonFriendItem> items;
        C2244181Clp c2244181Clp2;
        boolean z2;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (!Intrinsics.areEqual(keyword, this.LJI)) {
            return;
        }
        IMentionView iMentionView = this.LIZJ;
        if (iMentionView != null) {
            if (!z) {
                z2 = true;
            } else {
                z2 = false;
            }
            iMentionView.onUserListLoadComplete(keyword, z2, false);
        }
        if ((z && (c2244181Clp2 = this.LJFF) != null && c2244181Clp2.LIZ) || (c2244181Clp = this.LJFF) == null || (summonFriendList = c2244181Clp.LIZIZ) == null || (items = summonFriendList.getItems()) == null || items.isEmpty()) {
            IMentionView iMentionView2 = this.LIZJ;
            if (iMentionView2 != null) {
                iMentionView2.showUserListError(keyword, i);
                return;
            }
            return;
        }
        IMentionView iMentionView3 = this.LIZJ;
        if (iMentionView3 == null) {
            return;
        }
        iMentionView3.showFooter();
    }

    @Override // X.InterfaceC2244091Clg
    public final void LJII(String keyword, SummonFriendList users, boolean z) {
        C2244181Clp c2244181Clp;
        String uid;
        String uid2;
        String uid3;
        String uid4;
        String uid5;
        String uid6;
        String uid7;
        List<SummonFriendItem> items;
        SugMonitorBean sugMonitorBean;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(users, "users");
        SugMonitorBean sugMonitorBean2 = users.sugMonitorBean;
        if (sugMonitorBean2 != null) {
            sugMonitorBean2.setSugSessionId(this.LJIIJJI);
        }
        List<SummonFriendItem> items2 = users.getItems();
        boolean z2 = true;
        if (items2 != null && !items2.isEmpty() && (items = users.getItems()) != null) {
            for (SummonFriendItem summonFriendItem : items) {
                if (summonFriendItem != null && (sugMonitorBean = summonFriendItem.sugMonitorBean) != null) {
                    sugMonitorBean.setSugSessionId(this.LJIIJJI);
                }
            }
        }
        List<SummonFriendItem> items3 = users.getItems();
        if (items3 != null && !items3.isEmpty()) {
            if (!Intrinsics.areEqual(this.LJI, keyword)) {
                c2244181Clp = this.LIZLLL.get(keyword);
                if (c2244181Clp == null) {
                    c2244181Clp = new C2244181Clp(new SummonFriendList(new ArrayList(), 0L, true, keyword), 5);
                }
            } else {
                c2244181Clp = this.LJFF;
                if (c2244181Clp == null) {
                    return;
                }
            }
            SummonFriendList summonFriendList = c2244181Clp.LIZIZ;
            summonFriendList.sugMonitorBean = users.sugMonitorBean;
            summonFriendList.setHasMore(users.isHasMore());
            summonFriendList.setCursor(users.getCursor());
            List<SummonFriendItem> items4 = users.getItems();
            if (items4 == null) {
                items4 = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = items4.iterator();
            while (true) {
                String uid8 = null;
                String str = "";
                if (!it.hasNext()) {
                    break;
                }
                SummonFriendItem summonFriendItem2 = (SummonFriendItem) it.next();
                if (summonFriendItem2 != null) {
                    User user = summonFriendItem2.getUser();
                    if (user != null) {
                        uid5 = user.getUid();
                    } else {
                        uid5 = null;
                    }
                    if (!TextUtils.isEmpty(uid5)) {
                        Set<String> set = c2244181Clp.LIZJ;
                        User user2 = summonFriendItem2.getUser();
                        if (user2 != null) {
                            uid6 = user2.getUid();
                        } else {
                            uid6 = null;
                        }
                        if (!CollectionsKt___CollectionsKt.contains(set, uid6)) {
                            Set<String> set2 = this.LJIIIZ;
                            User user3 = summonFriendItem2.getUser();
                            if (user3 != null) {
                                uid8 = user3.getUid();
                            }
                            summonFriendItem2.setChecked(CollectionsKt___CollectionsKt.contains(set2, uid8));
                            Set<String> set3 = c2244181Clp.LIZJ;
                            User user4 = summonFriendItem2.getUser();
                            if (user4 != null && (uid7 = user4.getUid()) != null) {
                                str = uid7;
                            }
                            set3.add(str);
                            arrayList.add(summonFriendItem2);
                        }
                    }
                }
            }
            users.setItems(arrayList);
            List<SummonFriendItem> recentlyAtItems = users.getRecentlyAtItems();
            ArrayList arrayList2 = new ArrayList();
            if (recentlyAtItems != null) {
                for (SummonFriendItem summonFriendItem3 : recentlyAtItems) {
                    if (summonFriendItem3 != null) {
                        User user5 = summonFriendItem3.getUser();
                        if (user5 != null) {
                            uid = user5.getUid();
                        } else {
                            uid = null;
                        }
                        if (!TextUtils.isEmpty(uid)) {
                            Set<String> set4 = this.LJIIIZ;
                            User user6 = summonFriendItem3.getUser();
                            if (user6 != null) {
                                uid2 = user6.getUid();
                            } else {
                                uid2 = null;
                            }
                            summonFriendItem3.setChecked(CollectionsKt___CollectionsKt.contains(set4, uid2));
                            Set<String> set5 = c2244181Clp.LIZJ;
                            User user7 = summonFriendItem3.getUser();
                            if (user7 != null) {
                                uid3 = user7.getUid();
                            } else {
                                uid3 = null;
                            }
                            if (!CollectionsKt___CollectionsKt.contains(set5, uid3)) {
                                Set<String> set6 = c2244181Clp.LIZJ;
                                User user8 = summonFriendItem3.getUser();
                                if (user8 == null || (uid4 = user8.getUid()) == null) {
                                    uid4 = "";
                                }
                                set6.add(uid4);
                            }
                            arrayList2.add(summonFriendItem3);
                        }
                    }
                }
            }
            users.setRecentlyAtItems(arrayList2);
            List<SummonFriendItem> items5 = c2244181Clp.LIZIZ.getItems();
            if (items5 != null) {
                items5.addAll(C0G0D.LIZ(users.getItems()));
            }
            if (!z) {
                c2244181Clp.LIZIZ.setRecentlyAtItems(users.getRecentlyAtItems());
            }
            if (Intrinsics.areEqual(this.LJI, keyword)) {
                LJIILL(summonFriendList.sugMonitorBean);
                if (this.LJII) {
                    LJIILLIIL(keyword, summonFriendList, false);
                } else {
                    C2244181Clp c2244181Clp2 = this.LJFF;
                    if (c2244181Clp2 == null || c2244181Clp2.LIZ) {
                        z2 = false;
                    }
                    LJIILLIIL(keyword, users, z2);
                }
            }
            this.LJII = false;
            SummonFriendList summonFriendList2 = c2244181Clp.LIZIZ;
            Set<String> uidSet = c2244181Clp.LIZJ;
            Intrinsics.checkNotNullParameter(summonFriendList2, "summonFriendList");
            Intrinsics.checkNotNullParameter(uidSet, "uidSet");
            C2244181Clp c2244181Clp3 = new C2244181Clp(false, summonFriendList2, uidSet);
            if (Intrinsics.areEqual(this.LJI, keyword)) {
                this.LJFF = c2244181Clp3;
            }
            this.LIZLLL.put(keyword, c2244181Clp3);
            if (this.LIZLLL.size() > this.LJ) {
                Iterator<Map.Entry<String, C2244181Clp>> it2 = this.LIZLLL.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry<String, C2244181Clp> next = it2.next();
                    if (!TextUtils.isEmpty(next.getKey()) && !Intrinsics.areEqual(next.getKey(), this.LJI) && !Intrinsics.areEqual(next.getKey(), "")) {
                        it2.remove();
                    }
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(this.LJI, keyword)) {
            LJIILL(users.sugMonitorBean);
            LJ(2, keyword, !z);
        }
    }
}
