package Y;

import X.AbstractC21647719h2;
import X.C03WI;
import X.C1025120cfr;
import X.C1140360ffj;
import X.C1141390fhO;
import X.C816720Vu7;
import X.C931303dk;
import X.C992003nX;
import X.C992903ng;
import X.C993203nj;
import X.InterfaceC5649022a;
import android.app.Activity;
import android.view.View;
import androidx.lifecycle.Observer;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.presenter.DirectPlayCGCardPresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.basic.component.mainfragment.MFNearbyCommonLifecycleObserver;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider;
import com.ss.android.ugc.aweme.feed.chapter.FeedChapterDetailPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedFrameLabelReportPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.IMGreetCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.SocialBigCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.memories.player.PlayerExtKt;
import com.ss.android.ugc.aweme.memories.player.widgets.MemoriesTopUIPresenter;
import com.ss.android.ugc.aweme.share_fission.feed.feed_component.ShareFissionFeedComponent;
import com.ss.android.ugc.aweme.share_fission.feed.quick.root.top_guide.back.BackPresenter;
import com.ss.android.ugc.aweme.share_fission.model.PendantAwardData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FrameLabelBuildHelper;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;

/* loaded from: classes12.dex */
public class AObserverS382S0200000_1 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t2) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, t2);
                break;
            case 1:
                onChanged$1(this, t2);
                break;
            case 2:
                onChanged$2(this, t2);
                break;
            case 3:
                onChanged$3(this, t2);
                break;
            case 4:
                onChanged$4(this, t2);
                break;
            case 5:
                onChanged$5(this, t2);
                break;
            case 6:
                onChanged$6(this, t2);
                break;
            case 7:
                onChanged$7(this, t2);
                break;
            case 8:
                onChanged$8(this, t2);
                break;
            case 9:
                onChanged$9(this, t2);
                break;
            case 10:
                onChanged$10(this, t2);
                break;
            case 11:
                onChanged$11(this, t2);
                break;
            case 12:
                onChanged$12(this, t2);
                break;
        }
    }

    public static final void onChanged$0(AObserverS382S0200000_1 aObserverS382S0200000_1, Object obj) {
        if (((DirectPlayCGCardPresenter) aObserverS382S0200000_1.l0).getQuery().isVisible()) {
            ((com.ss.android.ugc.aweme.compat.nullable.Observer) aObserverS382S0200000_1.l1).onChanged(obj);
        }
    }

    public static final void onChanged$11(AObserverS382S0200000_1 aObserverS382S0200000_1, Object obj) {
        if (((Number) obj).intValue() == 0 && ((AbstractC21647719h2) aObserverS382S0200000_1.l0).isCurrentPager("page_feed")) {
            ((MFNearbyCommonLifecycleObserver) aObserverS382S0200000_1.l1).getClass();
            MFNearbyCommonLifecycleObserver.LLFZ();
        }
    }

    public static final void onChanged$5(AObserverS382S0200000_1 aObserverS382S0200000_1, Object obj) {
        if (((IMGreetCardPresenter) aObserverS382S0200000_1.l0).getQuery().isVisible()) {
            ((com.ss.android.ugc.aweme.compat.nullable.Observer) aObserverS382S0200000_1.l1).onChanged(obj);
        }
    }

    public static final void onChanged$6(AObserverS382S0200000_1 aObserverS382S0200000_1, Object obj) {
        if (((SocialBigCardPresenter) aObserverS382S0200000_1.l0).getQuery().isVisible()) {
            ((com.ss.android.ugc.aweme.compat.nullable.Observer) aObserverS382S0200000_1.l1).onChanged(obj);
        }
    }

    public static final void onChanged$1(AObserverS382S0200000_1 aObserverS382S0200000_1, Object obj) {
        try {
            if (((Boolean) obj).booleanValue()) {
                ((C1025120cfr) aObserverS382S0200000_1.l0).getLifecycle().addObserver((FeedBottomXiGuaRelativeBarProvider) aObserverS382S0200000_1.l1);
                ((FeedBottomXiGuaRelativeBarProvider) aObserverS382S0200000_1.l1).a = false;
            } else {
                ((C1025120cfr) aObserverS382S0200000_1.l0).getLifecycle().removeObserver((FeedBottomXiGuaRelativeBarProvider) aObserverS382S0200000_1.l1);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.pro4.FeedBottomXiGuaRelativeBarProvider$observeVM$2", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onChanged$3(AObserverS382S0200000_1 aObserverS382S0200000_1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedFrameLabelReportPresenter feedFrameLabelReportPresenter = (FeedFrameLabelReportPresenter) aObserverS382S0200000_1.l0;
        feedFrameLabelReportPresenter.a = false;
        if (feedFrameLabelReportPresenter.b) {
            boolean z = FrameLabelBuildHelper.LIZ;
            String aid = ((VideoItemParams) aObserverS382S0200000_1.l1).getAweme().getAid();
            if (FrameLabelBuildHelper.LIZ && !FrameLabelBuildHelper.LJ && Intrinsics.areEqual(aid, FrameLabelBuildHelper.LIZJ)) {
                FrameLabelBuildHelper.LJ = true;
                FrameLabelBuildHelper.LIZ();
            }
        }
    }

    public static final void onChanged$7(AObserverS382S0200000_1 aObserverS382S0200000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getFirst(), ((Aweme) aObserverS382S0200000_1.l0).getAid())) {
            ((C816720Vu7) aObserverS382S0200000_1.l1).T(((Boolean) it.getSecond()).booleanValue());
        }
    }

    public static final void onChanged$2(AObserverS382S0200000_1 aObserverS382S0200000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        List<ChapterInfo> moreChapterList = ((FeedChapterDetailPresenter) aObserverS382S0200000_1.l0).videoItemParams.getAweme().getMoreChapterList();
        if (moreChapterList != null && !moreChapterList.isEmpty()) {
            ((FeedChapterDetailPresenter) aObserverS382S0200000_1.l0).getQuery().visible();
            if (Intrinsics.areEqual(((FeedItemFragmentVM) aObserverS382S0200000_1.l1).b.getValue(), Boolean.TRUE)) {
                ((FeedChapterDetailPresenter) aObserverS382S0200000_1.l0).T();
                return;
            }
            return;
        }
        ((FeedChapterDetailPresenter) aObserverS382S0200000_1.l0).getQuery().gone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$8(AObserverS382S0200000_1 aObserverS382S0200000_1, Object obj) {
        View view;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).intValue() == 1) {
            view = ((MemoriesTopUIPresenter) aObserverS382S0200000_1.l0).getView();
        } else {
            view = (View) ((Ref.ObjectRef) aObserverS382S0200000_1.l1).element;
        }
        PlayerExtKt.LIZ(view, ((Boolean) it.getSecond()).booleanValue());
        ((MemoriesTopUIPresenter) aObserverS382S0200000_1.l0).T(!((Boolean) it.getSecond()).booleanValue());
    }

    public static final void onChanged$9(AObserverS382S0200000_1 aObserverS382S0200000_1, Object obj) {
        Aweme aweme;
        String enterFrom = (String) obj;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IFeedViewHolder currentViewHolderP = ((ShareFissionFeedComponent) aObserverS382S0200000_1.l0).a.getCurrentViewHolderP();
        String aid = null;
        if (currentViewHolderP != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share, aid=");
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append(", enterFrom=");
        sb.append(enterFrom);
        ALog.i("ShareFissionFeedComponent", StringBuilderCache.release(sb));
        ShareFissionFeedComponent shareFissionFeedComponent = (ShareFissionFeedComponent) aObserverS382S0200000_1.l0;
        ShareFissionFeedVM shareFissionFeedVM = (ShareFissionFeedVM) aObserverS382S0200000_1.l1;
        if (shareFissionFeedVM != null) {
            shareFissionFeedVM.bl1(shareFissionFeedComponent.a.getActivityP(), aweme, enterFrom);
        } else {
            shareFissionFeedComponent.getClass();
        }
    }

    public static final void onChanged$10(AObserverS382S0200000_1 aObserverS382S0200000_1, Object obj) {
        Long lValueOf;
        C1141390fhO value;
        C992903ng c992903ngLJFF;
        String enterFrom = (String) obj;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try close inner feed, enterFrom=");
        sb.append(enterFrom);
        ALog.i("BackPresenter", StringBuilderCache.release(sb));
        ALambdaS178S1100000_1 aLambdaS178S1100000_1 = new ALambdaS178S1100000_1((C992003nX) aObserverS382S0200000_1.l0, enterFrom, 38);
        ShareFissionFeedVM shareFissionFeedVMLIZ = ((C992003nX) aObserverS382S0200000_1.l0).LIZ();
        C992903ng c992903ngLJFF2 = null;
        if (shareFissionFeedVMLIZ != null) {
            lValueOf = Long.valueOf(shareFissionFeedVMLIZ.h);
        } else {
            lValueOf = null;
        }
        if (((BackPresenter) aObserverS382S0200000_1.l1).a) {
            aLambdaS178S1100000_1.invoke();
            return;
        }
        if (lValueOf != null && lValueOf.longValue() > 0) {
            BackPresenter backPresenter = (BackPresenter) aObserverS382S0200000_1.l1;
            if (true != backPresenter.a) {
                backPresenter.a = true;
                ShareFissionFeedVM.s.LIZ.storeBoolean("share_fission_feed_retain_pop_up", true);
            }
            aLambdaS178S1100000_1.invoke();
            return;
        }
        ShareFissionFeedVM shareFissionFeedVMLIZ2 = ((C992003nX) aObserverS382S0200000_1.l0).LIZ();
        if (shareFissionFeedVMLIZ2 != null && (value = shareFissionFeedVMLIZ2.f.getValue()) != null && (c992903ngLJFF = value.LJFF()) != null && c992903ngLJFF.LIZJ()) {
            BackPresenter backPresenter2 = (BackPresenter) aObserverS382S0200000_1.l1;
            if (true != backPresenter2.a) {
                backPresenter2.a = true;
                ShareFissionFeedVM.s.LIZ.storeBoolean("share_fission_feed_retain_pop_up", true);
            }
        }
        ShareFissionFeedVM shareFissionFeedVMLIZ3 = ((C992003nX) aObserverS382S0200000_1.l0).LIZ();
        if (shareFissionFeedVMLIZ3 == null) {
            return;
        }
        ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(aLambdaS178S1100000_1, (Function0<Unit>) 273);
        C1141390fhO value2 = shareFissionFeedVMLIZ3.f.getValue();
        if (value2 != null) {
            c992903ngLJFF2 = value2.LJFF();
        }
        InterfaceC5649022a.LIZ.getClass();
        InterfaceC5649022a interfaceC5649022aLIZ = C1140360ffj.LIZ();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (interfaceC5649022aLIZ != null && c992903ngLJFF2 != null && c992903ngLJFF2.LIZJ()) {
            interfaceC5649022aLIZ.LIZ("share_fission_retain_popup", currentActivity, c992903ngLJFF2.LIZIZ(), c992903ngLJFF2.LIZ(), null, null, null, aLambdaS885S0100000_1);
        } else {
            aLambdaS885S0100000_1.invoke(Boolean.FALSE);
        }
    }

    public static final void onChanged$12(AObserverS382S0200000_1 aObserverS382S0200000_1, Object obj) {
        ShareFissionFeedVM shareFissionFeedVMLIZ;
        ShareFissionFeedVM shareFissionFeedVMLIZ2;
        PendantAwardData.TaskStatus taskStatus;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        QLiveData<PendantAwardData> qLiveData;
        Integer numLIZ;
        C1141390fhO it = (C1141390fhO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zBooleanValue = false;
        if (it.LJIIL()) {
            View view = ((C931303dk) aObserverS382S0200000_1.l0).a;
            if (view != null) {
                view.setVisibility(0);
            }
            if (it.LJIIJJI()) {
                taskStatus = PendantAwardData.TaskStatus.DONE;
            } else {
                taskStatus = PendantAwardData.TaskStatus.DOING;
            }
            C993203nj c993203njLIZJ = it.LIZJ();
            if (c993203njLIZJ != null && (numLIZ = c993203njLIZJ.LIZ()) != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = 0;
            }
            Integer numLIZLLL = it.LIZLLL();
            if (numLIZLLL != null) {
                iIntValue2 = numLIZLLL.intValue();
            } else {
                iIntValue2 = 0;
            }
            Integer numLJIIIZ = it.LJIIIZ();
            if (numLJIIIZ != null) {
                iIntValue3 = numLJIIIZ.intValue();
            } else {
                iIntValue3 = 0;
            }
            Boolean boolLJIIJ = it.LJIIJ();
            if (boolLJIIJ != null) {
                zBooleanValue = boolLJIIJ.booleanValue();
            }
            PendantAwardData pendantAwardData = new PendantAwardData(taskStatus, iIntValue, iIntValue2, iIntValue3, zBooleanValue);
            ShareFissionFeedVM shareFissionFeedVMLIZ3 = ((C992003nX) aObserverS382S0200000_1.l1).LIZ();
            if (shareFissionFeedVMLIZ3 != null && (qLiveData = shareFissionFeedVMLIZ3.e) != null) {
                qLiveData.setValue(pendantAwardData);
                return;
            }
            return;
        }
        View view2 = ((C931303dk) aObserverS382S0200000_1.l0).a;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        if (!it.LJIILJJIL() || (shareFissionFeedVMLIZ = ((C992003nX) aObserverS382S0200000_1.l1).LIZ()) == null || shareFissionFeedVMLIZ.p != 1 || (shareFissionFeedVMLIZ2 = ((C992003nX) aObserverS382S0200000_1.l1).LIZ()) == null) {
            return;
        }
        shareFissionFeedVMLIZ2.Yk1();
    }

    public static final void onChanged$4(AObserverS382S0200000_1 aObserverS382S0200000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (FrameLabelBuildHelper.LIZIZ) {
            if (FrameLabelBuildHelper.LJIIIZ <= C03WI.LIZ().getColdSkipN()) {
                FrameLabelBuildHelper.LJIIIZ++;
            } else {
                FrameLabelBuildHelper.LIZIZ = false;
            }
        }
        if (!FrameLabelBuildHelper.LIZIZ) {
            FeedFrameLabelReportPresenter feedFrameLabelReportPresenter = (FeedFrameLabelReportPresenter) aObserverS382S0200000_1.l0;
            feedFrameLabelReportPresenter.b = zBooleanValue;
            if (!feedFrameLabelReportPresenter.a && zBooleanValue) {
                if (FrameLabelBuildHelper.LIZ) {
                    FrameLabelBuildHelper.LIZIZ();
                }
                List<String> triggerList = C03WI.LIZ().getTriggerList();
                if (triggerList == null) {
                    triggerList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (triggerList.contains(((VideoItemParams) aObserverS382S0200000_1.l1).getEventType())) {
                    String aid = ((VideoItemParams) aObserverS382S0200000_1.l1).getAweme().getAid();
                    String eventType = ((VideoItemParams) aObserverS382S0200000_1.l1).getEventType();
                    if (aid != null && eventType != null) {
                        if (C03WI.LIZ().getEnableVideoSample() && Random.Default.nextInt(0, 100) >= C03WI.LIZ().getTarget()) {
                            return;
                        }
                        FrameLabelBuildHelper.LIZ = true;
                        FrameLabelBuildHelper.LJ = true;
                        FrameLabelBuildHelper.LIZJ = aid;
                        FrameLabelBuildHelper.LIZLLL = eventType;
                        FrameLabelBuildHelper.LIZ();
                    }
                }
            }
        }
    }

    public AObserverS382S0200000_1(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
