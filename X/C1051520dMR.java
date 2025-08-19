package X;

import com.ss.android.ugc.aweme.comment.bravo.input.InputControllerImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dMR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051520dMR {
    public final InterfaceC1051330dM8 LIZ;
    public final C1051530dMS LIZIZ;
    public Function3<? super Exception, ? super Integer, ? super Comment, Unit> LIZJ;
    public Function2<? super CommentResponse, ? super CommentPublishParameters, Unit> LIZLLL;
    public Function1<? super Comment, Unit> LJ;
    public Function2<? super String, ? super Integer, Unit> LJFF;
    public Function1<? super PublishMobParam, Unit> LJI;
    public Function2<? super Comment, ? super Boolean, Unit> LJII;
    public Function1<? super Boolean, ? extends Comment> LJIIIIZZ;

    public final C1051520dMR LIZ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIIIZZ = callback;
        return this;
    }

    public final C1051520dMR LIZIZ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJI = callback;
        return this;
    }

    public final C1051520dMR LIZLLL(Function2 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJFF = callback;
        return this;
    }

    public final C1051520dMR LJ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJ = callback;
        return this;
    }

    public final C1051520dMR LJI(Function2 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJII = callback;
        return this;
    }

    public final C1051520dMR LIZJ(Function3 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1051530dMS c1051530dMS = this.LIZIZ;
        c1051530dMS.LIZIZ = true;
        c1051530dMS.LIZJ = false;
        this.LIZJ = callback;
        return this;
    }

    public final C1051520dMR LJFF(Function2 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1051530dMS c1051530dMS = this.LIZIZ;
        c1051530dMS.LIZJ = true;
        c1051530dMS.LIZIZ = true;
        this.LIZLLL = callback;
        return this;
    }

    public C1051520dMR(InputControllerImpl bravoComment, C1051530dMS bravoInputState) {
        Intrinsics.checkNotNullParameter(bravoComment, "bravoComment");
        Intrinsics.checkNotNullParameter(bravoInputState, "bravoInputState");
        this.LIZ = bravoComment;
        this.LIZIZ = bravoInputState;
    }
}
