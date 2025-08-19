package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import java.util.HashMap;

/* renamed from: X.15GM, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15GM implements IPushPermissionRequestCallback {
    public final /* synthetic */ IPushPermissionRequestCallback LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ HashMap<String, Object> LIZJ;

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
    public final void onPermissionDenied() {
        CrashlyticsWrapper.log("Push-PermissionDialog", "onPermissionDenied");
        IPushPermissionRequestCallback iPushPermissionRequestCallback = this.LIZ;
        if (iPushPermissionRequestCallback != null) {
            iPushPermissionRequestCallback.onPermissionDenied();
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
    public final void onPermissionGranted() {
        CrashlyticsWrapper.log("Push-PermissionDialog", "onPermissionGranted");
        IPushPermissionRequestCallback iPushPermissionRequestCallback = this.LIZ;
        if (iPushPermissionRequestCallback != null) {
            iPushPermissionRequestCallback.onPermissionGranted();
        }
        C15GE.LIZ(this.LIZIZ, "direct", "open", "default", this.LIZJ);
    }

    public C15GM(IPushPermissionRequestCallback iPushPermissionRequestCallback, String str, HashMap<String, Object> map) {
        this.LIZ = iPushPermissionRequestCallback;
        this.LIZIZ = str;
        this.LIZJ = map;
    }
}
