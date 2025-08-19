package X;

import android.content.ComponentCallbacks2;
import com.bytedance.ies.ugc.appcontext.AppMonitor;

/* renamed from: X.0WbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830540WbJ {
    public static final boolean LIZ() {
        InterfaceC830550WbK interfaceC830550WbK;
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof InterfaceC830550WbK) && (interfaceC830550WbK = (InterfaceC830550WbK) currentActivity) != null) {
            return interfaceC830550WbK.LIZ();
        }
        return false;
    }
}
