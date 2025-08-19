package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.NoticeType;

/* renamed from: X.0VsL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final /* synthetic */ class C815620VsL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NoticeType.values().length];
        try {
            iArr[NoticeType.Day.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.ant.zoomin.AntiAddictionPushZoomInConfigKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NoticeType.Night.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.no.leg.op.ant.zoomin.AntiAddictionPushZoomInConfigKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
