package X;

import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07Lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1889707Lo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ITabView.TabType.values().length];
        try {
            iArr[ITabView.TabType.TYPE_LINKED_ROOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.mul100.lin43.ui.MultiCameraLinkedRoomPagerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITabView.TabType.TYPE_MULTI_CAMERA.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.vsc.com3.mul100.lin43.ui.MultiCameraLinkedRoomPagerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
