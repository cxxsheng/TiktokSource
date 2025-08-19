package X;

import com.bytedance.android.live.effect.template.BeautifyTemplate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1434290nJo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BeautifyTemplate.BeautifyContentType.values().length];
        try {
            iArr[BeautifyTemplate.BeautifyContentType.BEAUTY_TEMPLATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.LiveBeautifyFragmentNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BeautifyTemplate.BeautifyContentType.BEAUTY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ef.bea.LiveBeautifyFragmentNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BeautifyTemplate.BeautifyContentType.MAKEUPS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.ef.bea.LiveBeautifyFragmentNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BeautifyTemplate.BeautifyContentType.FILTER.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.ef.bea.LiveBeautifyFragmentNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BeautifyTemplate.BeautifyContentType.BODY_BEAUTY.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.ef.bea.LiveBeautifyFragmentNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BeautifyTemplate.BeautifyContentType.STICKER.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.l.ef.bea.LiveBeautifyFragmentNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
