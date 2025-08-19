package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.AfterSharePushGuideHelper;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomShareCompleteModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS85S0400000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* renamed from: X.0tZe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674750tZe extends IExtendBusinessFeedKtAsyncPresenter<InterfaceC861103Hy, InterfaceC2027607qB> {

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<QUIModule> f3627t = new ArrayList<>();
    public boolean u;
    public VideoItemParams v;

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final Class<InterfaceC861103Hy> LJJJJLL() {
        return InterfaceC861103Hy.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final Class<InterfaceC2027607qB> LJJJJZ() {
        return InterfaceC2027607qB.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        getQContext().getUiManager().setVisibility(FeedBottomShareCompleteModule.class, 8);
    }

    @Subscribe
    public final void onSearchShareFragmentDismissEvent(C1839840xrv event) throws JSONException {
        Fragment fragment;
        Context context;
        Map<String, String> mapLIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        AfterSharePushGuideHelper afterSharePushGuideHelper = AfterSharePushGuideHelper.LIZ;
        VideoItemParams videoItemParams = this.v;
        Function1<Boolean, Unit> function1 = null;
        if (videoItemParams != null) {
            fragment = videoItemParams.fragment;
        } else {
            fragment = null;
        }
        afterSharePushGuideHelper.getClass();
        List<ShareCompleteEvent> list = AfterSharePushGuideHelper.LIZJ;
        ShareCompleteEvent shareCompleteEvent = (ShareCompleteEvent) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (shareCompleteEvent != null) {
            if (fragment != null) {
                context = fragment.getContext();
            } else {
                context = null;
            }
            List<PushGuideHeaderContentModel> listLIZ = AfterSharePushGuideHelper.LIZ(context, shareCompleteEvent);
            if (listLIZ.isEmpty()) {
                mapLIZIZ = null;
            } else {
                mapLIZIZ = AfterSharePushGuideHelper.LIZIZ(listLIZ.get(0));
            }
            C20523615Cl c20523615Cl = C20523615Cl.LIZIZ;
            WeakReference<Function1<Boolean, Unit>> weakReference = AfterSharePushGuideHelper.LIZLLL;
            if (weakReference != null) {
                function1 = weakReference.get();
            }
            c20523615Cl.LIZIZ("after_share_im", fragment, listLIZ, mapLIZIZ, function1, null);
        }
        ((ArrayList) list).clear();
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
        final VideoItemParams videoItemParams = (VideoItemParams) qModel;
        this.g = videoItemParams.getAweme();
        this.v = videoItemParams;
        if (!videoItemParams.feedItemFragment.isAdded()) {
            return;
        }
        if (!this.u) {
            this.u = true;
            C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
            final FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
            QLiveData<ShareCompleteEvent> qLiveData = feedItemFragmentVM.u1;
            C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            qLiveData.observe(feedItemFragment, new AbstractC1321470kNq<ShareCompleteEvent>() { // from class: X.0tZf
                @Override // X.AbstractC1321470kNq
                public final void LIZ(ShareCompleteEvent shareCompleteEvent) throws JSONException {
                    ShareCompleteEvent data = shareCompleteEvent;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                    if (awemeLJJIJLIJ != null && TextUtils.equals(data.aid, awemeLJJIJLIJ.getAid())) {
                        AfterSharePushGuideHelper.LIZ.LIZLLL(data, videoItemParams.fragment, new ALambdaS85S0400000_4(data, awemeLJJIJLIJ, this.a, feedItemFragmentVM, 2));
                    }
                }
            });
        }
        EventBusWrapper.register(this);
    }
}
