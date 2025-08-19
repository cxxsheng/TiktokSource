package X;

import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09CR, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09CR {
    public static final <T extends QViewModel> T LIZ(QUIManager qUIManager, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(qUIManager, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            return (T) new ViewModelProvider(qUIManager.getVmStoreOwner$kiwi_release()).get(clazz);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kiw.ui.qui23", "gvm", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
