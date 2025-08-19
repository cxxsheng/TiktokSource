package X;

import com.bytedance.android.livesdk.widget.crop.PreviewBoxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1CIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public /* synthetic */ class C2232351CIs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreviewBoxView.ShapeType.values().length];
        LIZ = iArr;
        try {
            iArr[PreviewBoxView.ShapeType.RECTANGLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.PreviewBoxView$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[PreviewBoxView.ShapeType.OVAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.w.cro2.PreviewBoxView$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[PreviewBoxView.ShapeType.ROUND_RECTANGLE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.w.cro2.PreviewBoxView$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
