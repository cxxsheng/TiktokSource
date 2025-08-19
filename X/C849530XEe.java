package X;

import Y.ACallableS407S0100000_20;
import Y.AContinuationS669S0100000_20;
import Y.AObjectS158S0100000_20;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pad_impl.sidebar.tips.manager.SideBarDotTimeManager;
import com.ss.android.ugc.aweme.pad_impl.sidebar.tips.manager.SideBarTitleTimeManager;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849530XEe extends BaseSideBarEntranceComponent {
    public SideBarTitleTimeManager f;
    public SideBarDotTimeManager g;
    public C849540XEf h;
    public final CompositeDisposable i;
    public final AObjectS158S0100000_20 j;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIZILJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILL() {
        this.i.dispose();
        SideBarTitleTimeManager sideBarTitleTimeManager = this.f;
        if (sideBarTitleTimeManager != null) {
            sideBarTitleTimeManager.LIZ();
        }
        SideBarDotTimeManager sideBarDotTimeManager = this.g;
        if (sideBarDotTimeManager != null) {
            sideBarDotTimeManager.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILJJIL() {
        Task.callInBackground(new ACallableS407S0100000_20(this, 22)).continueWith(new AContinuationS669S0100000_20(this, 5), Task.UI_THREAD_EXECUTOR);
        InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL = LIZLLL();
        if (interfaceC829820Wa9LIZLLL != null) {
            interfaceC829820Wa9LIZLLL.LJJJLZIJ(this.a.LIZIZ, "show_outer_dot", this, this.j);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final boolean LIZIZ() {
        long jLongValue;
        long jLongValue2;
        if (this.a.LIZLLL.isEmpty()) {
            return false;
        }
        try {
            Long lLIZIZ = C944340aZZ.LIZIZ("start_time", this.a.LIZLLL);
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            Long lLIZIZ2 = C944340aZZ.LIZIZ("end_time", this.a.LIZLLL);
            if (lLIZIZ2 != null) {
                jLongValue2 = lLIZIZ2.longValue();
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.si.com3.ent53.pad33", "canlobenv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canLoadByEnvironment():");
            sb.append(e);
            ALog.e("DefaultSideBarEntryComponent", StringBuilderCache.release(sb));
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C849530XEe(C849520XEd context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new CompositeDisposable();
        this.j = new AObjectS158S0100000_20(this, 71);
    }
}
