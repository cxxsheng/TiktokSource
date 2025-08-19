package X;

import com.ss.android.ugc.aweme.utils.RelationMob$TrackingOptions;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8209032m {
    public static final C8209032m LIZIZ = new C8209032m(CollectionsKt__CollectionsKt.listOf((Object[]) new RelationMob$TrackingOptions[]{RelationMob$TrackingOptions.IS_FRIENDS, RelationMob$TrackingOptions.RELATION_TAG, RelationMob$TrackingOptions.IS_REAL_RELATION}));
    public final List<RelationMob$TrackingOptions> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationMob$TrackingContext:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8209032m(List<? extends RelationMob$TrackingOptions> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.LIZ = options;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8209032m)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C8209032m) obj).LIZ}, new Object[]{this.LIZ});
    }
}
