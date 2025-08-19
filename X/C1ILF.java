package X;

import Y.AConsumerS139S0100000_52;
import com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ILF, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ILF extends C1BSG {
    public Disposable LIZIZ;
    public boolean LIZJ;
    public volatile TopViewSlideType LIZLLL = TopViewSlideType.DEFAULT;

    @Override // X.C1BSG
    public final void LIZ() {
        this.LIZ = null;
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C1BSG
    public final boolean LIZIZ(C1BSD task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!this.LIZJ) {
            this.LIZJ = true;
            this.LIZIZ = SplashAdServices.getSplashAdService().LJJIJ().subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS524S0200000_52(this, task, 20), 18), new AConsumerS139S0100000_52((Function1) AFLambdaS383S0000000_25.get$arr$(395), 18), new Action() { // from class: X.1ILG
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 140), 18));
        }
        if (this.LIZLLL != TopViewSlideType.NO_RESULT) {
            return true;
        }
        return false;
    }
}
