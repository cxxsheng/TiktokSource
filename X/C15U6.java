package X;

import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15U6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15U6 {
    public final GalleryMediaModel LIZ;
    public final boolean LIZIZ;
    public final CommentNodeVO LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15U6) {
            return CheckNpe.checkEqual(((C15U6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentGalleryModel:%s,%s,%s", LIZ());
    }

    public C15U6(C15UE mediaModel, boolean z, CommentNodeVO comment) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZ = mediaModel;
        this.LIZIZ = z;
        this.LIZJ = comment;
    }
}
