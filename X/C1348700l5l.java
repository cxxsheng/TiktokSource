package X;

import Y.ARunnableS161S0200000_28;
import android.app.Activity;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.aweme.fluent.FluentInject;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import org.json.JSONObject;

/* renamed from: X.0l5l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1348700l5l extends QAsyncPresenter implements QIMust, FluentInject {
    public VideoItemParams g;
    public Aweme h;
    public String i;
    public JSONObject j;
    public int k;
    public String l = "click";

    /* renamed from: m, reason: collision with root package name */
    public C1318760kJT f3253m;
    public C1655810t56 n;
    public C1348710l5m o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3254t;

    public boolean LJJIJL() {
        return false;
    }

    public void LJJIJLIJ(Fragment fragment) {
    }

    public void LJJIL(View view, VideoItemParams videoItemParams) {
    }

    public void LJJIZ() {
    }

    public void LJJJ(VideoItemParams videoItemParams) {
    }

    public void LJJJI() {
    }

    @Override // com.bytedance.aweme.fluent.FluentInject
    public final void fluentInject() {
    }

    public void mustUnbind() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIII() {
        if (this.q) {
            LJJIZ();
            this.q = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZI() {
        if (this.r) {
            LJJJI();
            this.r = false;
        }
    }

    public String LJJIJ() {
        return getClass().getSimpleName();
    }

    public final Aweme LJJIJIIJIL() {
        if (this.f != null) {
            boolean z = C1348720l5n.LIZ;
            if (C1348720l5n.LIZ) {
                VideoItemParams videoItemParams = this.g;
                if (videoItemParams != null) {
                    return videoItemParams.getAweme();
                }
                return null;
            }
        }
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        if (qModel == null) {
            return null;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        if (videoItemParams.feedItemFragment.getActivity() == null) {
            return null;
        }
        if (this.f != null) {
            boolean z = C1348720l5n.LIZ;
            if (C1348720l5n.LIZ) {
                return qModel;
            }
        }
        return ((FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, videoItemParams.feedItemFragment)).H0.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0l5m] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        Lifecycle lifecycle;
        if (qModel == null) {
            return;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        this.g = videoItemParams;
        if (videoItemParams.feedItemFragment.getActivity() == null || C979703lY.LIZ(this.g)) {
            return;
        }
        LJJJ(this.g);
        if (!this.s) {
            this.s = true;
            LJJIJLIJ(this.g.feedItemFragment);
            C1025120cfr c1025120cfr = this.g.feedItemFragment;
            if (LJJIJL() && c1025120cfr != null && (lifecycle = c1025120cfr.getLifecycle()) != null) {
                C1348710l5m c1348710l5m = this.o;
                C1348710l5m c1348710l5m2 = c1348710l5m;
                if (c1348710l5m == null) {
                    ?? r0 = new ByteXGenericLifecycleObserver() { // from class: X.0l5m
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public void onDestroy() {
                            String simpleName;
                            if (EventBusWrapper.isRegistered(this.a)) {
                                EventBusWrapper.unregister(this.a);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("auto unregister EventBus for ");
                                sb.append(this.a.LJJIJ());
                                sb.append(" at ");
                                QContext qContext = this.a.a;
                                if (qContext == null) {
                                    simpleName = "unknown (QContext isNull)";
                                } else {
                                    Activity activityActivityNullable = qContext.activityNullable();
                                    if (activityActivityNullable == null) {
                                        simpleName = "unknown (Activity isNull)";
                                    } else {
                                        simpleName = activityActivityNullable.getClass().getSimpleName();
                                    }
                                }
                                sb.append(simpleName);
                                String strRelease = StringBuilderCache.release(sb);
                                ALog.i("FeedAsyncPresenter", strRelease);
                                EnsureManager.ensureNotReachHere(new IllegalStateException(strRelease));
                            }
                        }
                    };
                    this.o = r0;
                    c1348710l5m2 = r0;
                }
                lifecycle.addObserver(c1348710l5m2);
            }
        }
        this.r = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJJIJIL(VideoItemParams videoItemParams) {
        this.g = videoItemParams;
        this.h = videoItemParams.getAweme();
        VideoItemParams videoItemParams2 = this.g;
        this.f3253m = videoItemParams2.mDataCenter;
        this.k = videoItemParams2.getPageType();
        this.i = this.g.getEventType();
        this.j = this.g.LJJIJIIJIL();
        this.l = this.g.LJIJI();
        this.p = this.g.LJI();
        Fragment fragment = this.g.fragment;
        if (fragment != null && fragment.getActivity() != null) {
            ActivityResultCaller activityResultCaller = this.g.fragment;
            if ((activityResultCaller instanceof QViewModelOwner) && (((QViewModelOwner) activityResultCaller).getFactory() instanceof C1025410cgK)) {
                try {
                    Fragment fragment2 = this.g.fragment;
                    this.n = (C1655810t56) ViewModelProviders.of(fragment2, ((QViewModelOwner) fragment2).getFactory()).get(C1655810t56.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee251", "inp", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJII(View view, QModel qModel) {
        if (qModel == null) {
            return;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        this.q = true;
        LJJIJIL(videoItemParams);
        LJJIL(view, videoItemParams);
        if (!this.f3254t) {
            this.f3254t = true;
        }
    }

    public void mustBind(QModel qModel, QUIManager qUIManager) {
        if (this.f != null) {
            if (qModel != null) {
                LJJIJIL((VideoItemParams) qModel);
                return;
            }
            return;
        }
        QExecutor.INSTANCE.LIZIZ().post(new ARunnableS161S0200000_28(qModel, this, 0));
    }
}
