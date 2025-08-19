package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0F9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C389620F9h {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommonSubscribeManager.ServiceEnableReason.values().length];
        try {
            iArr[CommonSubscribeManager.ServiceEnableReason.MISS_EXP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.km.touch_infra.commonsubscibe.business_layer.im.paneltask.CommonSubscribePanelTaskManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonSubscribeManager.ServiceEnableReason.TEEN_MODE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.km.touch_infra.commonsubscibe.business_layer.im.paneltask.CommonSubscribePanelTaskManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonSubscribeManager.ServiceEnableReason.GUEST_MODE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.km.touch_infra.commonsubscibe.business_layer.im.paneltask.CommonSubscribePanelTaskManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonSubscribeManager.ServiceEnableReason.NOT_LOGIN.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.km.touch_infra.commonsubscibe.business_layer.im.paneltask.CommonSubscribePanelTaskManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
