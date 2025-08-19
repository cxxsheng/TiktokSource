package X;

import com.bytedance.android.live.effect.template.BeautifyTemplate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nJn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1434280nJn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BeautifyTemplate.BeautifyContentType.values().length];
        try {
            iArr[BeautifyTemplate.BeautifyContentType.BEAUTY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.LiveBeautifyFragmentNew$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BeautifyTemplate.BeautifyContentType.MAKEUPS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ef.bea.LiveBeautifyFragmentNew$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BeautifyTemplate.BeautifyContentType.FILTER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.ef.bea.LiveBeautifyFragmentNew$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BeautifyTemplate.BeautifyContentType.BODY_BEAUTY.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.ef.bea.LiveBeautifyFragmentNew$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
