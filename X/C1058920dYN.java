package X;

import com.ss.android.ugc.aweme.comment.api.bravo.ICommentController;
import com.ss.android.ugc.aweme.comment.bravo.comment.CommentControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dYN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1058920dYN {
    public final ICommentController LIZ;
    public Function2<? super Float, ? super Float, Unit> LIZIZ;
    public Function1<? super Boolean, Unit> LIZJ;
    public Function3<? super Float, ? super Float, ? super Integer, Boolean> LIZLLL;
    public Function1<? super C21589719Um, Boolean> LJ;
    public Function1<? super C21588719Uc, Unit> LJFF;
    public Function1<? super C2082707z4, Unit> LJI;

    public final C1058920dYN LIZ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJI = callback;
        return this;
    }

    public C1058920dYN(CommentControllerImpl commentController) {
        Intrinsics.checkNotNullParameter(commentController, "commentController");
        this.LIZ = commentController;
    }
}
