package X;

import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OG7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OG7 implements InterfaceC374030Eek {
    public final List<ECPromotion> LIZ;
    public final C0OG6 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OG7)) {
            return false;
        }
        C0OG7 c0og7 = (C0OG7) obj;
        return Intrinsics.areEqual(this.LIZ, c0og7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0og7.LIZIZ);
    }

    public final int hashCode() {
        List<ECPromotion> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C0OG6 c0og6 = this.LIZIZ;
        return iHashCode + (c0og6 != null ? c0og6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaybackPromotionListState(promotions=");
        sb.append(this.LIZ);
        sb.append(", header=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0OG7() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0OG7(List<? extends ECPromotion> list, C0OG6 c0og6) {
        this.LIZ = list;
        this.LIZIZ = c0og6;
    }
}
