package X;

import com.airbnb.lottie.LottieListener;
import com.bytedance.ies.ugc.aweme.evil.view.ExtKt;
import com.bytedance.ies.ugc.aweme.evil.view.TempoLottieView;
import kotlin.jvm.internal.ALambdaS868S0100000_37;

/* renamed from: X.0yl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874060yl7<T> implements LottieListener<Throwable> {
    public final /* synthetic */ TempoLottieView LIZ;

    public C1874060yl7(TempoLottieView tempoLottieView) {
        this.LIZ = tempoLottieView;
    }

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Throwable th) {
        ExtKt.LIZ(this.LIZ, new ALambdaS868S0100000_37(this, 131));
    }
}
