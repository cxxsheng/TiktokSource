package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer;

/* renamed from: X.0Ts5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C764500Ts5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniThumbnailContainer.DeleteWay.values().length];
        try {
            iArr[InfiniThumbnailContainer.DeleteWay.DRAG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.thu.mai.InfiniThumbsScene$initView$3$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniThumbnailContainer.DeleteWay.CLICK_BTN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.thu.mai.InfiniThumbsScene$initView$3$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
