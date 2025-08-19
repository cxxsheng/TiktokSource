package com.bytedance.android.live.room.api.login;

import X.C07LA;
import X.C07LB;
import X.C1802606uz;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;

@ServiceLookup("com.bytedance.android.live.login.LoginGuideService")
/* loaded from: classes34.dex */
public interface ILoginGuideService extends IService {
    public static final C1802606uz Companion = C1802606uz.LIZ;

    /* renamed from: com.bytedance.android.live.room.api.login.ILoginGuideService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static ILoginGuideService ins() {
            ILoginGuideService.Companion.getClass();
            return C1802606uz.LIZ();
        }
    }

    C07LB createAutoLoginGuideLauncher(DataCenter dataCenter);

    boolean intercept(C07LA c07la);
}
