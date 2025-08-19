package X;

import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0PtR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C663420PtR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LayerBackgroundStatus.values().length];
        try {
            iArr[LayerBackgroundStatus.Normal.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.lay1.selfdiscipline.MultiLinkMicSelfDisciplineLayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LayerBackgroundStatus.Audio.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.pla4.com29.lay1.selfdiscipline.MultiLinkMicSelfDisciplineLayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LayerBackgroundStatus.Leave.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.pla4.com29.lay1.selfdiscipline.MultiLinkMicSelfDisciplineLayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
