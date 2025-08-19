package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.FakeIconType;

/* renamed from: X.0f5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1118130f5s {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FakeIconType.values().length];
        try {
            iArr[FakeIconType.FRIEND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.uti.WidgetMobUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
