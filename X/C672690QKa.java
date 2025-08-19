package X;

import android.app.Activity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672690QKa {
    public static final ArrayList<WeakReference<Activity>> LIZ = new ArrayList<>();

    public static void LIZIZ() {
        boolean z;
        if (!C635870Oq6.LIZ.getValue().booleanValue()) {
            return;
        }
        ArrayList<WeakReference<Activity>> arrayList = LIZ;
        if (arrayList.size() == 0) {
            return;
        }
        try {
            Iterator<WeakReference<Activity>> it = arrayList.iterator();
            Activity activity = null;
            while (it.hasNext()) {
                Activity activity2 = it.next().get();
                if (activity2 != null && !activity2.isDestroyed()) {
                    if (C672700QKb.LIZIZ().booleanValue()) {
                        ActivityUtil.LIZ.getClass();
                        z = false;
                        if (!Intrinsics.areEqual(ActivityUtil.LIZLLL(), activity2)) {
                            activity2.finish();
                            Lazy lazy = NewStartLiveFragmentConfig.LIZ;
                            if (NewStartLiveFragmentConfig.LIZ(null)) {
                                activity2.overridePendingTransition(0, 0);
                            }
                        } else {
                            activity = activity2;
                            ALogger.d("BroadCastActivityUtil", "BroadCastActivityUtil finish activity:" + activity2 + " = " + z);
                        }
                    } else {
                        activity2.finish();
                    }
                    z = true;
                    ALogger.d("BroadCastActivityUtil", "BroadCastActivityUtil finish activity:" + activity2 + " = " + z);
                }
            }
            ArrayList<WeakReference<Activity>> arrayList2 = LIZ;
            arrayList2.clear();
            if (C672700QKb.LIZIZ().booleanValue() && activity != null) {
                arrayList2.add(new WeakReference<>(activity));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.bro.bro25", "rec14brocasac", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("BroadCastActivityUtil", th);
        }
    }

    public static void LIZ(Activity activity) {
        IHostApp iHostApp;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!C635870Oq6.LIZ.getValue().booleanValue()) {
            return;
        }
        Iterator<WeakReference<Activity>> it = LIZ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().get(), activity)) {
                return;
            }
        }
        LIZ.add(new WeakReference<>(activity));
        if (C672700QKb.LIZIZ().booleanValue() && (iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class)) != null) {
            iHostApp.setStartLivePageSize2Camera(1);
        }
    }
}
