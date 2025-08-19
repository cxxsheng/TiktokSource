package X;

import android.content.Context;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429080GlL {
    public final VideoPublishEditModel LIZ;
    public final InterfaceC429180GlV LIZIZ;
    public final WeakReference<Context> LIZJ;
    public final AwemeDraft LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C429080GlL) {
            return CheckNpe.checkEqual(((C429080GlL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DraftRestoreOnEditParams:%s,%s,%s,%s", LIZ());
    }

    public C429080GlL(VideoPublishEditModel model, DraftPathService pathService, WeakReference context, AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(pathService, "pathService");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draft, "draft");
        this.LIZ = model;
        this.LIZIZ = pathService;
        this.LIZJ = context;
        this.LIZLLL = draft;
    }
}
