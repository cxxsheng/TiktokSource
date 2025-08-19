package X;

import com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowSearchResultItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04FM, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C04FM {
    public final WindowSearchResultItemType LIZ;

    public int hashCode() {
        return this.LIZ.hashCode() * 31;
    }

    public C04FM(WindowSearchResultItemType itemType) {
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
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowBaseViewObject");
        if (this.LIZ == ((C04FM) obj).LIZ) {
            return true;
        }
        return false;
    }
}
