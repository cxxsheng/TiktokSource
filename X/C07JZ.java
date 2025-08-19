package X;

import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraPanelEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07JZ, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C07JZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MultiCameraPanelEvent.Action.values().length];
        try {
            iArr[MultiCameraPanelEvent.Action.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.mul100.lin43.PortraitHorizontalLinkedCameraTetris$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MultiCameraPanelEvent.Action.HIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.vsc.com3.mul100.lin43.PortraitHorizontalLinkedCameraTetris$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
