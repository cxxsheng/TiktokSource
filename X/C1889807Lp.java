package X;

import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1889807Lp {
    public final ITabView.TabType LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1889807Lp.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView.TabItem");
        C1889807Lp c1889807Lp = (C1889807Lp) obj;
        if (this.LIZ == c1889807Lp.LIZ && Intrinsics.areEqual(this.LIZIZ, c1889807Lp.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1889807Lp(ITabView.TabType type, String title) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = type;
        this.LIZIZ = title;
    }
}
