package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.mangguo.answer.IMFacialPicDownloadViewModel2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K55, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K55 {
    public static IMFacialPicDownloadViewModel2 LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        try {
            return (IMFacialPicDownloadViewModel2) new ViewModelProvider(fragment).get(IMFacialPicDownloadViewModel2.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.man3.ans.imf4", "g", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
