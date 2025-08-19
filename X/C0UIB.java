package X;

import com.aweme.im.platform.host.business.duoshan.IDuoshanBizAbility;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UIB, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IDuoshanBizAbility.DuoshanViewBgSizeProxy.values().length];
        try {
            iArr[IDuoshanBizAbility.DuoshanViewBgSizeProxy.SMALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.duoshan.DuoshanBizAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
