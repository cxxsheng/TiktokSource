package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import java.util.HashMap;

/* renamed from: X.15GL, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15GL implements IPushPermissionRequestCallback {
    public final /* synthetic */ IPushPermissionGuideData LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ HashMap<String, Object> LIZLLL;
    public final /* synthetic */ IPushPermissionRequestCallback LJ;

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
    public final void onPermissionDenied() {
        CrashlyticsWrapper.log("Push-PermissionDialog", "onPermissionDenied");
        IPushPermissionRequestCallback iPushPermissionRequestCallback = this.LJ;
        if (iPushPermissionRequestCallback != null) {
            iPushPermissionRequestCallback.onPermissionDenied();
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
    public final void onPermissionGranted() {
        CrashlyticsWrapper.log("Push-PermissionDialog", "onPermissionGranted");
        C15GE.LIZ(this.LIZ.getEnterFrom(), this.LIZIZ, "open", this.LIZJ, this.LIZLLL);
        IPushPermissionRequestCallback iPushPermissionRequestCallback = this.LJ;
        if (iPushPermissionRequestCallback != null) {
            iPushPermissionRequestCallback.onPermissionGranted();
        }
    }

    public C15GL(IPushPermissionGuideData iPushPermissionGuideData, String str, String str2, HashMap<String, Object> map, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        this.LIZ = iPushPermissionGuideData;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = map;
        this.LJ = iPushPermissionRequestCallback;
    }
}
