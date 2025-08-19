package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.LiveAnnouncementStatus;

/* renamed from: X.1Cud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2249641Cud {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveAnnouncementStatus.values().length];
        try {
            iArr[LiveAnnouncementStatus.StatusBreak.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveAnnouncementStatus.StatusInvalid.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveAnnouncementStatus.StatusFinish.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveAnnouncementStatus.StatusLiving.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
