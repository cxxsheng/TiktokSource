package X;

import Y.ACListenerS57S0100000_20;
import Y.ACallableS407S0100000_20;
import Y.AContinuationS669S0100000_20;
import Y.AObjectS76S0200000_20;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pad_impl.sidebar.controller.PadSideBarController;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC829290WYi<T> extends BaseSideBarCellComponent {
    public InterfaceC828980WXd<T> p;
    public T q;
    public final AObjectS76S0200000_20 r;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJZLJL() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
    }

    public abstract T LJJJJL();

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void onDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        if (interfaceC829820Wa9LJJIII != null) {
            interfaceC829820Wa9LJJIII.LJJJLZIJ(this.a.LIZJ, "show_dot_tip", this, this.r);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        Task.callInBackground(new ACallableS407S0100000_20(this, 40)).continueWith(new AContinuationS669S0100000_20(this, 11), Task.UI_THREAD_EXECUTOR);
        InterfaceC828980WXd<T> interfaceC828980WXd = this.p;
        if (interfaceC828980WXd != null) {
            interfaceC828980WXd.setClickListener(new ACListenerS57S0100000_20(this, 209));
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        long jLongValue;
        long jLongValue2;
        if (this.a.LJ.isEmpty()) {
            return false;
        }
        try {
            Long lLIZIZ = C944340aZZ.LIZIZ("start_time", this.a.LJ);
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            Long lLIZIZ2 = C944340aZZ.LIZIZ("end_time", this.a.LJ);
            if (lLIZIZ2 != null) {
                jLongValue2 = lLIZIZ2.longValue();
            } else {
                jLongValue2 = 0;
            }
            Lazy lazy = PadSideBarController.LIZ;
            long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
            if (serverTime <= 0) {
                TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
            }
            if (jLongValue > 0) {
                if (jLongValue2 <= 0 || jLongValue > serverTime || serverTime >= jLongValue2) {
                    return false;
                }
            } else {
                if (jLongValue != 0) {
                    return false;
                }
                if (jLongValue2 > 0) {
                    if (serverTime >= jLongValue2) {
                        return false;
                    }
                } else if (jLongValue2 != 0) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.si.com3.ce.ba.bas210", "canlobenv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canLoadByEnvironment():");
            sb.append(e);
            ALog.e("BasePadTipsCellComponent", StringBuilderCache.release(sb));
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC829290WYi(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.r = new AObjectS76S0200000_20(this, sContext, 11);
    }
}
