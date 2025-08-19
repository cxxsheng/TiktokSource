package X;

import Y.AObjectS159S0100000_21;
import Y.ARunnableS357S0100000_21;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.flowfeed.adapter.FlowFeedPlayerHolder;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.i;
import com.ss.android.ugc.aweme.flowfeed.utils.k;
import com.ss.android.ugc.aweme.flowfeed.utils.t;
import com.ss.android.ugc.aweme.flowfeed.utils.v;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptPreloadExperiment;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptUseSingletonExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ugc.aweme.CircleTipStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YVO, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YVO<T extends BaseFlowFeed> extends AbstractC1331840keZ<T> implements C0YJ2, C0Y11, a0.c {
    public final a0 B;
    public InterfaceC868510XvS E;
    public InterfaceC872790Y5q F;
    public InterfaceC869940Xxl G;
    public InterfaceC872300Y3t H;
    public final RecyclerView I;

    /* renamed from: J, reason: collision with root package name */
    public String f2602J;
    public String K;
    public String L;
    public String M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f2603O;
    public boolean R;
    public int U;
    public final String V;
    public final Set<ViewOnAttachStateChangeListenerC868360XvD> C = new LinkedHashSet();
    public final Set<AbstractViewOnAttachStateChangeListenerC872800Y5r> D = new LinkedHashSet();
    public final FlowFeedPlayerHolder P = FlowFeedPlayerHolder.instance;
    public boolean Q = false;
    public int S = -1;
    public int T = -1;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0.c
    public final boolean LJJZZI() {
        return true;
    }

    @Override // X.C0Y11
    public final void jb() {
    }

    @Override // X.C0YJ2
    public final void onStop() {
    }

    @Override // X.C0YJ2
    public final void onDestroy() {
        a0 a0Var = this.B;
        if (a0Var != null) {
            a0Var.LIZ();
        }
        FlowFeedPlayerHolder flowFeedPlayerHolder = this.P;
        if (flowFeedPlayerHolder != null) {
            Context context = this.H.getContext();
            IPlayerManager iPlayerManager = flowFeedPlayerHolder.LIZ.get(context);
            if (iPlayerManager != null) {
                iPlayerManager.setOnUIPlayListener(null);
                iPlayerManager.release();
            }
            flowFeedPlayerHolder.LIZ.remove(context);
            flowFeedPlayerHolder.LIZIZ.remove(context);
        }
    }

    @Override // X.C0YJ2
    public final void onPause() {
        if (!CollectionUtils.isEmpty(this.C)) {
            Iterator<ViewOnAttachStateChangeListenerC868360XvD> it = this.C.iterator();
            while (it.hasNext()) {
                it.next().onPause();
            }
        }
        if (!CollectionUtils.isEmpty(this.D)) {
            Iterator<AbstractViewOnAttachStateChangeListenerC872800Y5r> it2 = this.D.iterator();
            while (it2.hasNext()) {
                it2.next().onPause();
            }
        }
    }

    public final void LLZ() {
        if (!CollectionUtils.isEmpty(this.C)) {
            for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.C) {
                if (viewOnAttachStateChangeListenerC868360XvD instanceof C868340XvB) {
                    ((C868340XvB) viewOnAttachStateChangeListenerC868360XvD).pauseVideo();
                }
            }
        }
        if (!CollectionUtils.isEmpty(this.D)) {
            for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.D) {
                if (abstractViewOnAttachStateChangeListenerC872800Y5r instanceof C872840Y5v) {
                    ((C872870Y5y) abstractViewOnAttachStateChangeListenerC872800Y5r.S).LJIJI();
                }
            }
        }
    }

    @Override // X.C0YJ2
    public final void onResume() {
        if (!CollectionUtils.isEmpty(this.C)) {
            Iterator<ViewOnAttachStateChangeListenerC868360XvD> it = this.C.iterator();
            while (it.hasNext()) {
                it.next().onResume();
            }
        }
        if (!CollectionUtils.isEmpty(this.D)) {
            Iterator<AbstractViewOnAttachStateChangeListenerC872800Y5r> it2 = this.D.iterator();
            while (it2.hasNext()) {
                it2.next().onResume();
            }
        }
        if (this.B != null) {
            ThreadUtils.runOnUiThread(new ARunnableS357S0100000_21(this, 10));
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<T> list) {
        LLZIL(list, true);
        super.LLLLZI(list);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<T> list) {
        LLZIL(list, false);
        super.setData(list);
    }

    public final BaseFlowFeed LLLZIL(int i) {
        List<T> list;
        if (i < 0 || i >= getBasicItemCount() || (list = this.mItems) == null) {
            return null;
        }
        return list.get(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        InterfaceC869940Xxl interfaceC869940Xxl = this.G;
        if (interfaceC869940Xxl != null) {
            interfaceC869940Xxl.LJFF(viewHolder);
        }
        if (viewHolder instanceof ViewOnAttachStateChangeListenerC868360XvD) {
            this.C.add(viewHolder);
        }
        if (viewHolder instanceof AbstractViewOnAttachStateChangeListenerC872800Y5r) {
            this.D.add(viewHolder);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (viewHolder instanceof ViewOnAttachStateChangeListenerC868360XvD) {
            this.C.remove(viewHolder);
        }
        if (viewHolder instanceof AbstractViewOnAttachStateChangeListenerC872800Y5r) {
            this.D.remove(viewHolder);
        }
    }

    public final int LLLZI(String str) {
        if (this.mItems == null) {
            return -1;
        }
        for (int i = 0; i < this.mItems.size(); i++) {
            BaseFlowFeed baseFlowFeedLLLZIL = LLLZIL(i);
            if (baseFlowFeedLLLZIL.getAweme() != null && TextUtils.equals(baseFlowFeedLLLZIL.getAweme().getAid(), str)) {
                return i;
            }
        }
        return -1;
    }

    public final void LLLZZ(int i) {
        try {
            if (this.mItems.size() == 0) {
                notifyDataSetChanged();
            } else {
                notifyItemRemoved(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.ada.flo28", "norem", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException("FeedAdapter_NotifyRemove_Crash", e);
        }
    }

    public final void LLZILL(final int i) {
        List<T> list = this.mItems;
        if (list == null) {
            return;
        }
        list.remove(i);
        if (this.I.isComputingLayout()) {
            TimonTransmit.android_view_View_post(this.I, new Runnable() { // from class: X.0YVQ
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLLZZ(i);
                }
            });
        } else {
            LLLZZ(i);
        }
        a0 a0Var = this.B;
        a0Var.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RecyclerViewScrollStateManager_dispatchPlayTargetChangedEventInDelay");
        transmitHandler.postDelayed(new ARunnableS357S0100000_21(a0Var, 9), 500L);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        T t2;
        List<T> list = this.mItems;
        if (list == null || (t2 = list.get(i)) == null || t2.getFeedType() != 65280) {
            return -1;
        }
        return LLLZIIL(t2.getAweme());
    }

    public static int LLLZIIL(Aweme aweme) {
        if (aweme == null) {
            return -1;
        }
        if (aweme.isAwemeFromXiGua()) {
            return 24;
        }
        if (aweme.isAd()) {
            return -1;
        }
        CircleTipStruct circleTipStruct = aweme.circleInfo;
        if (circleTipStruct != null && circleTipStruct.contentType == 1 && aweme.getLiveRoom() != null) {
            return 25;
        }
        if (aweme.isPureText()) {
            return 55;
        }
        if (i.LIZIZ(aweme)) {
            return 16;
        }
        if (i.LIZ(aweme)) {
            return 17;
        }
        if (aweme.getAwemeType() == 13) {
            if (aweme.getForwardItem() == null) {
                return 20;
            }
            if (i.LIZIZ(aweme.getForwardItem())) {
                return 18;
            }
            if (i.LIZ(aweme.getForwardItem())) {
                return 19;
            }
        }
        return -1;
    }

    public final RecyclerView.ViewHolder LLLZL(Aweme aweme) {
        Aweme aweme2;
        Pair<Integer, Integer> pairLIZIZ = C0MF9.LIZIZ(this.I);
        List<T> list = this.mItems;
        if (CollectionUtils.isEmpty(list)) {
            return null;
        }
        for (int iIntValue = pairLIZIZ.first.intValue(); iIntValue <= pairLIZIZ.second.intValue(); iIntValue++) {
            if (iIntValue < list.size() && iIntValue >= 0 && this.mItems.get(iIntValue).getFeedType() == 65280 && (aweme2 = list.get(iIntValue).getAweme()) != null && aweme2.getAid() != null && aweme2.getAid().equals(aweme.getAid())) {
                return this.I.findViewHolderForAdapterPosition(iIntValue);
            }
        }
        return null;
    }

    public C0YVO(NestedScrollingRecyclerView nestedScrollingRecyclerView) {
        this.V = "scene_flow_feed";
        this.I = nestedScrollingRecyclerView;
        a0 a0Var = new a0(nestedScrollingRecyclerView, (t) null, this);
        this.B = a0Var;
        a0Var.LJII = new v(nestedScrollingRecyclerView, a0Var);
        if (FlowFeedPlayOptPreloadExperiment.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene_flow_feed");
            sb.append(getClass().getSimpleName());
            sb.append(hashCode());
            String strLIZIZ = C20058113Tk.LIZIZ(StringBuilderCache.release(sb));
            this.V = strLIZIZ;
            IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
            if (iVideoPreloadManagerLIZ != null) {
                if (!TextUtils.isEmpty(C20058113Tk.LIZLLL())) {
                    iVideoPreloadManagerLIZ.LJIJ(strLIZIZ, C20058113Tk.LIZLLL());
                } else {
                    iVideoPreloadManagerLIZ.LJIJ(strLIZIZ, null);
                }
                iVideoPreloadManagerLIZ.LJJJJLI(strLIZIZ);
            }
        }
        if (nestedScrollingRecyclerView.getContext() instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) nestedScrollingRecyclerView.getContext();
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLI(fragmentActivity, fragmentActivity, new AObjectS159S0100000_21(this, 375));
        }
    }

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
        Aweme aweme2;
        Object objFindViewHolderForAdapterPosition;
        Pair<Integer, Integer> pairLIZIZ = C0MF9.LIZIZ(this.I);
        for (int iIntValue = pairLIZIZ.first.intValue(); iIntValue <= pairLIZIZ.second.intValue(); iIntValue++) {
            if (iIntValue >= 0 && iIntValue < this.mItems.size()) {
                T t2 = this.mItems.get(iIntValue);
                if (t2.getFeedType() == 65280 && (aweme2 = t2.getAweme()) != null && aweme2.getAid() != null && !aweme2.getAid().equals(aweme.getAid()) && (objFindViewHolderForAdapterPosition = this.I.findViewHolderForAdapterPosition(iIntValue)) != null) {
                    if (objFindViewHolderForAdapterPosition instanceof C868340XvB) {
                        C868340XvB c868340XvB = (C868340XvB) objFindViewHolderForAdapterPosition;
                        if (c868340XvB.g2 && !FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
                            c868340XvB.pauseVideo();
                        }
                    }
                    if (objFindViewHolderForAdapterPosition instanceof C0Y8W) {
                        ((C0Y8W) objFindViewHolderForAdapterPosition).LJLJJI();
                    }
                    if (objFindViewHolderForAdapterPosition instanceof C872840Y5v) {
                        AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r = (AbstractViewOnAttachStateChangeListenerC872800Y5r) objFindViewHolderForAdapterPosition;
                        if (abstractViewOnAttachStateChangeListenerC872800Y5r.K && !FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
                            ((C872870Y5y) abstractViewOnAttachStateChangeListenerC872800Y5r.S).LJIJI();
                        }
                    }
                }
            }
        }
    }

    public final void LLLZLL(Comment comment, String str) {
        int iLLLZI = LLLZI(str);
        if (iLLLZI >= 0) {
            k.LIZ(LLLZIL(iLLLZI), comment);
            Object objFindViewHolderForAdapterPosition = this.I.findViewHolderForAdapterPosition(iLLLZI);
            if (objFindViewHolderForAdapterPosition != null && (objFindViewHolderForAdapterPosition instanceof InterfaceC887930Ylg)) {
                InterfaceC887930Ylg interfaceC887930Ylg = (InterfaceC887930Ylg) objFindViewHolderForAdapterPosition;
                interfaceC887930Ylg.N0();
                interfaceC887930Ylg.T1();
            }
        }
    }

    public final void LLLZLZ(long j, String str) {
        Aweme aweme;
        int iLLLZI = LLLZI(str);
        if (iLLLZI >= 0) {
            BaseFlowFeed baseFlowFeedLLLZIL = LLLZIL(iLLLZI);
            if (baseFlowFeedLLLZIL != null && (aweme = baseFlowFeedLLLZIL.getAweme()) != null) {
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    if (j < 0) {
                        j = statistics.getCommentCount() + 1;
                    }
                    statistics.setCommentCount(j);
                } else {
                    statistics = new AwemeStatistics();
                    if (j < 0) {
                        j = 1;
                    }
                    statistics.setCommentCount(j);
                }
                aweme.setStatistics(statistics);
            }
            Object objFindViewHolderForAdapterPosition = this.I.findViewHolderForAdapterPosition(iLLLZI);
            if (objFindViewHolderForAdapterPosition != null && (objFindViewHolderForAdapterPosition instanceof InterfaceC887930Ylg)) {
                ((InterfaceC887930Ylg) objFindViewHolderForAdapterPosition).N0();
            }
        }
    }

    public final void LLZIL(List<T> list, boolean z) {
        if (FlowFeedPlayOptPreloadExperiment.LIZ() && list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (list.get(i2).getAweme() != null) {
                    List<T> list2 = this.mItems;
                    if (list2 != null && i2 < list2.size()) {
                        i++;
                    }
                    Aweme aweme = list.get(i2).getAweme();
                    if (aweme.getAwemeType() == 13) {
                        aweme = aweme.getForwardItem();
                    }
                    arrayList.add(aweme);
                }
            }
            if (arrayList.size() > i) {
                boolean z2 = !z;
                C13S7.LIZ(this.V, this.K, arrayList.subList(i, arrayList.size()), z2, z2);
            } else if (PlayerSettingCenter.getAddPreloadMediaForDefault()) {
                C13S7.LIZ(this.V, this.K, arrayList, true, true);
            }
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        if (i != 25) {
            switch (i) {
                case 16:
                    break;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    final FollowFeedLayout followFeedLayout = (FollowFeedLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1178, viewGroup, false);
                    final InterfaceC872300Y3t interfaceC872300Y3t = this.H;
                    final a0 a0Var = this.B;
                    final InterfaceC872790Y5q interfaceC872790Y5q = this.F;
                    final boolean z = this.f2603O;
                    return new C868390XvG(followFeedLayout, interfaceC872300Y3t, a0Var, interfaceC872790Y5q, z) { // from class: X.0Xvx
                        public final boolean p4;

                        @Override // X.ViewOnAttachStateChangeListenerC868360XvD
                        public final void A2() {
                            this.Q.setVisibility(8);
                        }

                        @Override // X.ViewOnAttachStateChangeListenerC868360XvD
                        public final String W2() {
                            if (this.p4) {
                                return "personal_homepage";
                            }
                            return "others_homepage";
                        }

                        {
                            this.p4 = z;
                        }
                    };
                case 18:
                    final FollowFeedLayout followFeedLayout2 = (FollowFeedLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1178, viewGroup, false);
                    final InterfaceC872300Y3t interfaceC872300Y3t2 = this.H;
                    final a0 a0Var2 = this.B;
                    final InterfaceC868510XvS interfaceC868510XvS = this.E;
                    final InterfaceC872790Y5q interfaceC872790Y5q2 = this.F;
                    final boolean z2 = this.f2603O;
                    return new C872830Y5u(followFeedLayout2, interfaceC872300Y3t2, a0Var2, interfaceC868510XvS, interfaceC872790Y5q2, z2) { // from class: X.0Y62
                        public final boolean g2;

                        @Override // X.C872840Y5v
                        public final String L2() {
                            return "from_user_state_tab";
                        }

                        @Override // X.C872840Y5v
                        public final int M2() {
                            return 1;
                        }

                        @Override // X.C872840Y5v
                        public final String N2() {
                            String secAuthorUid = this.G.getSecAuthorUid();
                            Intrinsics.checkNotNullExpressionValue(secAuthorUid, "getSecAuthorUid(...)");
                            return secAuthorUid;
                        }

                        @Override // X.C872840Y5v
                        public final String O2() {
                            String authorUid = this.G.getAuthorUid();
                            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
                            return authorUid;
                        }

                        @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
                        public final void l2() {
                            ImageView imageView = this.z;
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                        }

                        @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
                        public final String u2() {
                            if (this.g2) {
                                return "personal_homepage";
                            }
                            return "others_homepage";
                        }

                        {
                            Intrinsics.checkNotNullParameter(interfaceC868510XvS, "itemViewInteractListener");
                            this.g2 = z2;
                        }
                    };
                case 19:
                    final FollowFeedLayout followFeedLayout3 = (FollowFeedLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1178, viewGroup, false);
                    final InterfaceC872300Y3t interfaceC872300Y3t3 = this.H;
                    final a0 a0Var3 = this.B;
                    final InterfaceC868510XvS interfaceC868510XvS2 = this.E;
                    final InterfaceC872790Y5q interfaceC872790Y5q3 = this.F;
                    final boolean z3 = this.f2603O;
                    return new C872820Y5t(followFeedLayout3, interfaceC872300Y3t3, a0Var3, interfaceC868510XvS2, interfaceC872790Y5q3, z3) { // from class: X.0Y67
                        public final boolean V0;

                        @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
                        public final void l2() {
                            ImageView imageView = this.z;
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                        }

                        @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
                        public final String u2() {
                            if (this.V0) {
                                return "personal_homepage";
                            }
                            return "others_homepage";
                        }

                        {
                            Intrinsics.checkNotNullParameter(interfaceC868510XvS2, "itemViewInteractListener");
                            this.V0 = z3;
                        }
                    };
                case 20:
                    final FollowFeedLayout followFeedLayout4 = (FollowFeedLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1178, viewGroup, false);
                    final InterfaceC872300Y3t interfaceC872300Y3t4 = this.H;
                    final a0 a0Var4 = this.B;
                    final InterfaceC868510XvS interfaceC868510XvS3 = this.E;
                    final InterfaceC872790Y5q interfaceC872790Y5q4 = this.F;
                    return new C872860Y5x(followFeedLayout4, interfaceC872300Y3t4, a0Var4, interfaceC868510XvS3, interfaceC872790Y5q4) { // from class: X.0Y5s
                        @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
                        public final void o2() {
                        }

                        @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
                        public final void G2() {
                            this.w.setVisibility(8);
                        }

                        @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
                        public final void s2() {
                            r2();
                            k2();
                        }

                        @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
                        public final List<String> v2() {
                            ArrayList arrayList = new ArrayList();
                            if (!C21629519e6.LJJJJLL(this.G) && C10W6.LJIIL(this.G)) {
                                arrayList.add(this.B.getString(R.string.__res_0x7f11b5cf));
                            }
                            return arrayList;
                        }

                        @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
                        public final void r2() {
                            if (this.s != null) {
                                if (C877450YNo.LJI(this.G)) {
                                    this.s.setImageResource(R.drawable.__res_0x7f081f74);
                                } else {
                                    this.s.setImageResource(R.drawable.__res_0x7f081f78);
                                }
                            }
                            TextView textView = this.f2504t;
                            if (textView != null) {
                                textView.setVisibility(0);
                                this.f2504t.setTextSize(1, 13.0f);
                                if (C877450YNo.LJI(this.G)) {
                                    this.f2504t.setText(R.string.__res_0x7f115e39);
                                } else {
                                    this.f2504t.setText(R.string.__res_0x7f11b76a);
                                }
                            }
                        }

                        @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
                        public final void x2(View view) {
                            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_k_res_0x7f0aa506);
                            viewStub.setLayoutResource(R.layout.__res_0x7f0d118e);
                            h2(4.0f, 0.0f, viewStub.inflate());
                            ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_5_res_0x7f0aa4f3);
                            viewStub2.setLayoutResource(R.layout.__res_0x7f0d118b);
                            h2(6.0f, 0.0f, viewStub2.inflate());
                            ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_e_res_0x7f0aa500);
                            viewStub3.setLayoutResource(R.layout.__res_0x7f0d2b50);
                            h2(10.0f, 0.0f, viewStub3.inflate());
                            ViewStub viewStub4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_d_res_0x7f0aa4ff);
                            viewStub4.setLayoutResource(R.layout.__res_0x7f0d2b47);
                            h2(16.0f, 0.0f, viewStub4.inflate());
                            ViewStub viewStub5 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_z_res_0x7f0aa4ec);
                            viewStub5.setLayoutResource(R.layout.__res_0x7f0d1180);
                            h2(16.0f, 20.0f, viewStub5.inflate());
                        }

                        {
                            this.u.setDisplayType(true);
                        }
                    };
                default:
                    final View view = new View(viewGroup.getContext());
                    return new RecyclerView.ViewHolder(view) { // from class: X.0YVR
                    };
            }
        }
        final FollowFeedLayout followFeedLayout5 = (FollowFeedLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1178, viewGroup, false);
        final InterfaceC872300Y3t interfaceC872300Y3t5 = this.H;
        final a0 a0Var5 = this.B;
        final InterfaceC872790Y5q interfaceC872790Y5q5 = this.F;
        final boolean z4 = this.f2603O;
        return new C868380XvF(followFeedLayout5, interfaceC872300Y3t5, a0Var5, interfaceC872790Y5q5, z4) { // from class: X.0Xvw
            public final boolean o5;

            @Override // X.C868340XvB
            public final String n4() {
                return "from_user_state_tab";
            }

            @Override // X.C868340XvB
            public final int p4() {
                return 1;
            }

            @Override // X.ViewOnAttachStateChangeListenerC868360XvD
            public final void A2() {
                this.Q.setVisibility(8);
            }

            @Override // X.ViewOnAttachStateChangeListenerC868360XvD
            public final String W2() {
                if (this.o5) {
                    return "trends";
                }
                return "others_homepage";
            }

            @Override // X.ViewOnAttachStateChangeListenerC868360XvD
            public final String a3() {
                String desc;
                Aweme aweme = this.b;
                if (aweme == null || (desc = aweme.getDesc()) == null) {
                    return "";
                }
                return desc;
            }

            @Override // X.C868340XvB
            public final String r4() {
                String secAuthorUid;
                Aweme aweme = this.b;
                if (aweme == null || (secAuthorUid = aweme.getSecAuthorUid()) == null) {
                    return "";
                }
                return secAuthorUid;
            }

            @Override // X.C868340XvB
            public final String s4() {
                String authorUid;
                Aweme aweme = this.b;
                if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                    return "";
                }
                return authorUid;
            }

            {
                this.o5 = z4;
            }
        };
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<Comment> arrayList;
        if (viewHolder instanceof C1334180kiL) {
            ((C1334180kiL) viewHolder).bind();
            return;
        }
        this.mItems.get(i);
        int i2 = i + 1;
        if (i2 < this.mItems.size()) {
            this.mItems.get(i2);
        }
        int basicItemViewType = getBasicItemViewType(i);
        List<User> likeList = null;
        if (basicItemViewType != 24 && basicItemViewType != 25) {
            if (basicItemViewType != 55) {
                switch (basicItemViewType) {
                    case 18:
                    case 19:
                    case 20:
                        if (this.mItems.get(i).getAweme() != null) {
                            AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r = (AbstractViewOnAttachStateChangeListenerC872800Y5r) viewHolder;
                            this.mItems.get(i);
                            abstractViewOnAttachStateChangeListenerC872800Y5r.getClass();
                            Aweme aweme = this.mItems.get(i).getAweme();
                            if (this.mItems.get(i) != null) {
                                arrayList = this.mItems.get(i).getCommentList();
                            } else {
                                arrayList = new ArrayList<>();
                            }
                            if (this.mItems.get(i) != null) {
                                likeList = this.mItems.get(i).getLikeList();
                            }
                            abstractViewOnAttachStateChangeListenerC872800Y5r.j2(aweme, arrayList, likeList, this.K, this.L);
                            break;
                        }
                        break;
                }
                return;
            }
            if (!(viewHolder instanceof ViewOnAttachStateChangeListenerC868360XvD)) {
                return;
            }
            ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) viewHolder;
            Aweme aweme2 = this.mItems.get(i).getAweme();
            viewOnAttachStateChangeListenerC868360XvD.y1 = null;
            viewOnAttachStateChangeListenerC868360XvD.x1 = this.f2602J;
            viewOnAttachStateChangeListenerC868360XvD.u1 = this.N;
            viewOnAttachStateChangeListenerC868360XvD.v1 = "list";
            viewOnAttachStateChangeListenerC868360XvD.p1 = this.K;
            viewOnAttachStateChangeListenerC868360XvD.v2 = this.L;
            viewOnAttachStateChangeListenerC868360XvD.P2 = null;
            viewOnAttachStateChangeListenerC868360XvD.a = this.mItems.get(i);
            viewOnAttachStateChangeListenerC868360XvD.t2(aweme2, this.mItems.get(i).getCommentList(), this.mItems.get(i).getLikeList(), this.E);
            if (TextUtils.isEmpty(this.M)) {
                return;
            }
            viewOnAttachStateChangeListenerC868360XvD.C2 = this.M;
            return;
        }
        if (!(viewHolder instanceof ViewOnAttachStateChangeListenerC868360XvD)) {
            return;
        }
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD2 = (ViewOnAttachStateChangeListenerC868360XvD) viewHolder;
        Aweme aweme3 = this.mItems.get(i).getAweme();
        viewOnAttachStateChangeListenerC868360XvD2.y1 = null;
        viewOnAttachStateChangeListenerC868360XvD2.x1 = this.f2602J;
        viewOnAttachStateChangeListenerC868360XvD2.u1 = this.N;
        viewOnAttachStateChangeListenerC868360XvD2.v1 = "list";
        viewOnAttachStateChangeListenerC868360XvD2.p1 = this.K;
        viewOnAttachStateChangeListenerC868360XvD2.v2 = this.L;
        viewOnAttachStateChangeListenerC868360XvD2.P2 = null;
        viewOnAttachStateChangeListenerC868360XvD2.a = this.mItems.get(i);
        viewOnAttachStateChangeListenerC868360XvD2.t2(aweme3, this.mItems.get(i).getCommentList(), this.mItems.get(i).getLikeList(), this.E);
        if (TextUtils.isEmpty(this.M)) {
            return;
        }
        viewOnAttachStateChangeListenerC868360XvD2.C2 = this.M;
    }
}
