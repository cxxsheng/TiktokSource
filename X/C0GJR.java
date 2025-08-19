package X;

import android.content.Context;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequest;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GJR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GJR {
    public final Context LIZ;
    public final AwemeDraft LIZIZ;
    public final RestoreRequest LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GJR) {
            return CheckNpe.checkEqual(((C0GJR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RestoreParams:%s,%s,%s", LIZ());
    }

    public C0GJR(Context context, AwemeDraft draft, RestoreRequest request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = context;
        this.LIZIZ = draft;
        this.LIZJ = request;
    }
}
