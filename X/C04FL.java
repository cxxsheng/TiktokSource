package X;

import com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowSearchResultItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04FL, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04FL extends C04FM {
    public final boolean LIZIZ;
    public final boolean LIZJ;

    @Override // X.C04FM
    public final int hashCode() {
        int i;
        int iHashCode = super.hashCode() * 31;
        int i2 = 1231;
        if (this.LIZIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = (iHashCode + i) * 31;
        if (!this.LIZJ) {
            i2 = 1237;
        }
        return i3 + i2;
    }

    @Override // X.C04FM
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
        if (!Intrinsics.areEqual(C04FL.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowRecommendNoticeVO");
        C04FL c04fl = (C04FL) obj;
        if (this.LIZIZ == c04fl.LIZIZ && this.LIZJ == c04fl.LIZJ) {
            return true;
        }
        return false;
    }

    public C04FL(boolean z, boolean z2) {
        super(WindowSearchResultItemType.RECOMMEND_NOTICE);
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
