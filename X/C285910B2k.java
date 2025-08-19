package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285910B2k {
    public final List<FeedItem> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C285910B2k) {
            return CheckNpe.checkEqual(((C285910B2k) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateData:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C285910B2k(List<? extends FeedItem> items, boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ = items;
        this.LIZIZ = z;
    }
}
