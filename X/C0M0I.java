package X;

import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M0I, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M0I extends EzListViewModel<Integer, C0M0F> {
    public C0M0I() {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
    }

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<Integer, C0M0F> providePagingConfig() {
        C0M0J.LIZ.getClass();
        int i = C0M0J.LIZIZ;
        int i2 = C0M0J.LIZJ;
        Intrinsics.checkNotNull(null);
        return new EzPagingConfig(i, i2, null);
    }
}
