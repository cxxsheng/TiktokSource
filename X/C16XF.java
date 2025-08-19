package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.anchor.common.model.EntranceNoticeInfo;

/* renamed from: X.16XF, reason: invalid class name */
/* loaded from: classes38.dex */
public /* synthetic */ class C16XF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EntranceNoticeInfo.Type.values().length];
        try {
            iArr[EntranceNoticeInfo.Type.CpsRestrict.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.NoticeManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
