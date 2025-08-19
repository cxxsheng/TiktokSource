package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.browse.GuidePanelViewType;

/* renamed from: X.05fU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public /* synthetic */ class C1451705fU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GuidePanelViewType.values().length];
        try {
            iArr[GuidePanelViewType.TYPE_1.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.bro24.NewMomentBrowseRecordGuidePanel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GuidePanelViewType.TYPE_2.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.bro24.NewMomentBrowseRecordGuidePanel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
