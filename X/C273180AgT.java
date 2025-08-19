package X;

import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0AgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C273180AgT {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ() {
        IHostPerformanceHelper iHostPerformanceHelperLJII;
        C04QB hostService = TTLiveSDKContext.getHostService();
        if (hostService != null && (iHostPerformanceHelperLJII = ((C1486070ofK) hostService).LJII()) != null) {
            iHostPerformanceHelperLJII.openAnimDelay();
        }
    }
}
