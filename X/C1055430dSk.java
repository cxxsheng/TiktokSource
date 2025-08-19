package X;

import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055430dSk {
    public static final boolean LIZ(C1055130dSG c1055130dSG) {
        String strLJIIJ;
        Intrinsics.checkNotNullParameter(c1055130dSG, "<this>");
        CommentRoot<?> commentRootLJIIJJI = c1055130dSG.LJIIJJI();
        CharSequence charSequenceFy0 = null;
        if (commentRootLJIIJJI != null) {
            strLJIIJ = C1052020dNF.LJIIJ(commentRootLJIIJJI);
        } else {
            strLJIIJ = null;
        }
        InterfaceC1055630dT4 interfaceC1055630dT4 = c1055130dSG.A;
        if (interfaceC1055630dT4 != null) {
            charSequenceFy0 = interfaceC1055630dT4.fy0(true);
        }
        return Intrinsics.areEqual(strLJIIJ, charSequenceFy0);
    }
}
