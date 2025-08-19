package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qnd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568100qnd extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "control_alpha_video";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Fragment fragmentLIZLLL;
        C1568270qnu c1568270qnu;
        C1673830tYA<C959980ayn> c1673830tYA;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            String strOptString = params.optString("name");
            int iOptInt = params.optInt("state");
            Intrinsics.checkNotNull(strOptString);
            C959980ayn c959980ayn = new C959980ayn(strOptString, iOptInt);
            C1567810qnA c1567810qnA = this.LIZ;
            if (c1567810qnA != null && (fragmentLIZLLL = c1567810qnA.LIZLLL()) != null) {
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true);
                if (viewModelProviderLIZ != null && (c1568270qnu = (C1568270qnu) viewModelProviderLIZ.get(C1568270qnu.class)) != null && (c1673830tYA = c1568270qnu.d) != null) {
                    c1673830tYA.postValue(c959980ayn);
                }
                iReturn.onSuccess(null);
                return;
            }
            iReturn.onFailed(0, "data is null");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.bri.lok14", "h", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
