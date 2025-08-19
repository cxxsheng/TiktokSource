package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPermissionPerfOptExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.WeakHashMap;
import t.TimonTransmit;

/* renamed from: X.0gfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178600gfP {
    public static final C1178600gfP LIZ = new C1178600gfP();
    public static final WeakHashMap<FragmentActivity, Boolean> LIZIZ = new WeakHashMap<>();
    public static volatile Boolean LIZJ;
    public static volatile Boolean LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(boolean r3) {
        /*
            com.bytedance.timon.permission_keeper.scene_store.SceneStore r2 = com.bytedance.timon.permission_keeper.scene_store.SceneStore.LIZIZ
            java.lang.String r1 = "scene_main"
            java.lang.String r0 = "android.permission.READ_CONTACTS"
            int r0 = r2.LIZ(r1, r0)
            if (r0 != 0) goto L28
            java.lang.Boolean r0 = X.C1178600gfP.LIZLLL
            if (r0 == 0) goto L1d
            r0.booleanValue()
            if (r3 == 0) goto L1d
            boolean r0 = r0.booleanValue()
        L19:
            if (r0 == 0) goto L28
            r0 = 1
            return r0
        L1d:
            X.10fH r0 = X.C19343610fH.LIZIZ
            X.0W3K r0 = r0.LIZIZ()
            boolean r0 = r0.LIZ()
            goto L19
        L28:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1178600gfP.LIZ(boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(boolean r3) {
        /*
            com.bytedance.timon.permission_keeper.scene_store.SceneStore r2 = com.bytedance.timon.permission_keeper.scene_store.SceneStore.LIZIZ
            java.lang.String r1 = "scene_main"
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            int r2 = r2.LIZ(r1, r0)
            com.ss.android.ugc.aweme.location.SimpleLocationHelper$Companion r1 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.Companion
            boolean r0 = r1.isLocationServiceEnabled()
            if (r0 == 0) goto L2a
            if (r2 != 0) goto L2a
            java.lang.Boolean r0 = X.C1178600gfP.LIZJ
            if (r0 == 0) goto L25
            r0.booleanValue()
            if (r3 == 0) goto L25
            boolean r0 = r0.booleanValue()
        L21:
            if (r0 == 0) goto L2a
            r0 = 1
            return r0
        L25:
            boolean r0 = r1.isLocationEnabled()
            goto L21
        L2a:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1178600gfP.LIZIZ(boolean):boolean");
    }

    public final boolean LIZJ(final Context context) {
        if (!((Boolean) SearchPermissionPerfOptExperiment.LIZ.getValue()).booleanValue()) {
            CachalotALog.LJ("LocationPermissionPerfOpt", "subscribe failed, experiment is disabled");
            return false;
        }
        if (!(context instanceof FragmentActivity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribe failed, context is not FragmentActivity, ");
            sb.append(context);
            CachalotALog.LJ("LocationPermissionPerfOpt", StringBuilderCache.release(sb));
            return false;
        }
        WeakHashMap<FragmentActivity, Boolean> weakHashMap = LIZIZ;
        if (weakHashMap.get(context) == null) {
            synchronized (this) {
                if (weakHashMap.get(context) == null) {
                    weakHashMap.put(context, Boolean.TRUE);
                    TimonTransmit.android_app_Activity_runOnUiThread((FragmentActivity) context, new Runnable() { // from class: X.0gV4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FragmentActivity fragmentActivity = (FragmentActivity) context;
                            if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                                fragmentActivity.getLifecycle().addObserver(new C1172180gV3(fragmentActivity));
                            } else {
                                C1178600gfP.LIZIZ.remove(fragmentActivity);
                            }
                        }
                    });
                }
            }
            return true;
        }
        return true;
    }
}
