package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.view.DrawDecorator;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0yiu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1872690yiu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DrawDecorator.BorderStyle.values().length];
        try {
            iArr[DrawDecorator.BorderStyle.SOLID.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.dra3.BorderDrawer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
