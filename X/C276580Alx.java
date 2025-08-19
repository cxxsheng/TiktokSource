package X;

import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Alx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276580Alx implements InterfaceC282230Av4 {
    public final String a;

    public C276580Alx(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.a = label;
    }

    @Override // X.InterfaceC282230Av4
    public final boolean onLevelChange(int i) {
        Boolean boolOnLevelChange;
        IHostPerformanceHelper iHostPerformanceHelperLJII = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJII();
        if (iHostPerformanceHelperLJII != null && (boolOnLevelChange = iHostPerformanceHelperLJII.onLevelChange(this.a, i)) != null) {
            return boolOnLevelChange.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC282200Av1
    public final void onPropertyChange(Map<String, ? extends Object> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        IHostPerformanceHelper iHostPerformanceHelperLJII = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJII();
        if (iHostPerformanceHelperLJII != null) {
            iHostPerformanceHelperLJII.setProperty(this.a, property);
        }
    }
}
