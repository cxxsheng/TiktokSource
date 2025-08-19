package X;

import com.bytedance.android.ec.store.search.recyclerview.vo.SearchResultItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.040w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC10715040w {
    public final SearchResultItemType LIZ;

    public int hashCode() {
        return this.LIZ.hashCode() * 31;
    }

    public AbstractC10715040w(SearchResultItemType itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        this.LIZ = itemType;
    }

    public boolean equals(Object obj) {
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
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.store.search.recyclerview.vo.BaseViewObject");
        if (this.LIZ == ((AbstractC10715040w) obj).LIZ) {
            return true;
        }
        return false;
    }
}
