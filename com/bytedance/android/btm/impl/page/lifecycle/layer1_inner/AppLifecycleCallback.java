package com.bytedance.android.btm.impl.page.lifecycle.layer1_inner;

import X.C1F0T;
import X.C20308514Rs;
import X.C2303881Ezv;
import X.InterfaceC2214161BeV;
import android.app.Activity;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.PageWoods;
import com.bytedance.android.btm.impl.page.lifecycle.PauseFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.ActivityResumeOrigin;
import com.bytedance.android.btm.impl.page.model.Flag;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import kotlin.jvm.internal.ALambdaS137S1000000_50;

/* loaded from: classes47.dex */
public final class AppLifecycleCallback implements InterfaceC2214161BeV {
    public static final AppLifecycleCallback LIZ = new AppLifecycleCallback();

    @Override // X.InterfaceC2214161BeV
    public final void LIZ(Activity activity) {
        C1F0T c1f0tLIZ = PageWoods.LIZ(activity);
        if (c1f0tLIZ != null) {
            c1f0tLIZ.g = ActivityResumeOrigin.Background;
            c1f0tLIZ.h.LIZ = Boolean.TRUE;
        }
        ALogger.INSTANCE.btmLayer1("AppLifecycleCallback_onAppForeground", false, new ALambdaS137S1000000_50(activity.getClass().getName(), 11));
    }

    @Override // X.InterfaceC2214161BeV
    public final void LIZIZ(Activity activity) {
        C1F0T c1f0tLIZ;
        ALogger.INSTANCE.btmLayer1("AppLifecycleCallback_onAppBackground", false, new ALambdaS137S1000000_50(activity.getClass().getName(), 10));
        Object objLIZ = C20308514Rs.LIZ();
        if (objLIZ != null) {
            String str = FilterDispatcher.LIZ;
            FilterDispatcher.LIZLLL(objLIZ, PauseFuncOrigin.EnterBackground);
        }
        C2303881Ezv c2303881Ezv = BtmPageLifecycleCallbackV2.LJII;
        if (c2303881Ezv != null) {
            c2303881Ezv.LIZJ = Flag.BACKGROUND;
        }
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZIZ().LJIIIIZZ() != 1 && (c1f0tLIZ = PageWoods.LIZ(activity)) != null) {
            c1f0tLIZ.g = ActivityResumeOrigin.Background;
        }
        if (btmSetting.LIZIZ().LIZIZ().LJIIL() == 1) {
            ProcessRecycleDiskCache.LIZJ();
            String str2 = BtmPageRecorder.LIZ;
            ProcessRecycleDiskCache.LIZIZ(BtmPageRecorder.LJIIIIZZ(activity));
        }
    }
}
