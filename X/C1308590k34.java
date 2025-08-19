package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k34, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308590k34 {
    public static TeenSharedVideoStateVM LIZ(Fragment fragment) {
        ViewModel viewModel = null;
        if (fragment == null) {
            return null;
        }
        try {
            viewModel = new ViewModelProvider(fragment).get((Class<ViewModel>) TeenSharedVideoStateVM.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.q.vie1.tee77", "g", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (TeenSharedVideoStateVM) viewModel;
    }

    public static boolean LIZIZ(TeenSharedVideoStateVM teenSharedVideoStateVM, String aid) {
        C1309880k59 c1309880k59;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (teenSharedVideoStateVM == null || (c1309880k59 = teenSharedVideoStateVM.b) == null || c1309880k59.LIZJ.length() <= 0 || !Intrinsics.areEqual(c1309880k59.LIZJ, aid)) {
            return false;
        }
        return true;
    }
}
