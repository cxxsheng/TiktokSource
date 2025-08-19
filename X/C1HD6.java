package X;

import android.app.Activity;
import android.app.Dialog;
import com.bytedance.bdp.appbase.base.log.BdpLogger;

/* renamed from: X.1HD6, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HD6 {
    public final Activity LIZ;
    public Dialog LIZIZ;
    public boolean LIZJ;

    public final boolean LIZ() {
        Activity activity = this.LIZ;
        if (activity == null) {
            BdpLogger.e("PopupManager", "checkActivityValid - mActivity is null");
            return false;
        }
        if (!activity.isFinishing()) {
            return true;
        }
        BdpLogger.e("PopupManager", "checkActivityValid - mActivity is finishing");
        return false;
    }

    public C1HD6(Activity activity) {
        BdpLogger.d("PopupManager", "PopupManager constructor");
        this.LIZ = activity;
    }
}
