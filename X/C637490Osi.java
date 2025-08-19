package X;

import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Osi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637490Osi implements InterfaceC637510Osk<Integer> {
    public final int a;

    @Override // X.InterfaceC637510Osk
    public final Integer getValue() {
        return Integer.valueOf(this.a);
    }

    public C637490Osi(ECPromotionList eCPromotionList) {
        int i;
        if (eCPromotionList == null) {
            i = 0;
        } else {
            List<ECPromotion> list = eCPromotionList.d;
            i = !(list == null ? CollectionsKt__CollectionsKt.emptyList() : list).isEmpty() ? 1 : 0;
        }
        this.a = i;
    }
}
