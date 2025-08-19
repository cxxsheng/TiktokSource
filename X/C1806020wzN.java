package X;

import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1806020wzN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BdpShareCallback.ProcessResult.values().length];
        LIZ = iArr;
        try {
            iArr[BdpShareCallback.ProcessResult.CUT_TEMPLATE_PROCESS_FAIL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.ApiShareMessageDirectlyNewCtrl$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
