package X;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qh6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681250Qh6 {
    public final List<MediaModel> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlbumResponse:%s", this.LIZ);
    }

    public C681250Qh6(List<MediaModel> mediaModels) {
        Intrinsics.checkNotNullParameter(mediaModels, "mediaModels");
        this.LIZ = mediaModels;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C681250Qh6)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C681250Qh6) obj).LIZ}, new Object[]{this.LIZ});
    }
}
