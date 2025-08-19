package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialRequestViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K54, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K54 {
    public static IMFacialRequestViewModel LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        try {
            return (IMFacialRequestViewModel) new ViewModelProvider(fragment).get(IMFacialRequestViewModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.spr.fac6.ne.imf7", "g", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
