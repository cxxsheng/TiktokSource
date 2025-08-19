package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAllowanceService;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0fRK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131430fRK extends AbstractC1131600fRb implements InterfaceC1131620fRd {
    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        throw null;
    }

    public final InterfaceC1131660fRh LLIFFJFJJ() {
        return (InterfaceC1131660fRh) this.a.LJJ(InterfaceC1131660fRh.class);
    }

    @Override // X.InterfaceC1131620fRd
    public final void LJZI() {
        ALog.i("ShoppingTabCapsuleComponent", "hideCapsuleWithAnimation");
        if (LLIFFJFJJ() == null) {
            List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1131660fRh.class);
            if (listLLJZIJLIL != null) {
                Iterator it = listLLJZIJLIL.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1131660fRh) it.next()).LLLLIILL(null, false);
                }
                return;
            }
            return;
        }
        InterfaceC1131660fRh interfaceC1131660fRhLLIFFJFJJ = LLIFFJFJJ();
        if (interfaceC1131660fRhLLIFFJFJJ != null) {
            interfaceC1131660fRhLLIFFJFJJ.LLLLIILL(new ALambdaS550S0200000_25(this, (C1131430fRK) null, (Function0<Unit>) 91), true);
        }
    }

    public static boolean LJJLJ() {
        InterfaceC1129490fOC interfaceC1129490fOCLJ;
        IShoppingAllowanceService iShoppingAllowanceService;
        InterfaceC1131680fRj interfaceC1131680fRj = (InterfaceC1131680fRj) C1128930fNI.LIZ(InterfaceC1131680fRj.class);
        if ((interfaceC1131680fRj == null || !interfaceC1131680fRj.LLZLI()) && (((interfaceC1129490fOCLJ = PendantFactoryImpl.LJII().LJ()) == null || !interfaceC1129490fOCLJ.LJJLJ()) && (iShoppingAllowanceService = (IShoppingAllowanceService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IShoppingAllowanceService.class))) != null)) {
            iShoppingAllowanceService.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowCapsule ");
        sb.append(false);
        ALog.i("ShoppingTabCapsuleComponent", StringBuilderCache.release(sb));
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1131430fRK(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
    }

    @Override // X.InterfaceC1131620fRd
    public final void LJJLIIIJL(boolean z, C1131540fRV c1131540fRV) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshCapsuleData ");
        sb.append(c1131540fRV);
        ALog.i("ShoppingTabCapsuleComponent", StringBuilderCache.release(sb));
        if (c1131540fRV != null) {
            LJJLJ();
        }
        LJZI();
    }
}
