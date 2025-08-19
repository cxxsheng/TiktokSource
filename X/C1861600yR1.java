package X;

import Y.AObjectS173S0100000_36;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yR1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861600yR1 {
    public final FragmentActivity LIZ;
    public final Function0<Unit> LIZIZ;
    public final RipsSessionListMsgReadStateViewModel LIZJ;
    public final AObjectS173S0100000_36 LIZLLL;

    public C1861600yR1(FragmentActivity activity, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = activity;
        this.LIZIZ = callback;
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModelYk1 = RipsSessionListMsgReadStateViewModel.Yk1(activity);
        Intrinsics.checkNotNullExpressionValue(ripsSessionListMsgReadStateViewModelYk1, "get(...)");
        this.LIZJ = ripsSessionListMsgReadStateViewModelYk1;
        this.LIZLLL = new AObjectS173S0100000_36(this, 75);
    }
}
