package X;

import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC615760Nyl {
    public final ShopFeedItemType LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode() * 31;
    }

    public AbstractC615760Nyl(ShopFeedItemType itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        this.LIZ = itemType;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.shopping.store.shopfeed.list.ShopFeedBaseViewObject");
        if (this.LIZ == ((AbstractC615760Nyl) obj).LIZ) {
            return true;
        }
        return false;
    }
}
