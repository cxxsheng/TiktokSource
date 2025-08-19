package X;

import com.bytedance.android.window.shop.repository.dto.WindowComponentResponseDTO;
import com.bytedance.android.window.shop.repository.vo.ShopComponentResponseVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NZW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NZW {
    public static final void LIZ(ShopComponentResponseVO shopComponentResponseVO, WindowComponentResponseDTO responseDTO) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(shopComponentResponseVO, "<this>");
        Intrinsics.checkNotNullParameter(responseDTO, "responseDTO");
        List<C0NY6> components = responseDTO.getComponents();
        if (components != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(components, 10));
            Iterator<T> it = components.iterator();
            while (it.hasNext()) {
                arrayList.add(C0NY7.LIZ((C0NY6) it.next()));
            }
        } else {
            arrayList = new ArrayList();
        }
        shopComponentResponseVO.setComponents(arrayList);
        shopComponentResponseVO.setLogExtra(responseDTO.getLogExtra());
        shopComponentResponseVO.setExtraSchema(responseDTO.getExtraSchema());
    }
}
