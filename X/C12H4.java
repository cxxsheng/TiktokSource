package X;

import android.app.Activity;
import android.app.NotificationManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ug.expore.LowMauUserOptServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.TryExitAppTrigger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.main.BaseMainHelper;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.update.UpdateHelper;

/* renamed from: X.12H4, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12H4 extends BaseMainHelper {
    public boolean LJ;

    @Override // com.ss.android.ugc.aweme.main.BaseMainHelper
    public final void LIZIZ() {
        try {
            LIZJ();
            Activity activity = this.LIZ;
            if (activity != null) {
                activity.finish();
            }
            this.LIZ = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.mai25", "qui2andfin1ac", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.main.BaseMainHelper
    public final void LIZJ() {
        super.LIZJ();
        BusinessComponentServiceUtils.getMainHelperService().getClass();
        UpdateHelper.LJIIIIZZ();
        UpdateHelper updateHelper = UpdateHelper.LJJJ;
        synchronized (updateHelper.LJJIJIL) {
            C120K c120k = updateHelper.LJJIJLIJ;
            if (c120k != null) {
                c120k.u = true;
            }
            C120P c120p = updateHelper.LJJIJL;
            if (c120p != null) {
                c120p.w = true;
                c120p.x.LIZJ = true;
            }
            NotificationManager notificationManager = updateHelper.LIZIZ;
            if (notificationManager != null) {
                notificationManager.cancel(R.id.ywt);
                updateHelper.LIZIZ.cancel(R.id.ywr);
            }
        }
    }

    public final void LIZLLL() {
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new BaseMainHelper.ClearCacheTask(0));
        taskTransaction.commit();
        try {
            this.LIZIZ.cancel(R.id.se3);
            this.LIZIZ.cancel(R.id.se2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.mai25", "oappst", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ() {
        LifecycleOwner lifecycleOwner;
        if (C12V0.LIZIZ.canRunInstallApkTrigger()) {
            TryExitAppTrigger tryExitAppTrigger = TryExitAppTrigger.LIZ;
            tryExitAppTrigger.getClass();
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) currentActivity) != null) {
                PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, currentActivity, lifecycleOwner), tryExitAppTrigger);
                return;
            }
            return;
        }
        LowMauUserOptServiceImpl.LJIIIIZZ().LIZIZ(this.LIZ, this);
    }

    public C12H4(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        LowMauUserOptServiceImpl.LJIIIIZZ().LJFF();
    }
}
