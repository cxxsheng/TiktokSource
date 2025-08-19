package X;

import com.bytedance.android.livesdk.castscreen.guide.PadAndPcGuideExpandType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.06TZ, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C06TZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PadAndPcGuideExpandType.values().length];
        try {
            iArr[PadAndPcGuideExpandType.Pc.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cas1.gu.PadAndPcPlayGuideNew$initView$4$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PadAndPcGuideExpandType.Pad.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.cas1.gu.PadAndPcPlayGuideNew$initView$4$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
