package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.model.ShareRightButtonData;

/* renamed from: X.0fhS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1141430fhS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShareRightButtonData.IconType.values().length];
        try {
            iArr[ShareRightButtonData.IconType.RED_PACKET_ICON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha7.f.q.roo.ShareFissionFeedRootPresenter$tryDispatchRightButtonSwitchData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareRightButtonData.IconType.SHARE_ICON.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sha7.f.q.roo.ShareFissionFeedRootPresenter$tryDispatchRightButtonSwitchData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
