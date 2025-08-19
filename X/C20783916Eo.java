package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.ui.AwemeListFragment;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.16Eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20783916Eo extends C0Z3R<AbsPostAwemeModel, BaseListPresenter<AbsPostAwemeModel>> implements InterfaceC1351320l9z, InterfaceC1351280l9v {
    public final FeedParam a;

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return !this.mModel.LJJIJIIJIL();
    }

    @Override // X.InterfaceC1351320l9z
    public final boolean shouldSetRefreshListener() {
        return this.mModel.LJJIJIIJIL();
    }

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        PRESENTER presenter = this.mPresenter;
        if (presenter instanceof C20783816En) {
            ((C20783816En) presenter).a = c0z31;
        }
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        PRESENTER presenter = this.mPresenter;
        if (presenter instanceof C20783816En) {
            ((C20783816En) presenter).b = true;
        }
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        int i2;
        FeedParam feedParam = this.a;
        if (feedParam != null && feedParam.isMyProfile()) {
            i2 = 1000;
        } else {
            i2 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        return i2 + i;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
    public C20783916Eo(AbstractC1023460cdB abstractC1023460cdB, FeedParam feedParam) {
        AwemeListFragment.AwemeListCategory awemeListCategory;
        this.a = feedParam;
        if (abstractC1023460cdB instanceof AbsPostAwemeModel) {
            this.mModel = abstractC1023460cdB;
        } else if (feedParam.getVideoType() == 0) {
            this.mModel = new PostAwemeModel(feedParam.isMyProfile(), feedParam.getUid(), feedParam.getSecUid(), 0);
        } else {
            int videoType = feedParam.getVideoType();
            boolean zIsMyProfile = feedParam.isMyProfile();
            AwemeListFragment.AwemeListCategory[] awemeListCategoryArrValues = AwemeListFragment.AwemeListCategory.values();
            int length = awemeListCategoryArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    awemeListCategory = awemeListCategoryArrValues[i];
                    if (awemeListCategory.type == videoType && awemeListCategory.isMyProfile == zIsMyProfile) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AwemeListFragmentImpl Unknown Category:");
                    sb.append(videoType);
                    sb.append("\tisMyProfile:");
                    sb.append(zIsMyProfile);
                    CrashlyticsWrapper.catchException(new IllegalArgumentException(StringBuilderCache.release(sb)));
                    awemeListCategory = null;
                    break;
                }
            }
            this.mModel = new C2262431DaA(awemeListCategory, feedParam.getUid(), feedParam.getSecUid());
        }
        if (feedParam.getVideoType() == 0) {
            this.mPresenter = new C20783816En();
        } else {
            this.mPresenter = new BaseListPresenter();
        }
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        this.mPresenter.sendRequest(Integer.valueOf(i));
    }
}
