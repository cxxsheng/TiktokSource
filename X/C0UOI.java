package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.PwdState;

/* renamed from: X.0UOI, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UOI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PwdState.values().length];
        try {
            iArr[PwdState.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.di.op.GroupInvitePasswordBottomSheetV2Opt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PwdState.FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.gr.im.bu.dis6.di.op.GroupInvitePasswordBottomSheetV2Opt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
