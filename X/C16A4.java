package X;

import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag;
import com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16A4, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16A4 implements AnonymousClass1688 {
    public static final C16A4 LJFF = new C16A4(0);
    public final String LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final List<AnchorIntentionAction> LIZLLL;
    public final List<MinorTag> LJ;

    public C16A4() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16A4) {
            return CheckNpe.checkEqual(((C16A4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExpandViewState:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C16A4(int i) {
        this(-1L, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), "", false);
    }

    public C16A4(long j, List extendActions, List tags, String uniqueId, boolean z) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(extendActions, "extendActions");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.LIZ = uniqueId;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = extendActions;
        this.LJ = tags;
    }
}
