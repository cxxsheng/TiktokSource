package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.split.list.SplitListBaseVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849320XDj extends SplitListBaseVM {
    public final MutableLiveData<MixStruct> f = new MutableLiveData<>();
    public final MutableLiveData<MixStruct> g = new MutableLiveData<>();
    public final MutableLiveData<LandscapeFeedItem> h;
    public final MutableLiveData<Long> i;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<Long> k;
    public final MutableLiveData<Long> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f2431m;
    public final MutableLiveData<C2376509Cu> n;

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<Integer, LandscapeFeedItem> providePagingConfig() {
        C849290XDg.LIZ.getClass();
        EzPagingSource<Integer, QModel> ezPagingSource = C849290XDg.LIZIZ;
        Intrinsics.checkNotNull(ezPagingSource);
        EzPagingConfig ezPagingConfig = new EzPagingConfig(9, 9, ezPagingSource);
        Intrinsics.checkNotNull(ezPagingConfig, "null cannot be cast to non-null type com.bytedance.ies.ezlist.paging.EzPagingConfig<kotlin.Int, com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem>");
        return ezPagingConfig;
    }

    public C849320XDj() {
        new MutableLiveData();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f2431m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
    }
}
