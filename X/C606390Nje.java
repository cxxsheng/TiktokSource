package X;

import com.bytedance.android.window.shop.repository.tab.entity.WindowProductCategoryVODeprecated;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606390Nje extends C0NPE {
    public static final /* synthetic */ int l = 0;
    public final WindowProductCategoryVODeprecated j;
    public int k;

    public final void LIZLLL(String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Iterator<C611000Nr5> it = this.j.j.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().LIZ, categoryId)) {
                if (i >= 0) {
                    this.k = i;
                    return;
                }
                return;
            }
            i++;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C606390Nje(WindowProductCategoryVODeprecated categoryVO, String str) {
        super(2511);
        Intrinsics.checkNotNullParameter(categoryVO, "categoryVO");
        this.j = categoryVO;
        if (str != null) {
            LIZLLL(str);
        }
    }
}
