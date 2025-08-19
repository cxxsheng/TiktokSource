package X;

import com.bytedance.android.live.broadcast.viewmodel.IndicatorTitleType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07ZX, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C07ZX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IndicatorTitleType.values().length];
        try {
            iArr[IndicatorTitleType.LEFT_TITLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.datalayer.AnchorBizPanelDataSource$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IndicatorTitleType.RIGHT_TITLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.datalayer.AnchorBizPanelDataSource$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
