package X;

import android.os.BaseBundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.compliance.api.trigger.AntiAddictionTimeManagerDialogTrigger;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.DayTimeManagerDialogFragment;
import com.ss.android.ugc.aweme.main.IMainActivity;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kP6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322250kP6 extends AbstractC19823812aX<DialogFragment> {
    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
            boolean zLIZJ = FastTimeManagerRemindHelper.LIZJ(10);
            C1322230kP4 c1322230kP4 = DayTimeManagerDialogFragment.Companion;
            String str = getStateWrapper().LIZIZ;
            c1322230kP4.getClass();
            return C1322230kP4.LIZJ(supportFragmentManager, str, zLIZJ);
        }
        return null;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AntiAddictionTimeManagerDialogTrigger antiAddictionTimeManagerDialogTrigger = AntiAddictionTimeManagerDialogTrigger.LIZ;
        antiAddictionTimeManagerDialogTrigger.getClass();
        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(antiAddictionTimeManagerDialogTrigger));
        int i = -1;
        if (baseBundle != null) {
            i = baseBundle.getInt("TIME_MANAGER_DIALOG_TAG", -1);
        }
        if (i != 2000) {
            return false;
        }
        Lazy lazy = FastTimeManagerRemindHelper.LIZ;
        if (FastTimeManagerRemindHelper.LJII() || !(AppMonitor.INSTANCE.getCurrentActivity() instanceof IMainActivity)) {
            return false;
        }
        return true;
    }
}
