package X;

import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047950dGg extends AbstractC1047960dGh {
    public final VideoCommentPageParam LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1047950dGg) {
            return CheckNpe.checkEqual(((C1047950dGg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentBizEvent$PageParamChange:%s,%s", LIZ());
    }

    public C1047950dGg(VideoCommentPageParam param, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        this.LIZIZ = z;
    }
}
