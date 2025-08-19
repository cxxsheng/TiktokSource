package X;

import Y.AConsumerS113S0100000_26;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.AIParseDetailApi;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.DPPAIParseRequestPresenter$requestGeneralAbstract$2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0hsQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225110hsQ extends C1225190hsY {
    public final Function1<SearchExtraStruct, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f3086t;

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        Disposable disposable = this.f3086t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1225110hsQ(Function1<? super SearchExtraStruct, Unit> successCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        this.s = successCallback;
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        DetailPagePanelParams detailPagePanelParams;
        Aweme aweme;
        String aid;
        User author;
        String uid;
        Video video;
        String str;
        SearchExtraStruct searchExtraStruct;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        if (Intrinsics.areEqual(LJJIZ().getEventType(), "homepage_hot") && LJJIZ().getAweme() != null && (detailPagePanelParams = this.q) != null && !C957203hv.LIZ(detailPagePanelParams)) {
            Aweme aweme2 = LJJIZ().getAweme();
            if ((aweme2 == null || (searchExtraStruct = aweme2.getSearchExtraStruct()) == null || searchExtraStruct.getGeneralAbstract() == null) && (aweme = LJJIZ().getAweme()) != null && (aid = aweme.getAid()) != null && (author = aweme.getAuthor()) != null && (uid = author.getUid()) != null && (video = aweme.getVideo()) != null) {
                int duration = video.getDuration();
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
                if (iSearchService != null && iSearchService.T()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                AIParseDetailApi.LIZ.getClass();
                Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://search5-search-lq.amemv.com").build().create(AIParseDetailApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                this.f3086t = ((AIParseDetailApi) objCreate).getPanelDetail(aid, uid, duration, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 158), 17), new AConsumerS113S0100000_26((DPPAIParseRequestPresenter$requestGeneralAbstract$2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.DPPAIParseRequestPresenter$requestGeneralAbstract$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        String message;
                        Throwable th2 = th;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("request general abstract failed, ");
                        Throwable cause = null;
                        if (th2 != null) {
                            message = th2.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        sb.append(", ");
                        if (th2 != null) {
                            cause = th2.getCause();
                        }
                        sb.append(cause);
                        ALog.i("DPPAIParseRequest", StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                }, 17));
            }
        }
    }
}
