package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0fs4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1148010fs4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ResourceFrom.values().length];
        try {
            iArr[ResourceFrom.CDN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ge.loa.ResLoader$loadAsync$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ResourceFrom.GECKO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ug.ge.loa.ResLoader$loadAsync$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
