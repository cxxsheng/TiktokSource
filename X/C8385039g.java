package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8385039g {
    public static final /* synthetic */ int LIZ = 0;

    public static Class LIZ(String str) {
        Set services;
        SystemClock.elapsedRealtime();
        if (str != null && (services = ServiceManager.get().getServices(IHomeTabConfigExtension.class, str)) != null) {
            Iterator it = services.iterator();
            while (it.hasNext()) {
                Class<? extends C1BN7> clsLIZ = ((IHomeTabConfigExtension) it.next()).LIZ();
                if (C1BUP.class.isAssignableFrom(clsLIZ)) {
                    Intrinsics.checkNotNull(clsLIZ, "null cannot be cast to non-null type java.lang.Class<out com.ss.android.ugc.aweme.api.tab.bottom.BaseBottomHomeTab>");
                    return clsLIZ;
                }
            }
        }
        return null;
    }

    public static Class LIZIZ(String str) {
        Set services;
        SystemClock.elapsedRealtime();
        if (str != null && (services = ServiceManager.get().getServices(IHomeTabConfigExtension.class, str)) != null) {
            Iterator it = services.iterator();
            while (it.hasNext()) {
                Class<? extends C1BN7> clsLIZ = ((IHomeTabConfigExtension) it.next()).LIZ();
                if (C1BQV.class.isAssignableFrom(clsLIZ)) {
                    Intrinsics.checkNotNull(clsLIZ, "null cannot be cast to non-null type java.lang.Class<out com.ss.android.ugc.aweme.api.tab.BaseHomeTab>");
                    return clsLIZ;
                }
            }
        }
        return null;
    }
}
