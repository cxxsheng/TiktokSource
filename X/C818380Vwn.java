package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.feed.experiment.FamiliarFeedPresenterEventBusLeakOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.interaction.barrage.quick.BarragePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vwn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C818380Vwn extends C818150VwQ {
    public Context a;
    public View b;
    public Fragment c;
    public VideoItemParams d;
    public FeedItemFragmentVM e;
    public C1655810t56 f;
    public IFeedSlidesPhotosVM g;
    public String h = "";
    public String i = "";
    public Aweme j;
    public Aweme k;
    public boolean l;

    public boolean U() {
        return this instanceof BarragePresenter;
    }

    public void bind(VideoItemParams videoItemParams) {
    }

    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public void unBind() {
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        EventBusWrapper.unregister(this);
        unBind();
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustUnbind() {
        super.mustUnbind();
        Lazy lazy = FamiliarFeedPresenterEventBusLeakOpt.LIZ;
        if (((Boolean) FamiliarFeedPresenterEventBusLeakOpt.LIZ.getValue()).booleanValue()) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.C818150VwQ
    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.f = (C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment);
        this.g = PhotosService.LIZIZ.getFeedSlidesPhotosVM(fragment);
    }

    public void T(VideoItemParams videoItemParams) {
        Fragment fragment;
        String eventType;
        Aweme aweme;
        FeedParam feedParamLJJ;
        String previousPage;
        Aweme awemeLJJJJI = null;
        if (videoItemParams != null) {
            fragment = videoItemParams.fragment;
        } else {
            fragment = null;
        }
        this.c = fragment;
        VideoItemParams videoItemParams2 = this.d;
        String str = "";
        if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
            eventType = "";
        }
        this.h = eventType;
        VideoItemParams videoItemParams3 = this.d;
        if (videoItemParams3 != null && (feedParamLJJ = videoItemParams3.LJJ()) != null && (previousPage = feedParamLJJ.getPreviousPage()) != null) {
            str = previousPage;
        }
        this.i = str;
        VideoItemParams videoItemParams4 = this.d;
        if (videoItemParams4 != null) {
            aweme = videoItemParams4.getAweme();
        } else {
            aweme = null;
        }
        this.j = aweme;
        VideoItemParams videoItemParams5 = this.d;
        if (videoItemParams5 != null) {
            awemeLJJJJI = videoItemParams5.LJJJJI();
        }
        this.k = awemeLJJJJI;
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        super.onBindSafe(qModel);
        boolean z = qModel instanceof VideoItemParams;
        VideoItemParams videoItemParams2 = null;
        if (z) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        this.d = videoItemParams;
        if (U()) {
            EventBusWrapper.register(this);
        }
        this.a = getQContext().context();
        this.b = getView();
        if (!this.l) {
            this.l = true;
            initView(getView());
        }
        if (z) {
            videoItemParams2 = (VideoItemParams) qModel;
        }
        T(videoItemParams2);
        bind(this.d);
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        Context context;
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        this.d = videoItemParams;
        if (qUIManager != null && (context = qUIManager.getContext()) != null) {
            this.a = context;
        }
        T((VideoItemParams) qModel);
    }
}
