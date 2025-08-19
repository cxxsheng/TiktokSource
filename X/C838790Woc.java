package X;

import Y.AObjectS76S0200000_20;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Woc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838790Woc extends C852090XOa {
    public final AObjectS76S0200000_20 q;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        super.LJJIIZI();
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        if (interfaceC829820Wa9LJJIII != null) {
            interfaceC829820Wa9LJJIII.LJJJLZIJ(this.a.LIZJ, "show_sub_title", this, this.q);
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        long jLongValue;
        long jLongValue2;
        if (this.a.LJ.isEmpty()) {
            return false;
        }
        try {
            Long lLJ = FormatExtensionKtKt.LJ("start_time", this.a.LJ);
            if (lLJ != null) {
                jLongValue = lLJ.longValue();
            } else {
                jLongValue = 0;
            }
            Long lLJ2 = FormatExtensionKtKt.LJ("end_time", this.a.LJ);
            if (lLJ2 != null) {
                jLongValue2 = lLJ2.longValue();
            } else {
                jLongValue2 = 0;
            }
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.bu.act.act59", "canlobenv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canLoadByEnvironment():");
            sb.append(e);
            ALog.e("ActivitySideBarCellComponent", StringBuilderCache.release(sb));
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C838790Woc(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.q = new AObjectS76S0200000_20(this, sContext, 7);
    }
}
