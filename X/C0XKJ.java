package X;

import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.ss.android.ugc.aweme.school.detail.data.api.SchoolDetailFlowSource;
import com.ss.android.ugc.aweme.school.detail.data.model.SchoolDetailFlowParam;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0XKJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKJ extends EzListViewModel<Long, C858850Xfs> {
    public SchoolDetailFlowParam d;

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<Long, C858850Xfs> providePagingConfig() {
        return new EzPagingConfig(12, 18, new SchoolDetailFlowSource(this));
    }

    public C0XKJ() {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
    }
}
