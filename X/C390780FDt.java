package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.contactpicker.ActionButtonState;

/* renamed from: X.0FDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C390780FDt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ActionButtonState.values().length];
        try {
            iArr[ActionButtonState.ENABLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.inv.ren.PublicGroupInviteMemberCellRender$cellButtonProvider$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
