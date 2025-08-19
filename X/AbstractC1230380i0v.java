package X;

import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1230380i0v extends QAsyncPresenter {
    public final Fragment g;
    public Aweme h;
    public String i;
    public DetailPagePanelFlow j;
    public VideoItemParams k;
    public C1229530hzY l;

    /* renamed from: m, reason: collision with root package name */
    public C1230400i0x f3093m;
    public boolean n;
    public boolean o;
    public boolean p;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    public void LJJIJIL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public void LJJIJL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void LJJIJLIJ() {
    }

    public void LJJIL(QModel qModel) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIII() {
        if (this.o) {
            LJJIJLIJ();
            this.o = false;
        }
    }

    public final VideoItemParams LJJIJIIJIL() {
        VideoItemParams videoItemParams = this.k;
        if (videoItemParams != null) {
            return videoItemParams;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoItemParams");
        return null;
    }

    public AbstractC1230380i0v(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.g = fragment;
        this.i = "";
    }

    public final void LJJIJ(String closeMethod) {
        C1229530hzY c1229530hzY;
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(closeMethod, "closeMethod");
        if (this.o && (c1229530hzY = this.l) != null && (qLiveData = c1229530hzY.b) != null) {
            qLiveData.postValue(closeMethod);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        C1230400i0x c1230400i0x;
        QLiveData<DetailPagePanelFlow> qLiveData;
        getQContext().setFragment(this.g);
        if (qModel != null && this.g.getActivity() != null) {
            C857520Xdj c857520Xdj = C857520Xdj.LIZ;
            Fragment fragment = this.g;
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
            ViewModelProvider.Factory factory = ((QViewModelOwner) fragment).getFactory();
            c857520Xdj.getClass();
            this.l = (C1229530hzY) C857520Xdj.LIZLLL(fragment, factory, true).get(C1229530hzY.class);
            FragmentActivity activity = this.g.getActivity();
            DetailPagePanelFlow value = null;
            if (activity != null) {
                ActivityResultCaller activityResultCaller = this.g;
                Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
                c1230400i0x = (C1230400i0x) ViewModelProviders.of(activity, ((QViewModelOwner) activityResultCaller).getFactory()).get(C1230400i0x.class);
            } else {
                c1230400i0x = null;
            }
            this.f3093m = c1230400i0x;
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            Intrinsics.checkNotNullParameter(videoItemParams, "<set-?>");
            this.k = videoItemParams;
            this.h = LJJIJIIJIL().getAweme();
            String eventType = LJJIJIIJIL().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            this.i = eventType;
            C1229530hzY c1229530hzY = this.l;
            if (c1229530hzY != null && (qLiveData = c1229530hzY.l) != null) {
                value = qLiveData.getValue();
            }
            this.j = value;
            LJJIL(qModel);
            if (!this.p) {
                this.p = true;
                LJJIJIL(this.g);
                if (this.g.isAdded()) {
                    this.g.getActivity();
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" presenter class ");
        sb.append(getClass());
        CrashlyticsWrapper.log(3, "FeedLayerMaskPresenter", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJII(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (qModel == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" asyncBind presenter class ");
            sb.append(getClass());
            CrashlyticsWrapper.log(3, "FeedLayerMaskPresenter", StringBuilderCache.release(sb));
            return;
        }
        this.o = true;
        if (!this.n) {
            this.n = true;
        }
        LJJIJL(view, qModel);
    }
}
