package X;

import Y.AObjectS345S0200000_43;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21177717nQ implements InterfaceC21184517oW {
    public C21181617o3 LIZ;

    @Override // X.InterfaceC21184517oW
    public final boolean LIZJ() {
        return LIZLLL();
    }

    @Override // X.InterfaceC21184517oW
    public final boolean LIZLLL() {
        int iLIZ = C20470214wb.LIZ();
        if (iLIZ == 1 || iLIZ == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21184517oW
    public final void LIZIZ(C21181617o3 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.InterfaceC21184517oW
    public final void LIZ(C21170117mC request) {
        Intrinsics.checkNotNullParameter(request, "request");
        AObjectS345S0200000_43 aObjectS345S0200000_43 = new AObjectS345S0200000_43(this, request, 36);
        TransmitHandler transmitHandler = C783570Uhk.LIZ;
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            aObjectS345S0200000_43.invoke();
        } else {
            C783570Uhk.LIZ(aObjectS345S0200000_43);
        }
    }

    @Override // X.InterfaceC21184517oW
    public final boolean LJII(long j) {
        long jLongValue;
        if (!LIZLLL()) {
            C21223317um.LIZLLL("Incentive/DouyinIncomeExchangeStrategy", "exchange is not possible because feature is disabled");
            return false;
        }
        C21181617o3 c21181617o3 = this.LIZ;
        if (c21181617o3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            c21181617o3 = null;
        }
        Long lLIZIZ = c21181617o3.LIZ.LIZIZ(C21188917pE.LIZ);
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue / PageSessionHandleDelay.DEFAULT >= j) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exchange is not possible because gemstone is not enough: gemstone = ");
        sb.append(jLongValue);
        sb.append(", diamond = ");
        sb.append(j);
        C21223317um.LIZLLL("Incentive/DouyinIncomeExchangeStrategy", StringBuilderCache.release(sb));
        return false;
    }
}
