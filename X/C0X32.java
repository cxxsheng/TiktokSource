package X;

import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.ss.android.ugc.aweme.feed.danmaku.datasource.DanmakuListSource;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.utils.CommercializeTrack;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X32, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X32 extends EzListViewModel<Long, DanmakuStruct> {
    public final QLiveData<DanmakuStruct> d;
    public final QLiveData<DanmakuStruct> e;
    public final QLiveData<DanmakuStruct> f;
    public final QLiveData<DanmakuStruct> g;
    public final QLiveData<Unit> h;
    public Aweme i;
    public String j;
    public String k;
    public String l;

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<Long, DanmakuStruct> providePagingConfig() {
        return new EzPagingConfig(100, 50, new DanmakuListSource(this.i, this.j));
    }

    public C0X32() {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
        this.d = new QLiveData<>();
        this.e = new QLiveData<>();
        this.f = new QLiveData<>();
        this.g = new QLiveData<>();
        this.h = new QLiveData<>();
    }

    public final void bl1(DanmakuStruct danmakuStruct, boolean z) {
        Intrinsics.checkNotNullParameter(danmakuStruct, "danmakuStruct");
        TrackUtils.LJIIJ(this.j, "list", this.i, danmakuStruct.getDanmaKuId(), danmakuStruct.getUserId(), z, danmakuStruct.getShowDigg(), null, null, null, false, 1792);
        if (danmakuStruct.isAd()) {
            CommercializeTrack.LIZIZ(this.i, danmakuStruct.getDanmaKuId(), CommercializeTrack.DanmakuPosition.LIST);
        }
    }
}
