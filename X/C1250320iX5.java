package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.view.css.FuncStringParser;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0iX5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1250320iX5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FuncStringParser.State.values().length];
        try {
            iArr[FuncStringParser.State.METHOD_NAME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.css.FuncStringParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FuncStringParser.State.PARAMETER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.v.css.FuncStringParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
