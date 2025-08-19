package X;

import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectCardDeleteSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0tj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1680570tj2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DirectCardDeleteSource.values().length];
        try {
            iArr[DirectCardDeleteSource.SILENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.fee7.ins2.DirectPlayCloudGameManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DirectCardDeleteSource.REFRESH_REAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.gam3.se.clo1.fee7.ins2.DirectPlayCloudGameManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DirectCardDeleteSource.REFRESH_ALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.gam3.se.clo1.fee7.ins2.DirectPlayCloudGameManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
