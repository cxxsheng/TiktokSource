package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.cta.model.TopCornerLocation;

/* renamed from: X.14VS, reason: invalid class name */
/* loaded from: classes37.dex */
public /* synthetic */ class C14VS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TopCornerLocation.Position.values().length];
        try {
            iArr[TopCornerLocation.Position.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.cta.dat.TopCornerDataSource$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TopCornerLocation.Position.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.cta.dat.TopCornerDataSource$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
