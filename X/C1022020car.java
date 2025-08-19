package X;

import Y.ACallableS12S0310000_23;
import Y.ACallableS25S1200000_23;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.touch.DismissReason;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachDelayShowBubbleV2Exp;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0car, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022020car implements InterfaceC1005100c9Z {
    public boolean LIZ;
    public long LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ C1021060cZJ LIZLLL;
    public final /* synthetic */ Continuation<AbstractC1022050cau> LJ;
    public final /* synthetic */ AbstractC1022410cbU LJFF;
    public final /* synthetic */ Function1<C1021060cZJ, Unit> LJI;
    public final /* synthetic */ Function2<C1021060cZJ, DismissReason, Unit> LJII;

    @Override // X.InterfaceC1005100c9Z
    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBubble onClick, tab=");
        sb.append(this.LIZJ);
        sb.append(", component=");
        sb.append(this.LIZLLL.LIZ);
        sb.append(" <<<");
        ALog.i("MsgReachUtils", StringBuilderCache.release(sb));
        this.LIZ = true;
        Function1<C1021060cZJ, Unit> function1 = this.LJI;
        if (function1 != null) {
            function1.invoke(this.LIZLLL);
        }
    }

    @Override // X.InterfaceC1005100c9Z
    public final void onShow() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBubble, onShow, tab=");
        sb.append(this.LIZJ);
        sb.append(", component=");
        sb.append(this.LIZLLL.LIZ);
        sb.append(" <<<");
        ALog.i("MsgReachUtils", StringBuilderCache.release(sb));
        this.LIZIZ = System.currentTimeMillis();
        Continuation<AbstractC1022050cau> continuation = this.LJ;
        C1022080cax c1022080cax = C1022080cax.LIZLLL;
        Result.m1866constructorimpl(c1022080cax);
        continuation.resumeWith(c1022080cax);
    }

    @Override // X.InterfaceC1005100c9Z
    public final void onDismiss() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBubble onDismiss, tab=");
        sb.append(this.LIZJ);
        sb.append(", component=");
        sb.append(this.LIZLLL.LIZ);
        sb.append(" <<<");
        ALog.i("MsgReachUtils", StringBuilderCache.release(sb));
        if (System.currentTimeMillis() - this.LIZIZ < this.LJFF.LIZJ * 1000) {
            z = true;
        } else {
            z = false;
        }
        Task.call(new ACallableS12S0310000_23(this.LJII, this.LIZLLL, z, this, 1), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC1005100c9Z
    public final void onFail(String failMessage) {
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
        C1022040cat c1022040cat = (C1022040cat) MsgReachDelayShowBubbleV2Exp.LIZIZ.getValue();
        if (c1022040cat != null) {
            zLIZIZ = c1022040cat.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        if (zLIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showBubble, onFail, tab=");
            sb.append(this.LIZJ);
            sb.append(", component=");
            sb.append(this.LIZLLL.LIZ);
            sb.append(" <<< ");
            sb.append(failMessage);
            ALog.i("MsgReachUtils", StringBuilderCache.release(sb));
            Task.call(new ACallableS25S1200000_23(this.LJFF, failMessage, this.LJ, 0), Task.UI_THREAD_EXECUTOR);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showBubble onFailed, tab=");
        sb2.append(this.LIZJ);
        sb2.append(", component=");
        sb2.append(this.LIZLLL.LIZ);
        sb2.append(" <<< ");
        sb2.append(failMessage);
        ALog.i("MsgReachUtils", StringBuilderCache.release(sb2));
        Task.call(new ACallableS25S1200000_23(this.LJFF, failMessage, this.LJ, 1), Task.UI_THREAD_EXECUTOR);
    }

    public C1022020car(String str, C1021060cZJ c1021060cZJ, SafeContinuation safeContinuation, AbstractC1022410cbU abstractC1022410cbU, Function1 function1, Function2 function2) {
        this.LIZJ = str;
        this.LIZLLL = c1021060cZJ;
        this.LJ = safeContinuation;
        this.LJFF = abstractC1022410cbU;
        this.LJI = function1;
        this.LJII = function2;
    }
}
