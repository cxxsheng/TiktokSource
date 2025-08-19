package X;

import Y.AConsumerS113S0100000_26;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.search_article.api.FeedLongArticleDetailApi;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS96S0110000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hus, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226630hus extends QViewModel {
    public final MutableLiveData<AbstractC1226670huw> a = new MutableLiveData<>();
    public Aweme b;
    public ArticleDetailParams c;
    public Disposable d;

    public final void Yk1(boolean z) {
        ArticleDetailParams articleDetailParams;
        String awemeId;
        Aweme aweme = this.b;
        if ((aweme == null || (awemeId = aweme.getAid()) == null) && ((articleDetailParams = this.c) == null || (awemeId = articleDetailParams.getAwemeId()) == null)) {
            this.a.setValue(new C1226650huu("empty aid"));
            return;
        }
        FeedLongArticleDetailApi.LIZ.getClass();
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        Object objCreate = RetrofitFactoryExtKt.createRetrofit(API_URL_PREFIX_SI).create(FeedLongArticleDetailApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.d = C0G0B.LIZ(((FeedLongArticleDetailApi) objCreate).fetchArticleDetail(awemeId, null, null)).subscribe(new AConsumerS113S0100000_26(new ALambdaS96S0110000_26(this, z, 6), 55), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 689), 55));
    }
}
