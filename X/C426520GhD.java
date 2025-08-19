package X;

import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GhD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426520GhD {
    public final BriefAwemeDraft LIZ;
    public final DraftDeleteFrom LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C426520GhD) {
            return CheckNpe.checkEqual(((C426520GhD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DraftEraseParams:%s,%s", LIZ());
    }

    public C426520GhD(BriefAwemeDraft draft, DraftDeleteFrom from) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = draft;
        this.LIZIZ = from;
    }
}
