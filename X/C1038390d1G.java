package X;

import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038390d1G {
    public static final CommentColorMode LIZ(AbstractC1040350d4Q<? extends InterfaceC961310b0w> abstractC1040350d4Q) {
        Intrinsics.checkNotNullParameter(abstractC1040350d4Q, "<this>");
        VHSharedDataComponent vHSharedDataComponentLIZIZ = LIZIZ(abstractC1040350d4Q);
        if (vHSharedDataComponentLIZIZ != null) {
            return vHSharedDataComponentLIZIZ.LJIIIZ;
        }
        return null;
    }

    public static final VHSharedDataComponent LIZIZ(AbstractC1040350d4Q<? extends InterfaceC961310b0w> abstractC1040350d4Q) {
        Intrinsics.checkNotNullParameter(abstractC1040350d4Q, "<this>");
        return (VHSharedDataComponent) abstractC1040350d4Q.LJIIIIZZ(VHSharedDataComponent.class);
    }

    public static final VideoCommentPageParam LIZJ(AbstractC1040350d4Q<? extends InterfaceC961310b0w> abstractC1040350d4Q) {
        Intrinsics.checkNotNullParameter(abstractC1040350d4Q, "<this>");
        VHSharedDataComponent vHSharedDataComponentLIZIZ = LIZIZ(abstractC1040350d4Q);
        if (vHSharedDataComponentLIZIZ != null) {
            return vHSharedDataComponentLIZIZ.LJJIIZI();
        }
        return null;
    }

    public static final boolean LIZLLL(AbstractC1040350d4Q<? extends InterfaceC961310b0w> abstractC1040350d4Q) {
        Intrinsics.checkNotNullParameter(abstractC1040350d4Q, "<this>");
        VHSharedDataComponent vHSharedDataComponentLIZIZ = LIZIZ(abstractC1040350d4Q);
        if (vHSharedDataComponentLIZIZ != null && C1041280d5v.LIZLLL(vHSharedDataComponentLIZIZ.LJIIIZ)) {
            return true;
        }
        return false;
    }

    public static final boolean LJ(AbstractC1040350d4Q<? extends InterfaceC961310b0w> abstractC1040350d4Q) {
        Intrinsics.checkNotNullParameter(abstractC1040350d4Q, "<this>");
        VHSharedDataComponent vHSharedDataComponentLIZIZ = LIZIZ(abstractC1040350d4Q);
        if (vHSharedDataComponentLIZIZ != null && C1041280d5v.LJFF(vHSharedDataComponentLIZIZ.LJIIIZ)) {
            return true;
        }
        return false;
    }
}
