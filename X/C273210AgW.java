package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0AgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C273210AgW {
    public static final C273200AgV LIZ = new SSettingKey<C273200AgV>() { // from class: X.0Agm
        {
            new C273200AgV();
            new C273200AgV();
        }
    }.getValue();

    public static void LIZ(boolean z) {
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            iHostAction.requestBlockJitCompile(z);
        }
    }
}
