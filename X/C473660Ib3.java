package X;

import android.content.Context;
import android.content.res.AssetManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;

/* renamed from: X.0Ib3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C473660Ib3 {
    public volatile WeakReference<AssetManager> LIZ;
    public final LinkedHashSet<Integer> LIZIZ = new LinkedHashSet<>();

    public final void LIZ(Context context, AssetManager assetManager) {
        if (this.LIZ != null && this.LIZ.get() == assetManager) {
            return;
        }
        synchronized (this) {
            if (this.LIZ != null && this.LIZ.get() == assetManager) {
                return;
            }
            this.LIZ = new WeakReference<>(assetManager);
            int iIdentityHashCode = System.identityHashCode(assetManager);
            if (!this.LIZIZ.contains(Integer.valueOf(iIdentityHashCode))) {
                try {
                    ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).doAppBundleSplitInstallAction(context);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.app.i1.dyn38", "ensass", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("DynamicAppAssetsCompat", th);
                }
                this.LIZIZ.add(Integer.valueOf(iIdentityHashCode));
            }
        }
    }
}
