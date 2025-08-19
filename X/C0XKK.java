package X;

import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListSource;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0XKK, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKK extends EzListViewModel<Long, C0XKL> {
    public int d;

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<Long, C0XKL> providePagingConfig() {
        return new EzPagingConfig(20, 20, new PrivacyListSource(this));
    }

    public C0XKK() {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
    }
}
