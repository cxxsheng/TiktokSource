package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.AdditionalInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentListPagingSource;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.SortType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Xgc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859310Xgc extends EzListViewModel<Long, HotFlowCardItem> {
    public String d;
    public Map<String, String> e;
    public SortType f;
    public Map<String, String> g;
    public HotSearchCommentParam h;
    public final MutableLiveData<String> i;
    public final MutableLiveData<String> j;
    public final MutableLiveData<AdditionalInfoStruct> k;
    public HashMap<String, String> l;

    /* renamed from: m, reason: collision with root package name */
    public HashMap<String, String> f2445m;
    public boolean n;
    public final MutableLiveData<List<String>> o;
    public final HashSet<String> p;
    public final HotSearchCommentListPagingSource q;

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<Long, HotFlowCardItem> providePagingConfig() {
        return new EzPagingConfig(8, 8, this.q);
    }

    public C859310Xgc() {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
        this.d = "/aweme/v1/hotspot/aladdin/item/list/";
        this.e = new HashMap();
        this.f = SortType.MIX;
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new HashSet<>();
        this.q = new HotSearchCommentListPagingSource(this);
    }
}
