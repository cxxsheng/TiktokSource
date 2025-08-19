package X;

import android.content.Context;
import android.view.View;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V29, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0V29 implements InterfaceC792940Uwr {
    public abstract void LIZLLL(View view);

    public abstract void LJ(View view);

    public abstract void LJFF(View view);

    @Override // X.InterfaceC792940Uwr
    public void LIZIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC792940Uwr
    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        ((Boolean) callScope.getCallResult().value).booleanValue();
        Boolean bool = false;
        if (bool.booleanValue()) {
            bool.booleanValue();
            return;
        }
        C807040VeV c807040VeV = C807040VeV.LIZ;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c807040VeV.getClass();
        if (C807040VeV.LIZLLL(context)) {
            LIZLLL(view);
            return;
        }
        int iLIZIZ = C471180ISz.LIZIZ();
        if (iLIZIZ != 0) {
            if (iLIZIZ != 1) {
                if (iLIZIZ == 2) {
                    LJFF(view);
                    return;
                }
                return;
            }
            LJ(view);
            return;
        }
        LIZLLL(view);
    }
}
