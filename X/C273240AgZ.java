package X;

import android.app.Activity;
import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0AgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C273240AgZ {
    public static final C273230AgY LIZ = new SSettingKey<C273230AgY>() { // from class: X.0Ago
        {
            new C273230AgY();
            new C273230AgY();
        }
    }.getValue();

    @JvmStatic
    public static final void LIZ(int i, Activity activity) {
        C04QB hostService;
        IHostPerformanceHelper iHostPerformanceHelperLJII;
        if (LIZ.LIZ && i >= 0 && activity != null && (hostService = TTLiveSDKContext.getHostService()) != null && (iHostPerformanceHelperLJII = ((C1486070ofK) hostService).LJII()) != null) {
            iHostPerformanceHelperLJII.dropFrameByKita(i, activity);
        }
    }
}
