package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import java.util.List;
import kotlin.coroutines.Continuation;

/* renamed from: X.09Em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2380909Em implements ILandscapeDataSource {
    public LandscapeListData LIZ;
    public LandscapeListData LIZIZ;

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final Object getKey() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final boolean hasMore() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final boolean hasPre() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final Object loadLatest(Continuation<? super List<? extends QModel>> continuation) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final Object loadMore(Continuation<? super List<? extends QModel>> continuation) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final Object refresh(Continuation<? super List<? extends QModel>> continuation) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final LandscapeListData getInputListData() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final LandscapeListData getOutputListData() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final AsyncQListDataSource getAsyncQListDataSource() {
        return ILandscapeDataSource.DefaultImpls.getAsyncQListDataSource(this);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final void setInputListData(LandscapeListData landscapeListData) {
        this.LIZ = landscapeListData;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final void setOutputListData(LandscapeListData landscapeListData) {
        this.LIZIZ = landscapeListData;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final boolean checkItemValid(Aweme aweme) {
        return ILandscapeDataSource.DefaultImpls.checkItemValid(this, aweme);
    }
}
