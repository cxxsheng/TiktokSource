package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.exp.ImCopyShareMergeABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_share_merge_refactor_copy")
/* renamed from: X.0Mj1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580520Mj1 {

    @Group(isDefault = true, value = "默认")
    public static final ImCopyShareMergeABManager.ShareMergeRefactorConfig LIZ = new ImCopyShareMergeABManager.ShareMergeRefactorConfig(false, 1);
    public static final boolean LIZIZ;
    public static final int LIZJ;

    static {
        int iLIZJ = 0;
        boolean zLIZ = LIZ().LIZ();
        LIZIZ = zLIZ;
        if (zLIZ) {
            iLIZJ = LIZ().LIZJ();
        }
        LIZJ = iLIZJ;
    }

    public static final ImCopyShareMergeABManager.ShareMergeRefactorConfig LIZ() {
        try {
            ABManager aBManager = ABManager.getInstance();
            ImCopyShareMergeABManager.ShareMergeRefactorConfig shareMergeRefactorConfig = LIZ;
            ImCopyShareMergeABManager.ShareMergeRefactorConfig shareMergeRefactorConfig2 = (ImCopyShareMergeABManager.ShareMergeRefactorConfig) aBManager.getValueSafely(true, "im_share_merge_refactor_copy", 31744, ImCopyShareMergeABManager.ShareMergeRefactorConfig.class, shareMergeRefactorConfig);
            if (shareMergeRefactorConfig2 != null) {
                return shareMergeRefactorConfig2;
            }
            return shareMergeRefactorConfig;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMShareMergeRefactorCopyExp", "gva", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
