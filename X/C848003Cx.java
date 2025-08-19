package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;

/* renamed from: X.03Cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C848003Cx extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    public final void Yk1() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            this.a.postValue(Boolean.TRUE);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
