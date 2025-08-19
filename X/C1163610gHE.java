package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0gHE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163610gHE extends ViewModel {
    public static final String b;
    public final NextLiveData<C886340Yj7<TypeWords>> a = new NextLiveData<>();

    public C1163610gHE() {
        new NextLiveData();
        C2201991Azy.LJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "10005";
        }
        b = (String) callScope.getCallResult().value;
    }
}
