package X;

import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.permission.BroadcastPermissionCheckManager;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mvz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1419520mvz {
    public static long LIZ;
    public static WeakReference<BroadcastPermissionCheckManager> LIZIZ;

    public static void LIZ(Activity activity, LifecycleOwner lifecycleOwner, LiveMode liveMode, String checkScene, C1419490mvw c1419490mvw, InterfaceC1419550mw2 callback) {
        BroadcastPermissionCheckManager broadcastPermissionCheckManager;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(checkScene, "checkScene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZ <= 1000) {
            return;
        }
        WeakReference<BroadcastPermissionCheckManager> weakReference = LIZIZ;
        if (weakReference != null && (broadcastPermissionCheckManager = weakReference.get()) != null) {
            broadcastPermissionCheckManager.LIZIZ();
        }
        LIZ = jCurrentTimeMillis;
        C1419480mvv c1419480mvv = new C1419480mvv();
        if (c1419490mvw != null) {
            c1419480mvv.LIZLLL = c1419490mvw;
        }
        c1419480mvv.LIZIZ = liveMode;
        c1419480mvv.LIZJ = checkScene;
        c1419480mvv.LJFF = activity.hashCode();
        final BroadcastPermissionCheckManager broadcastPermissionCheckManager2 = new BroadcastPermissionCheckManager(activity, lifecycleOwner, c1419480mvv, callback);
        LIZIZ = new WeakReference<>(broadcastPermissionCheckManager2);
        C1419540mw1 c1419540mw1 = C1419540mw1.a;
        int iHashCode = activity.hashCode();
        c1419540mw1.getClass();
        C1419540mw1.c = iHashCode;
        LinkedList<Integer> linkedList = C1419540mw1.b;
        linkedList.clear();
        linkedList.add(Integer.valueOf(iHashCode));
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ(c1419540mw1);
        broadcastPermissionCheckManager2.LIZJ(new InterfaceC1419440mvr() { // from class: X.0mvy
            @Override // X.InterfaceC1419440mvr
            public final void onResult(int i) {
                if (i == 0) {
                    broadcastPermissionCheckManager2.LIZJ(this);
                } else {
                    BroadcastPermissionCheckManager.LIZ(broadcastPermissionCheckManager2, i);
                }
            }
        });
    }
}
