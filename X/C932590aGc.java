package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xtab.newtab.response.FeedUpInsertLocation;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.FeedUpShowScene;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;

/* renamed from: X.0aGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C932590aGc {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[FeedUpInsertLocation.values().length];
        try {
            iArr[FeedUpInsertLocation.OFTEN_WATCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.com3.LiveCapsuleComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedUpInsertLocation.MY_APPOINT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xt.new10.com3.LiveCapsuleComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[RefreshType.values().length];
        try {
            iArr2[RefreshType.FULL.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.xt.new10.com3.LiveCapsuleComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[RefreshType.REVISIT.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.xt.new10.com3.LiveCapsuleComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[RefreshType.LOCAL_UPDATE.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.xt.new10.com3.LiveCapsuleComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[FeedUpShowScene.values().length];
        try {
            iArr3[FeedUpShowScene.CAPSULE.ordinal()] = 1;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.xt.new10.com3.LiveCapsuleComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[FeedUpShowScene.FULL_FEED_TOP_BAR.ordinal()] = 2;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.xt.new10.com3.LiveCapsuleComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
    }
}
