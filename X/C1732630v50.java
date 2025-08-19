package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;

/* renamed from: X.0v50, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732630v50 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(ShareAwemeContent shareAwemeContent) {
        if (shareAwemeContent == null) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long longValue = 172800;
        try {
            longValue = SettingsManager.getInstance().getLongValue("chat_video_hot_time", 172800L);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.imh4", "gexp1ti", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (jCurrentTimeMillis - shareAwemeContent.getHotSpotCreateTime() >= longValue) {
            return true;
        }
        return false;
    }
}
