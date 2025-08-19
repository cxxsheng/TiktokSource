package com.aweme.im.platform.host.business.crossplatform;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("enable_im_dynamic_container_update_fix_settings")
/* loaded from: classes.dex */
public final class ImDynamicContainerUpdateFixSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImDynamicContainerUpdateFixSettings$enable$2) new Function0<Boolean>() { // from class: com.aweme.im.platform.host.business.crossplatform.ImDynamicContainerUpdateFixSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            boolean zBooleanValue = true;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_im_dynamic_container_update_fix_settings", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.aw.i.pla.hos.bu.cro1.ImDynamicContainerUpdateFixSettings$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Boolean bool = (Boolean) objCreateFailure;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Lazy lazy = ImDynamicContainerUpdateFixSettings.LIZ;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
