package X;

import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowSearchResultItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NUM, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0NUM extends C04FM {
    public final WindowV2ProductItemVO LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NUM(WindowSearchResultItemType itemType, WindowV2ProductItemVO storeV2ProductItemVO) {
        super(itemType);
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(storeV2ProductItemVO, "storeV2ProductItemVO");
        this.LIZIZ = storeV2ProductItemVO;
    }
}
