package X;

import Y.AObserverS385S0200000_13;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.DetailSearchBarAndBoxFixExp;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarViewVisModel;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1221160hm3 extends QPresenter implements QIMust {
    public final List<QUIModule> a;
    public VideoItemParams b;
    public boolean c;
    public FeedSearchBarViewVisModel d;
    public C1221170hm4 e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        super.onUnBind();
        List<QUIModule> list = this.a;
        if (list != null) {
            for (QUIModule qUIModule : list) {
                if (TextUtils.equals(qUIModule.groupId(), "ENTRY_BOTTOM_BAR") || TextUtils.equals(qUIModule.groupId(), "COMBINE_BOTTOM_BAR_AND_ACTION_BUTTON")) {
                    getQContext().getUiManager().setVisibility(qUIModule.getClass(), 8);
                }
            }
        }
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams != null) {
            videoItemParams.LJLLLLLL(null);
        }
        VideoItemParams videoItemParams2 = this.b;
        if (videoItemParams2 != null && (concurrentHashMap = videoItemParams2.bottomBarVisibility) != null) {
            C816800VuF.LIZ("bar", concurrentHashMap);
            concurrentHashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1221160hm3(List<? extends QUIModule> list) {
        this.a = list;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1025120cfr c1025120cfr;
        Object parent = getView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setVisibility(0);
        if (qModel != null && (qModel instanceof VideoItemParams)) {
            this.b = (VideoItemParams) qModel;
        }
        if (!this.c) {
            this.c = true;
            if ((qModel instanceof VideoItemParams) && qModel != null && (c1025120cfr = ((VideoItemParams) qModel).feedItemFragment) != null && c1025120cfr.getActivity() != null) {
                try {
                    QContext qContext = getQContext();
                    C1025120cfr feedItemFragment = ((VideoItemParams) qModel).feedItemFragment;
                    Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                    QLiveData<Integer> qLiveData = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).P4;
                    C1025120cfr feedItemFragment2 = ((VideoItemParams) qModel).feedItemFragment;
                    Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
                    qLiveData.observe(feedItemFragment2, new AObserverS385S0200000_13(this, qModel, 0));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee335", "obsbotbarref", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hm4, com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, final QUIManager qUIManager) {
        C1217780hgb c1217780hgb = DetailSearchBarAndBoxFixExp.LIZ;
        final RunnableC1221180hm5 runnableC1221180hm5 = new RunnableC1221180hm5(this, qUIManager, qModel);
        C1221170hm4 c1221170hm4 = this.e;
        if (c1221170hm4 != null && qUIManager != 0) {
            qUIManager.removeBindFinishListener(c1221170hm4);
        }
        ?? r0 = new QIManagerBindListener() { // from class: X.0hm4
            @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
            public final void onBindInnerFinish() {
                QUIManager qUIManager2 = qUIManager;
                if (qUIManager2 != null) {
                    qUIManager2.removeBindFinishListener(this);
                }
                runnableC1221180hm5.run();
            }
        };
        this.e = r0;
        if (qUIManager != 0) {
            qUIManager.addBindFinishListener(r0);
        }
    }
}
