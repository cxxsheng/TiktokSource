package X;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.timonbase.scene.lifecycle.ForegroundState;
import com.bytedance.timonbase.scene.synchronizer.AppForegroundStatusSynchronizer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iNu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244630iNu {
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static final HashMap<Integer, String> LIZ = new HashMap<>();
    public static final LinkedHashSet<InterfaceC1244650iNw> LIZIZ = new LinkedHashSet<>();
    public static final C1244640iNv LJ = new AbstractC1244660iNx() { // from class: X.0iNv
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            HashMap<Integer, String> map = C1244630iNu.LIZ;
            map.remove(Integer.valueOf(activity.hashCode()));
            boolean z = !map.isEmpty();
            if (!z && C1244630iNu.LIZJ != z) {
                C492350JCk.LIZLLL(false);
                Iterator<InterfaceC1244650iNw> it = C1244630iNu.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ();
                }
            }
            boolean z2 = C1244630iNu.LIZ().b;
            if (!z2 && C1244630iNu.LIZLLL != z2) {
                Iterator<InterfaceC1244650iNw> it2 = C1244630iNu.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().onAppBackground();
                }
            }
            C1244630iNu.LIZLLL = z2;
            C1244630iNu.LIZJ = z;
        }

        @Override // X.AbstractC1244660iNx, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            HashMap<Integer, String> map = C1244630iNu.LIZ;
            Integer numValueOf = Integer.valueOf(activity.hashCode());
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "activity::class.java.simpleName");
            map.put(numValueOf, simpleName);
            if (!C1244630iNu.LIZJ) {
                C492350JCk.LIZLLL(true);
                Iterator<InterfaceC1244650iNw> it = C1244630iNu.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
            if (!C1244630iNu.LIZLLL) {
                Iterator<InterfaceC1244650iNw> it2 = C1244630iNu.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().onAppForeground();
                }
            }
            C1244630iNu.LIZJ = true;
            C1244630iNu.LIZLLL = true;
        }

        @Override // X.AbstractC1244660iNx, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            HashMap<Integer, String> map = C1244630iNu.LIZ;
            map.remove(Integer.valueOf(activity.hashCode()));
            boolean z = !map.isEmpty();
            if (!z && C1244630iNu.LIZJ != z) {
                C492350JCk.LIZLLL(false);
                Iterator<InterfaceC1244650iNw> it = C1244630iNu.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ();
                }
            }
            boolean z2 = C1244630iNu.LIZ().b;
            if (!z2 && C1244630iNu.LIZLLL != z2) {
                Iterator<InterfaceC1244650iNw> it2 = C1244630iNu.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().onAppBackground();
                }
            }
            C1244630iNu.LIZLLL = z2;
            C1244630iNu.LIZJ = z;
        }

        @Override // X.AbstractC1244660iNx, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            HashMap<Integer, String> map = C1244630iNu.LIZ;
            Integer numValueOf = Integer.valueOf(activity.hashCode());
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "activity::class.java.simpleName");
            map.put(numValueOf, simpleName);
            if (!C1244630iNu.LIZJ) {
                C492350JCk.LIZLLL(true);
                Iterator<InterfaceC1244650iNw> it = C1244630iNu.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
            if (!C1244630iNu.LIZLLL) {
                Iterator<InterfaceC1244650iNw> it2 = C1244630iNu.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().onAppForeground();
                }
            }
            C1244630iNu.LIZJ = true;
            C1244630iNu.LIZLLL = true;
        }
    };

    public static ForegroundState LIZ() {
        C1244610iNs c1244610iNs = C1244620iNt.LIZ;
        if (c1244610iNs != null && c1244610iNs.LJFF()) {
            ForegroundState foregroundStateLIZ = AppForegroundStatusSynchronizer.LIZ;
            if (foregroundStateLIZ == null) {
                foregroundStateLIZ = C492350JCk.LIZ();
            }
            AppForegroundStatusSynchronizer.LIZ = foregroundStateLIZ;
            return foregroundStateLIZ;
        }
        return C492350JCk.LIZ();
    }

    public static boolean LIZIZ(Long l) {
        ForegroundState foregroundStateLIZ = LIZ();
        if (l == null) {
            if (!foregroundStateLIZ.b) {
                return true;
            }
            return false;
        }
        if (!foregroundStateLIZ.b && System.currentTimeMillis() - foregroundStateLIZ.c >= l.longValue()) {
            return true;
        }
        return false;
    }
}
