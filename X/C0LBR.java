package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.editor.effectsticker.fetcher.NLEImageCloudResType;

/* renamed from: X.0LBR, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0LBR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NLEImageCloudResType.values().length];
        try {
            iArr[NLEImageCloudResType.NLEImageCloudResLoki.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.ut.ResourceManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLEImageCloudResType.NLEImageCloudResFont.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.eff.ut.ResourceManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLEImageCloudResType.NLEImageCloudResHeycan.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.ga.ed.eff.ut.ResourceManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLEImageCloudResType.NLEImageCloudResImuse.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.ga.ed.eff.ut.ResourceManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
