package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("share_merge_msg_fix_refer_status_degrade_text")
/* renamed from: X.00hS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C189900hS {
    public static final String LIZ;

    static {
        String stringValue = "[消息]";
        try {
            stringValue = SettingsManager.getInstance().getStringValue("share_merge_msg_fix_refer_status_degrade_text", "[消息]");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMShareMergeRefactorCopyDegradeText", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        Intrinsics.checkNotNull(stringValue);
        LIZ = stringValue;
    }
}
