package X;

import android.content.Context;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GhA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426490GhA {
    public final AwemeDraft LIZ;
    public final InterfaceC429180GlV LIZIZ;
    public final WeakReference<Context> LIZJ;
    public final long LIZLLL;
    public final Map<String, Object> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C426490GhA) {
            return CheckNpe.checkEqual(((C426490GhA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DraftRestoreParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C426490GhA(AwemeDraft draft, DraftPathService pathService, WeakReference context, long j, Map restoreCache) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(pathService, "pathService");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(restoreCache, "restoreCache");
        this.LIZ = draft;
        this.LIZIZ = pathService;
        this.LIZJ = context;
        this.LIZLLL = j;
        this.LJ = restoreCache;
    }
}
