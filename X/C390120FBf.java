package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePanelService;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;

@ABKey("common_subscribe_framework_switch_ab_key")
/* renamed from: X.0FBf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390120FBf {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.013r
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "common_subscribe_framework_switch_ab_key", 31744, false));
        }
    });

    public static boolean LIZ() {
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.km.touch_infra.commonsubscibe.pla.ab.CommonSubscribeKmpEntryCtrlAB", "environmentEnable", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribeService.class)) == null) {
            return false;
        }
        if (C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePanelService.class)) == null) {
            return false;
        }
        return true;
    }
}
