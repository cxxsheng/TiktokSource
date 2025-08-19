package X;

import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.MultiDeviceResumePortraitDialog;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.MultiDeviceSearchView;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0thL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679520thL {
    public static void LIZIZ(int i, List list) {
        MultiDeviceSearchView multiDeviceSearchView = MultiDeviceResumePortraitDialog.searchView;
        if (multiDeviceSearchView != null) {
            multiDeviceSearchView.LJFF(i, list, MultiDeviceResumePortraitDialog.mIsLive);
        }
    }

    public static void LIZ(MultiDeviceSearchView view, FragmentManager fm, boolean z) {
        MultiDeviceResumePortraitDialog multiDeviceResumePortraitDialog;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fm, "fm");
        try {
            MultiDeviceResumePortraitDialog.mIsLive = z;
            MultiDeviceResumePortraitDialog.searchView = view;
            WeakReference<MultiDeviceResumePortraitDialog> weakReference = MultiDeviceResumePortraitDialog.dialogInst;
            if (weakReference != null && (multiDeviceResumePortraitDialog = weakReference.get()) != null) {
                multiDeviceResumePortraitDialog.dismiss();
            }
            WeakReference<MultiDeviceResumePortraitDialog> weakReference2 = new WeakReference<>(new MultiDeviceResumePortraitDialog());
            MultiDeviceResumePortraitDialog.dialogInst = weakReference2;
            MultiDeviceResumePortraitDialog multiDeviceResumePortraitDialog2 = weakReference2.get();
            if (multiDeviceResumePortraitDialog2 != null) {
                multiDeviceResumePortraitDialog2.setContentView(view);
                multiDeviceResumePortraitDialog2.show(fm, "MultiDeviceResumePortraitDialog");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.mul10.sea.mul57", "s", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
