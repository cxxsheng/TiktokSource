package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.widget.indicator.dotline.DotLineIndicatorViewImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1CGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public /* synthetic */ class C2231801CGp {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DotLineIndicatorViewImpl.SizeType.values().length];
        try {
            iArr[DotLineIndicatorViewImpl.SizeType.BIG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.w.ind1.dot.DotLineIndicatorViewImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DotLineIndicatorViewImpl.SizeType.MID.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.ph.w.ind1.dot.DotLineIndicatorViewImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DotLineIndicatorViewImpl.SizeType.SMALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.ph.w.ind1.dot.DotLineIndicatorViewImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
