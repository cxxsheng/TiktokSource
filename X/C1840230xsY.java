package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.GroupCreateFrom;

/* renamed from: X.0xsY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1840230xsY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GroupCreateFrom.values().length];
        try {
            iArr[GroupCreateFrom.WE_CHAT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sho19.ShootTogetherGroupPanelUtils$jumpToCreateGroupPanel$1$enterRelationParams$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GroupCreateFrom.QQ.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.cha.sho19.ShootTogetherGroupPanelUtils$jumpToCreateGroupPanel$1$enterRelationParams$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GroupCreateFrom.INVITE_PSW.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.cha.sho19.ShootTogetherGroupPanelUtils$jumpToCreateGroupPanel$1$enterRelationParams$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GroupCreateFrom.F2F.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.sd.cha.sho19.ShootTogetherGroupPanelUtils$jumpToCreateGroupPanel$1$enterRelationParams$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
