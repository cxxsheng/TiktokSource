package X;

import com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.FeedListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180731AGe<Response, ReqParam> extends QGroupPresenter implements C1AGZ<Response, ReqParam> {
    public final FeedListPresenter<Response, ReqParam> a;

    @Override // X.C1AGZ
    public final C1AFW<Aweme, Response, ReqParam> LLLLLLZZ() {
        return this.a.LLLLLLZZ();
    }

    public C2180731AGe(C1AGH<Response, ReqParam> config) {
        FeedListPresenter<Response, ReqParam> feedListPresenter;
        Intrinsics.checkNotNullParameter(config, "config");
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            feedListPresenter = new C2180811AGm<>(config);
        } else {
            feedListPresenter = new FeedListPresenter<>(config);
        }
        this.a = feedListPresenter;
        add(feedListPresenter);
        if (config.LJFF) {
            add(new C20295314Mq(config.LIZ, config.LIZIZ));
        }
    }
}
