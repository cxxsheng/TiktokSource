package X;

import com.bytedance.android.ec.model.response.anchorv3.AuthorReputationDTO;
import com.bytedance.android.ec.store.repository.vo.AuthorReputationVO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.repository.dto.ShopCardDTO;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603020NeD {
    public static C603030NeE LIZ(ShopCardDTO dto) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C603030NeE c603030NeE = new C603030NeE();
        dto.getShopName();
        dto.getLiving();
        dto.getShopLogo();
        c603030NeE.a = dto.getTagList();
        AuthorReputationDTO reputation = dto.getReputation();
        if (reputation != null) {
            AuthorReputationVO.Companion.getClass();
            C600790Nac.LIZ(reputation);
        }
        dto.getStoreUrl();
        List<C604900NhF> products = dto.getProducts();
        if (products != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(products, 10));
            for (C604900NhF c604900NhF : products) {
                StoreV2ProductItemVO.R.getClass();
                arrayList.add(C604890NhE.LIZIZ(c604900NhF));
            }
        } else {
            arrayList = null;
        }
        c603030NeE.b = arrayList;
        dto.getShopXzgInfo();
        dto.getBrandTag();
        c603030NeE.c = dto.getLogExtra();
        return c603030NeE;
    }
}
