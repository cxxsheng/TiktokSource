package X;

import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.aweme.view.DuxPopoverPrompt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744740T3d extends DuxMultiStylePrompt {
    public final Activity LJ;
    public final View LJFF;
    public final boolean LJI;
    public final int LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final int LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public int LJIIL;
    public DuxPopoverPrompt.ArrowLocation LJIILIIL;

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final String LIZIZ() {
        return "bubble";
    }

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final void LIZJ() {
        LJII().dismiss();
    }

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final boolean LIZLLL() {
        return LJII().isShowing();
    }

    public final InterfaceC1386040m3z LJII() {
        return (InterfaceC1386040m3z) this.LJIIJ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C744740T3d.LJFF(int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C744740T3d(Activity activity, C0S0W config, View anchor, int i, Function0 function0) {
        super(activity, config);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.LJ = activity;
        this.LJFF = anchor;
        this.LJI = false;
        this.LJII = i;
        this.LJIIIIZZ = function0;
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f061bd5);
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 862));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(812));
        this.LJIIL = 80;
        this.LJIILIIL = DuxPopoverPrompt.ArrowLocation.LEFT;
    }
}
