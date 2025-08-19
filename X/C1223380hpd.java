package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.desc.VideoDescConstants$Status;

/* renamed from: X.0hpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1223380hpd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoDescConstants$Status.values().length];
        try {
            iArr[VideoDescConstants$Status.EXPAND_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.visual.pause_tag.VideoSearchTagPresenter$observeVM$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoDescConstants$Status.COLLAPSE_START.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ent.visual.pause_tag.VideoSearchTagPresenter$observeVM$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
