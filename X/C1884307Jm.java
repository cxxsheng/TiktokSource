package X;

import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.UgcLinkedRoomTagView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07Jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1884307Jm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UgcLinkedRoomTagView.Style.values().length];
        try {
            iArr[UgcLinkedRoomTagView.Style.ENTRANCE_WITH_TITLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.mul100.lin43.ui.UgcLinkedRoomTagView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UgcLinkedRoomTagView.Style.ENTRANCE_WITHOUT_TITLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.vsc.com3.mul100.lin43.ui.UgcLinkedRoomTagView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
