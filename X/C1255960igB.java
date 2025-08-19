package X;

import android.app.Activity;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.legoimpl.AutoBootOptBaseTask;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0igB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255960igB extends AbstractC1255970igC {
    @Override // X.AbstractC1255970igC
    public final boolean LIZ(Activity activity) {
        IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
        Intrinsics.checkNotNull(activity);
        return iRouteMonitorApiLJJJJLL.LJJIJIIJI(activity);
    }

    @Override // X.AbstractC1255970igC
    public final void LIZIZ(int i) {
        PerfServiceImpl.LIZ().getBootInfo().updateBootType(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1255970igC
    public final void LIZJ(Activity activity, int i, Map<String, Object> map) {
        if (activity instanceof InterfaceC320010CZo) {
            ((InterfaceC320010CZo) activity).onDrawFirstFrame(map);
        }
        if ((i == 1 || i == 5) && !(activity instanceof MainActivity) && !(activity instanceof InterfaceC942810aX6)) {
            if (ABManager.getInstance().getBooleanValue(true, "main_page_task_preload_opt", 31744, false) || ABManager.getInstance().getBooleanValue(true, "main_page_task_preload_precise_opt", 31744, false)) {
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                transaction.add((LegoTask) new AutoBootOptBaseTask());
                transaction.commit();
            }
        }
    }
}
