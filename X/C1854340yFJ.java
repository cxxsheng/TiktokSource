package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;

/* renamed from: X.0yFJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1854340yFJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UserActiveFetchScene.values().length];
        try {
            iArr[UserActiveFetchScene.SHARE_PULL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.co.act8.in.UserActiveStatusRepository$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UserActiveFetchScene.SELECT_FRIEND_PULL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.rel.co.act8.in.UserActiveStatusRepository$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UserActiveFetchScene.SHARE_PANEL_PULL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.rel.co.act8.in.UserActiveStatusRepository$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
