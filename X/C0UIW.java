package X;

import com.bytedance.android.live.schema.convert.PopupGraType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UIW, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PopupGraType.values().length];
        try {
            iArr[PopupGraType.BOTTOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sc.LynxParamsParse$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopupGraType.OTHER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.sc.LynxParamsParse$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
