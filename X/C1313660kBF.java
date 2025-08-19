package X;

import Y.AConsumerS115S0100000_28;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.api.ParentalPlatformApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS43S2100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kBF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313660kBF {
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public InterfaceC1313670kBG LIZIZ;

    public final void LIZ(long j, String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f111e10);
        this.LIZ.add(ParentalPlatformApi.LIZ(j, password).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS43S2100000_28(C817760Vvn.LJFF(R.string.__res_0x7f111e11), this, strLJFF, 0), 30), new AConsumerS115S0100000_28((Function1) new ALambdaS153S1100000_28(strLJFF, this, 3), 30)));
    }
}
