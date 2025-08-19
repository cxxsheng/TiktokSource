package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum;

/* renamed from: X.15rp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public /* synthetic */ class C20695415rp {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DIAweTypeEnum.values().length];
        try {
            iArr[DIAweTypeEnum.DI_FAMILIAR_KTV.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inv.uti.FamiliarInviteShareHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
