package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nUM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1440830nUM {
    public static WeakReference<Fragment> LIZ;

    public static boolean LIZJ() {
        if (((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).usingVideoRecordFragment() || C1421080myV.LIZ.getValue().intValue() > 1) {
            return true;
        }
        return false;
    }

    public static ViewModel LIZIZ(Fragment fragment, FragmentActivity activity, Class clazz) {
        ViewModel viewModel;
        WeakReference<Fragment> weakReference;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((fragment == null && ((weakReference = LIZ) == null || (fragment = weakReference.get()) == null)) || (viewModel = ViewModelProviders.of(fragment).get((Class<ViewModel>) clazz)) == null) {
            return ViewModelProviders.of(activity).get(clazz);
        }
        return viewModel;
    }

    public static PreviewDataContext LIZ(Fragment fragment, FragmentActivity fragmentActivity, Class clazz) {
        PreviewDataContext previewDataContext;
        PreviewDataContext previewDataContext2;
        WeakReference<Fragment> weakReference;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!PreviewDataContext.class.isAssignableFrom(clazz)) {
            ALogger.e("LiveBroadcastPreviewOptUtils", "try to getDataContext which is not PreviewDataContext");
            Object first = C183P.LIZ(new ALambdaS861S0100000_30(clazz, 238)).getFirst();
            Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
            return (PreviewDataContext) first;
        }
        PreviewDataContext.c.getClass();
        PreviewDataContext previewDataContextLIZ = C302980BnR.LIZ(clazz);
        if (previewDataContextLIZ != null) {
            return previewDataContextLIZ;
        }
        if ((fragment != null || ((weakReference = LIZ) != null && (fragment = weakReference.get()) != null)) && (previewDataContext = (PreviewDataContext) C183P.LIZIZ(fragment, null).LIZ(clazz)) != null) {
            previewDataContext.share();
            return previewDataContext;
        }
        if (fragmentActivity != null && (previewDataContext2 = (PreviewDataContext) C183P.LIZJ(fragmentActivity, null).LIZ(clazz)) != null) {
            previewDataContext2.share();
            return previewDataContext2;
        }
        Object first2 = C183P.LIZ(new ALambdaS861S0100000_30(clazz, 239)).getFirst();
        Intrinsics.checkNotNullExpressionValue(first2, "<get-first>(...)");
        return (PreviewDataContext) first2;
    }
}
