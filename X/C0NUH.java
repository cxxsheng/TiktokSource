package X;

import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.search.recyclerview.vo.SearchResultItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NUH, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0NUH extends AbstractC10715040w {
    public final StoreV2ProductItemVO LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NUH(SearchResultItemType itemType, StoreV2ProductItemVO storeV2ProductItemVO) {
        super(itemType);
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(storeV2ProductItemVO, "storeV2ProductItemVO");
        this.LIZIZ = storeV2ProductItemVO;
    }
}
