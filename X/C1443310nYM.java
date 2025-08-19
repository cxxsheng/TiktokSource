package X;

import com.bytedance.android.live.broadcast.viewmodel.ForenoticeEntryViewModel;
import com.bytedance.android.live.broadcast.widget.PreLiveSettingDialog;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443310nYM {
    public final Function0<Unit> LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public final ForenoticeEntryViewModel LIZ() {
        return (ForenoticeEntryViewModel) this.LIZIZ.getValue();
    }

    public C1443310nYM(PreLiveSettingDialog dialogFragment, Function0 dismissAction) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        this.LIZ = dismissAction;
        this.LIZIZ = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30((LiveDialogFragment) dialogFragment, 246));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 245));
    }
}
