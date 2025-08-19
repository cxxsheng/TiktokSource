package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_chat_cell_show_mob_update")
/* renamed from: X.00oB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C231600oB {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        int intValue = 3;
        try {
            intValue = SettingsManager.getInstance().getIntValue("im_chat_cell_show_mob_update", 3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMChatCellShowAndSendMessageResponseUpdate", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        boolean z2 = true;
        if ((intValue & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if ((intValue & 2) == 0) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
