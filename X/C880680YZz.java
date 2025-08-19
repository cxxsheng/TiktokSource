package X;

import Y.ARunnableS357S0100000_21;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptUseSingletonExperiment;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.SearchWeakLiveAladdin;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.List;

/* renamed from: X.0YZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880680YZz implements a0.c, C0Y11 {
    public final C0Z2H a;
    public final Fragment b;
    public final String c;
    public C880700Ya1 d;
    public SearchScrollStateManager e;
    public final InterfaceC884120YfX f;
    public final TabFeedModel g;
    public final InterfaceC887870Yla<Object> h;
    public int i = -1;
    public int j;
    public final C0YR8 k;
    public MutableLiveData<C1175280ga3> l;

    /* renamed from: m, reason: collision with root package name */
    public SearchIntermediateViewModel f2607m;
    public MusicPlayHelper n;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0.c
    public final boolean LJJZZI() {
        return true;
    }

    @Override // X.C0Y11
    public final void jb() {
    }

    public final void LJFF() {
        ARunnableS357S0100000_21 aRunnableS357S0100000_21 = new ARunnableS357S0100000_21(this, 4);
        if (LIZIZ()) {
            ThreadUtils.runOnUiThread(aRunnableS357S0100000_21);
        }
    }

    public final void LIZJ() {
        List<Object> listLIZIZ = this.k.LIZIZ();
        if (!CollectionUtils.isEmpty(listLIZIZ)) {
            for (Object obj : listLIZIZ) {
                if (obj instanceof ViewOnAttachStateChangeListenerC868360XvD) {
                    ((ViewOnAttachStateChangeListenerC868360XvD) obj).onPause();
                }
                if (obj instanceof AbstractViewOnAttachStateChangeListenerC872800Y5r) {
                    ((AbstractViewOnAttachStateChangeListenerC872800Y5r) obj).onPause();
                }
                if (obj instanceof C0YJ2) {
                    ((C0YJ2) obj).onPause();
                }
            }
        }
        SearchMediaCenter.LIZ.LIZ();
    }

    public final boolean LIZIZ() {
        MutableLiveData<C1175280ga3> mutableLiveData = this.l;
        if (mutableLiveData != null && mutableLiveData.getValue() != null && this.l.getValue().LIZ != null && this.g != null && TextUtils.equals(this.l.getValue().LIZ.tabType, this.g.tabType) && this.l.getValue().LIZIZ == 3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
    
        if (r2 >= 0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r3 = this;
            X.0YR8 r0 = r3.k
            java.util.List r1 = r0.LIZIZ()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r1)
            if (r0 != 0) goto L38
            java.util.Iterator r2 = r1.iterator()
        L10:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.ViewOnAttachStateChangeListenerC868360XvD
            if (r0 == 0) goto L24
            r0 = r1
            X.0XvD r0 = (X.ViewOnAttachStateChangeListenerC868360XvD) r0
            r0.onResume()
        L24:
            boolean r0 = r1 instanceof X.AbstractViewOnAttachStateChangeListenerC872800Y5r
            if (r0 == 0) goto L2e
            r0 = r1
            X.0Y5r r0 = (X.AbstractViewOnAttachStateChangeListenerC872800Y5r) r0
            r0.onResume()
        L2e:
            boolean r0 = r1 instanceof X.C0YJ2
            if (r0 == 0) goto L10
            X.0YJ2 r1 = (X.C0YJ2) r1
            r1.onResume()
            goto L10
        L38:
            androidx.fragment.app.Fragment r0 = r3.b
            if (r0 == 0) goto L7b
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            boolean r0 = com.ss.android.ugc.aweme.partshow.helper.SearchPartShowPlayHelper.LIZ(r0)
            if (r0 != 0) goto L7b
        L46:
            androidx.fragment.app.Fragment r0 = r3.b
            X.0XiN r0 = X.C860970XjI.LIZ(r0)
            if (r0 == 0) goto L77
            androidx.fragment.app.Fragment r0 = r3.b
            if (r0 == 0) goto L81
            android.view.View r0 = r0.getView()
            if (r0 == 0) goto L81
            int r2 = r3.i
            r0 = -1
            r3.i = r0
            int r0 = r3.j
            if (r0 <= 0) goto L78
            if (r2 > 0) goto L64
            r2 = 1
        L64:
            androidx.fragment.app.Fragment r0 = r3.b
            X.C860970XjI.LIZ(r0)
            androidx.fragment.app.Fragment r0 = r3.b
            android.view.View r1 = r0.getView()
            X.0Ya2 r0 = new X.0Ya2
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L77:
            return
        L78:
            if (r2 < 0) goto L81
            goto L64
        L7b:
            com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter r0 = com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter.LIZ
            r0.LIZIZ()
            goto L46
        L81:
            r3.LJFF()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C880680YZz.LIZLLL():void");
    }

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        MusicPlayHelper musicPlayHelper = this.n;
        if (musicPlayHelper != null) {
            musicPlayHelper.sl1();
        }
        C0YZY.LIZ.LIZ(aweme);
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            SearchMediaCenter.LIZ.LJIILIIL();
        } else {
            SearchMediaCenter.LIZ.LJIIL();
        }
    }

    public final void LJ(boolean z) {
        boolean z2;
        boolean z3;
        Integer value = this.f2607m.tl1().getValue();
        if (value != null && value.intValue() != C1165780gKj.LIZIZ) {
            z2 = false;
        } else {
            z2 = true;
        }
        List<Object> listLIZIZ = this.k.LIZIZ();
        if (listLIZIZ == null) {
            return;
        }
        for (int i = 0; i < listLIZIZ.size(); i++) {
            Object obj = listLIZIZ.get(i);
            if (obj != null && (obj instanceof InterfaceC880830YaE)) {
                InterfaceC880830YaE interfaceC880830YaE = (InterfaceC880830YaE) obj;
                if (z && z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                interfaceC880830YaE.LLLII(z3);
            }
        }
    }

    public void onScrollVideoEvent(C21629419e5 c21629419e5) {
        Fragment fragment = this.b;
        Activity activityByContext = AhaUtil.LIZ().getActivityByContext(this.b.getContext());
        if (fragment.isVisible()) {
            if (C873440Y8d.LIZ && activityByContext != null) {
                int iHashCode = activityByContext.hashCode();
                int i = c21629419e5.LJIJJ;
                if (iHashCode != i && i != -1) {
                    return;
                }
            }
            if (c21629419e5.LIZ != 21) {
                return;
            }
            C878160YQh.LIZ.LIZ(null);
            Object obj = c21629419e5.LIZIZ;
            if (!(obj instanceof Aweme) || !c21629419e5.LJIIJ) {
                return;
            }
            Aweme aweme = (Aweme) obj;
            if (C881070Yac.LIZ(aweme)) {
                return;
            }
            int iLIZ = LIZ(aweme);
            int iLJFF = SearchMediaCenter.LJFF(iLIZ);
            if (iLIZ == -1) {
                return;
            }
            this.f.scrollToPositionWithOffset(iLIZ, iLJFF);
        }
    }

    public void onVideoEvent(C21629419e5 c21629419e5) {
        int i;
        Activity activity;
        boolean z;
        int iYk1;
        if (c21629419e5.LIZ == 21) {
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            if (SearchMediaCenter.LIZJ != this.b.getActivity().hashCode() && (!C873440Y8d.LIZ || this.b.getActivity() == null || this.b.getActivity().hashCode() != c21629419e5.LJIJJ)) {
                return;
            }
        }
        if (LIZIZ() && c21629419e5.LIZ == 21) {
            Fragment fragment = this.b;
            if (fragment != null && !fragment.isVisible()) {
                return;
            }
            Object obj = c21629419e5.LIZIZ;
            if (obj instanceof Aweme) {
                Aweme aweme = (Aweme) obj;
                if (c21629419e5.LJIIJ && aweme != null && LIZIZ() && !C881070Yac.LIZ(aweme)) {
                    int iLIZ = LIZ(aweme);
                    String aid = aweme.getAid();
                    InterfaceC1181330gjo interfaceC1181330gjoLIZ = SearchResultActivityStack.LIZ();
                    if (interfaceC1181330gjoLIZ == null) {
                        iYk1 = 0;
                    } else {
                        iYk1 = interfaceC1181330gjoLIZ.C1().Yk1(aid);
                    }
                    if (iLIZ >= 0 || iYk1 > 0) {
                        this.j = iYk1;
                        this.i = iLIZ;
                    }
                }
                boolean z2 = !c21629419e5.LJIIIZ;
                String str = c21629419e5.LIZLLL;
                long j = c21629419e5.LJFF;
                Fragment fragment2 = this.b;
                if (fragment2 != null) {
                    FragmentActivity activity2 = fragment2.getActivity();
                    Activity[] activityStack = ActivityStack.getActivityStack();
                    int length = activityStack.length;
                    while (true) {
                        length--;
                        if (length >= 0) {
                            activity = activityStack[length];
                            if (activity instanceof SearchResultActivity) {
                                break;
                            }
                        } else {
                            activity = null;
                            break;
                        }
                    }
                    if (activity2 == activity) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean zLIZLLL = C21629219e3.LIZLLL(str);
                    boolean z3 = !TextUtils.equals(str, this.c);
                    if (z && !zLIZLLL && z3) {
                        IPlayerManager iPlayerManagerLIZ = C0Y1L.LIZIZ().LIZ();
                        C0Y1L.LIZIZ().LIZLLL(null);
                        if (iPlayerManagerLIZ != null) {
                            iPlayerManagerLIZ.release();
                        }
                        int i2 = C0YVD.LIZJ;
                        C0LOC.LIZ.LIZIZ(iPlayerManagerLIZ);
                        return;
                    }
                }
                if (aweme != null) {
                    String strLIZ = p.LIZ(this.d.getIdentifier(), aweme.getAid());
                    q qVar = q.a.LIZ;
                    p pVarLIZJ = qVar.LIZJ(strLIZ);
                    if (pVarLIZJ == null) {
                        pVarLIZJ = new p(aweme, new C0Y1C(1), strLIZ);
                    }
                    pVarLIZJ.LJI = C0Y1L.LIZIZ().LIZ();
                    C0Y1L.LIZIZ().LIZLLL(null);
                    if (z2) {
                        i = 3;
                    } else {
                        i = 4;
                    }
                    pVarLIZJ.LIZIZ = i;
                    pVarLIZJ.LIZLLL = j;
                    qVar.LIZLLL(pVarLIZJ, strLIZ);
                }
            }
        }
    }

    public final int LIZ(Aweme aweme) {
        List<Object> listLJJIIZ;
        SearchWeakLiveAladdin searchWeakLiveAladdin;
        Aweme aweme2;
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        int iLJ = SearchMediaCenter.LJ();
        if (iLJ >= 0) {
            return iLJ;
        }
        if (iLJ == Integer.MIN_VALUE || aweme == null) {
            return -1;
        }
        int searchPosition = aweme.getSearchPosition();
        if (searchPosition >= 0) {
            return searchPosition;
        }
        String aid = aweme.getAid();
        InterfaceC887870Yla<Object> interfaceC887870Yla = this.h;
        if (interfaceC887870Yla == null || (listLJJIIZ = interfaceC887870Yla.LJJIIZ()) == null) {
            return -1;
        }
        int i = 0;
        for (Object obj : listLJJIIZ) {
            if (obj instanceof SearchMixFeed) {
                SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
                if (searchMixFeed.isAweme() && searchMixFeed.getAweme() != null && TextUtils.equals(aid, searchMixFeed.getAweme().getAid())) {
                    return i;
                }
                if (searchMixFeed.getFeedType() == 100) {
                    if (searchMixFeed.getAweme() != null && TextUtils.equals(aid, searchMixFeed.getAweme().getAid())) {
                        return i;
                    }
                } else {
                    if (searchMixFeed.getMovieInfo() != null && searchMixFeed.getMovieInfo().getAweme() != null && TextUtils.equals(aid, searchMixFeed.getMovieInfo().getAweme().getAid())) {
                        return i;
                    }
                    if (searchMixFeed.getFeedType() == 16 && searchMixFeed.getFirstEpisodeOfVideoMix() != null && TextUtils.equals(aid, searchMixFeed.getFirstEpisodeOfVideoMix().getAid())) {
                        return i;
                    }
                    if (searchMixFeed.getFeedType() == 59 && TextUtils.equals(aid, searchMixFeed.getChallengeList().get(0).getAwemes().get(0).getAid())) {
                        return i;
                    }
                    if (searchMixFeed.getFeedType() == 1048081 && searchMixFeed.getAweme() != null && TextUtils.equals(aid, searchMixFeed.getAweme().getAid())) {
                        return i;
                    }
                    if (C0YXY.LJ(searchMixFeed)) {
                        Aweme awemeLIZ = C0YXY.LIZ(searchMixFeed);
                        if (awemeLIZ != null && TextUtils.equals(aid, awemeLIZ.getAid())) {
                            return i;
                        }
                    } else if (searchMixFeed.getFeedType() == 65469 && searchMixFeed.getAdModuleInfo() != null) {
                        Aweme awemeLIZLLL = searchMixFeed.getAdModuleInfo().LIZLLL();
                        if (awemeLIZLLL != null && awemeLIZLLL.isAd() && AwemeRawAdExtensions.LIZIZ(awemeLIZLLL).getAdStyleType() == 8 && TextUtils.equals(aid, awemeLIZLLL.getAid())) {
                            return i;
                        }
                    } else if (searchMixFeed.getFeedType() == 60 && searchMixFeed.getHotSpot() != null && !CollectionUtils.isEmpty(searchMixFeed.getHotSpot().getAwemeCards())) {
                        Aweme aweme3 = searchMixFeed.getHotSpot().getAwemeCards().get(0);
                        if (aweme3 != null && TextUtils.equals(aid, aweme3.getAid())) {
                            return i;
                        }
                    } else if ((searchMixFeed.getFeedType() == 67 || searchMixFeed.getFeedType() == 68) && (searchWeakLiveAladdin = searchMixFeed.weakLiveAladdin) != null && !CollectionUtils.isEmpty(searchWeakLiveAladdin.awemeList)) {
                        Aweme aweme4 = searchMixFeed.weakLiveAladdin.awemeList.get(0);
                        if (aweme4 != null && TextUtils.equals(aid, aweme4.getAid())) {
                            return i;
                        }
                    } else if (searchMixFeed.getFeedType() == 61 && searchMixFeed.getWeakLiveAladdin() != null && !CollectionUtils.isEmpty(searchMixFeed.getWeakLiveAladdin().awemeList)) {
                        Aweme aweme5 = searchMixFeed.getWeakLiveAladdin().awemeList.get(0);
                        if (aweme5 != null && TextUtils.equals(aid, aweme5.getAid())) {
                            return i;
                        }
                    } else if (searchMixFeed.getFeedType() == 998 && searchMixFeed.getSearchCardInfo() != null) {
                        if (searchMixFeed.getSearchCardInfo().LIZLLL() != null && !CollectionUtils.isEmpty(searchMixFeed.getSearchCardInfo().LIZLLL().getDanmakuVideos()) && (aweme2 = searchMixFeed.getSearchCardInfo().LIZLLL().getDanmakuVideos().get(0)) != null && TextUtils.equals(aid, aweme2.getAid())) {
                            return i;
                        }
                    } else {
                        if (C0YXY.LIZLLL(aweme, searchMixFeed)) {
                            return i;
                        }
                        if (C0YXY.LIZJ(aweme, searchMixFeed)) {
                            return i;
                        }
                    }
                }
            } else if (obj instanceof DynamicCardData) {
                DynamicCardData dynamicCardData = (DynamicCardData) obj;
                if (C0YXY.LJ(dynamicCardData)) {
                    Aweme awemeLIZ2 = C0YXY.LIZ(dynamicCardData);
                    if (awemeLIZ2 != null && TextUtils.equals(aid, awemeLIZ2.getAid())) {
                        return i;
                    }
                } else if (C0YXY.LIZLLL(aweme, dynamicCardData)) {
                    return i;
                }
            } else {
                continue;
            }
            i++;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C880680YZz(X.C0Z2H r5, androidx.fragment.app.Fragment r6, android.view.View r7, com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract r8, X.InterfaceC884120YfX r9, com.ss.android.ugc.aweme.framework.tab.TabFeedModel r10, X.InterfaceC887870Yla<java.lang.Object> r11, X.C0YR8 r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C880680YZz.<init>(X.0Z2H, androidx.fragment.app.Fragment, android.view.View, com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract, X.0YfX, com.ss.android.ugc.aweme.framework.tab.TabFeedModel, X.0Yla, X.0YR8, java.lang.String):void");
    }
}
