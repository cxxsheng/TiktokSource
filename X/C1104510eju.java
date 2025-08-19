package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104510eju extends AbstractC1103060ehZ {
    public final C1104520ejv LIZLLL;
    public final InterfaceC1103090ehc LJ;
    public volatile boolean LJFF;
    public final String LJI;

    @Override // X.AbstractC1103060ehZ
    public final String LIZLLL() {
        return this.LJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, java.lang.Boolean] */
    public final void LJ() {
        boolean z;
        boolean z2;
        Boolean boolValueOf;
        boolean z3 = true;
        if (TeenModeServiceProxy.INSTANCE.isTeenModeON() == this.LIZLLL.LJ()) {
            z = true;
        } else {
            z = false;
        }
        this.LJFF = z;
        InterfaceC1103090ehc interfaceC1103090ehc = this.LJ;
        boolean z4 = this.LJFF;
        if (ComplianceServiceProvider.businessService().isGuestMode() == this.LIZLLL.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJFF = interfaceC1103090ehc.LIZ(z4, z2);
        if (this.LIZLLL.LIZIZ() != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            this.LJFF = this.LJ.LIZ(this.LJFF, Intrinsics.areEqual(Boolean.valueOf(((Boolean) callScope.getCallResult().value).booleanValue()), this.LIZLLL.LIZIZ()));
        }
        this.LIZLLL.getClass();
        InterfaceC1103090ehc interfaceC1103090ehc2 = this.LJ;
        boolean z5 = this.LJFF;
        if (AppContextManager.INSTANCE.isDouyinOS() != this.LIZLLL.LIZJ()) {
            z3 = false;
        }
        this.LJFF = interfaceC1103090ehc2.LIZ(z5, z3);
        if (this.LIZLLL.LIZLLL() != null) {
            InterfaceC1103090ehc interfaceC1103090ehc3 = this.LJ;
            boolean z6 = this.LJFF;
            IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
            if (iPadCommonServiceLIZJ != null) {
                boolValueOf = Boolean.valueOf(iPadCommonServiceLIZJ.isPad());
            } else {
                boolValueOf = null;
            }
            this.LJFF = interfaceC1103090ehc3.LIZ(z6, Intrinsics.areEqual(boolValueOf, this.LIZLLL.LIZLLL()));
        }
        LIZIZ(Boolean.valueOf(this.LJFF));
    }

    @Override // X.C1101930efk
    public final void LIZ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LJ();
        super.LIZ(observer);
    }

    public C1104510eju(C1104520ejv mHostInfoRule, InterfaceC1103090ehc ruleOperator) {
        Intrinsics.checkNotNullParameter(mHostInfoRule, "mHostInfoRule");
        Intrinsics.checkNotNullParameter(ruleOperator, "ruleOperator");
        this.LIZLLL = mHostInfoRule;
        this.LJ = ruleOperator;
        LJ();
        this.LJI = "HostInfoRule";
    }
}
