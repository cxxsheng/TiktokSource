package X;

import com.ss.android.ugc.aweme.comment.bravo.input.InputControllerImpl;
import com.ss.android.ugc.aweme.comment.model.ClickPublishParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dTu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056150dTu {
    public final InterfaceC1051330dM8 LIZ;
    public final C1051530dMS LIZIZ;
    public Function1<? super Boolean, Unit> LIZJ;
    public Function1<? super Boolean, Unit> LIZLLL;
    public Function1<? super ClickPublishParams, Unit> LJ;
    public Function1<? super int[], Unit> LJFF;

    public final C1056150dTu LIZ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.LIZ = false;
        this.LIZLLL = callback;
        return this;
    }

    public final C1056150dTu LIZIZ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.LIZ = true;
        this.LIZJ = callback;
        return this;
    }

    public C1056150dTu(InputControllerImpl bravoComment, C1051530dMS bravoInputState) {
        Intrinsics.checkNotNullParameter(bravoComment, "bravoComment");
        Intrinsics.checkNotNullParameter(bravoInputState, "bravoInputState");
        this.LIZ = bravoComment;
        this.LIZIZ = bravoInputState;
    }
}
