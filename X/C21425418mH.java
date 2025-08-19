package X;

import android.app.Application;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import com.bytedance.common.utility.NetworkUtils;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.18mH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21425418mH {
    public final C21425618mJ LIZ = new Object() { // from class: X.18mJ
    };
    public final C21425718mK LIZIZ = new Object() { // from class: X.18mK
    };

    public final boolean LIZ() {
        Application application;
        IBaseHostApp iBaseHostApp = (IBaseHostApp) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostApp.class));
        if (iBaseHostApp != null && (application = iBaseHostApp.application()) != null) {
            return NetworkUtils.isNetworkAvailable(application);
        }
        return false;
    }
}
