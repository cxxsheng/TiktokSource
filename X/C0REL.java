package X;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0REL, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0REL {
    public final List<MediaModel> LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0REL) {
            return CheckNpe.checkEqual(((C0REL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Materials:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0REL(List<? extends MediaModel> mediaList, String creationId) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = mediaList;
        this.LIZIZ = creationId;
    }
}
