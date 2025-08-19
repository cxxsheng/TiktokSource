package X;

import Y.ACallableS400S0100000_13;
import Y.ACallableS51S0300000_13;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C570140MHp implements InterfaceC570160MHr {
    public final C0MHC LIZ;
    public final List<AbstractC570130MHo> LIZIZ;

    public void LIZJ() {
    }

    public void LIZLLL() {
        List<AbstractC570130MHo> list = this.LIZIZ;
        this.LIZ.getClass();
        AbstractC570130MHo abstractC570130MHo = (AbstractC570130MHo) ((ArrayList) list).get(0);
        C0MHC c0mhc = this.LIZ;
        c0mhc.getClass();
        c0mhc.getClass();
        abstractC570130MHo.LIZIZ(this.LIZ, null);
    }

    public C570140MHp(C0MHC flowContext) {
        Intrinsics.checkNotNullParameter(flowContext, "flowContext");
        this.LIZ = flowContext;
        this.LIZIZ = new ArrayList();
    }

    public final void LJ(AbstractC570130MHo flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(this, "control");
        flow.LIZ = this;
        ((ArrayList) this.LIZIZ).add(flow);
    }

    @Override // X.InterfaceC570160MHr
    public final void LIZIZ(AbstractC570130MHo currentStep, Object obj) {
        String string;
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentStep.LIZ().getValue());
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        sb.append(string);
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease == null) {
            strRelease = "";
        }
        IMLog2.LIZJ(iMModuleTag, strRelease);
    }

    @Override // X.InterfaceC570160MHr
    public final AbstractC570130MHo LIZ(AbstractC570130MHo currentStep, Object obj) {
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        int iIndexOf = ((ArrayList) this.LIZIZ).indexOf(currentStep) + 1;
        if (iIndexOf > ((ArrayList) this.LIZIZ).size() - 1) {
            IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("flows end, last step finish, ");
            sb.append(currentStep.LIZ());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                LIZJ();
                return null;
            }
            Task.call(new ACallableS400S0100000_13(this, 26), Task.UI_THREAD_EXECUTOR);
            return null;
        }
        AbstractC570130MHo abstractC570130MHo = (AbstractC570130MHo) ((ArrayList) this.LIZIZ).get(iIndexOf);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            abstractC570130MHo.LIZIZ(this.LIZ, obj);
            return abstractC570130MHo;
        }
        Task.call(new ACallableS51S0300000_13(abstractC570130MHo, this, obj, 2), Task.UI_THREAD_EXECUTOR);
        return abstractC570130MHo;
    }
}
