package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimConvergeService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.io.File;
import org.json.JSONException;

/* renamed from: X.13aQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20077913aQ {
    public static final Object LIZ = new Object();
    public static volatile C20075313a0 LIZIZ = null;

    public static ISimConvergeService LIZ() {
        if (LIZIZ == null) {
            synchronized (LIZ) {
                if (LIZIZ == null) {
                    String path = C1785190wRm.LIZJ(C20059413Tx.LIZ).getPath();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(path);
                    sb.append("/data_middleware_v3/tracking/");
                    String strRelease = StringBuilderCache.release(sb);
                    File file = new File(strRelease);
                    if (!file.exists() && !file.mkdirs()) {
                        strRelease = null;
                    }
                    LIZIZ = C20075313a0.LIZLLL(strRelease);
                    C20059413Tx.LIZ.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.13ac
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityResumed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity activity) {
                            C20059413Tx.LJI().execute(new Runnable() { // from class: X.13aI
                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    C20075313a0 c20075313a0 = (C20075313a0) C20077913aQ.LIZ();
                                    for (String str : c20075313a0.LJ.keySet()) {
                                        if (!TextUtils.isEmpty(str)) {
                                            c20075313a0.LIZIZ.addLast(str);
                                        }
                                    }
                                    C20075113Zy.LIZLLL(true);
                                }
                            });
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity activity) {
                            if (!PlayerSettingCenter.INSTANCE.getEnableSaveWhenActivityStopped()) {
                                C20059413Tx.LJI().execute(new RunnableC20075213Zz());
                            }
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity activity) {
                            if (PlayerSettingCenter.INSTANCE.getEnableSaveWhenActivityStopped()) {
                                C20059413Tx.LJI().execute(new RunnableC20075213Zz());
                            }
                        }
                    });
                }
            }
        }
        return LIZIZ;
    }
}
