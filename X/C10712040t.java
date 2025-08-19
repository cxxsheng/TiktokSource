package X;

import com.bytedance.android.ec.store.search.recyclerview.vo.SearchResultItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.040t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10712040t extends AbstractC10715040w {
    public final boolean LIZIZ;
    public final boolean LIZJ;

    @Override // X.AbstractC10715040w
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

    @Override // X.AbstractC10715040w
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
        if (!Intrinsics.areEqual(C10712040t.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.store.search.recyclerview.vo.RecommendNoticeVO");
        C10712040t c10712040t = (C10712040t) obj;
        if (this.LIZIZ == c10712040t.LIZIZ && this.LIZJ == c10712040t.LIZJ) {
            return true;
        }
        return false;
    }

    public C10712040t(boolean z, boolean z2) {
        super(SearchResultItemType.RECOMMEND_NOTICE);
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
