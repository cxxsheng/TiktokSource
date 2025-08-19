package X;

import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputFunctionType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rBL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1582800rBL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InputFunctionType.values().length];
        try {
            iArr[InputFunctionType.Special.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.fra1.InputFunctionManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InputFunctionType.Function.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.com4.new18.fra1.InputFunctionManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
