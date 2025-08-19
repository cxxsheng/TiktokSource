package X;

import com.bytedance.android.livesdk.arch.data.TbRoomDataPsContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0sEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1623250sEa {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TbRoomDataPsContext.PipeType.values().length];
        try {
            iArr[TbRoomDataPsContext.PipeType.EnterRoomToolbar.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.arc.dat.RoomDataConvert2NewToolbarModelPs$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TbRoomDataPsContext.PipeType.EnterMorePanel.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.arc.dat.RoomDataConvert2NewToolbarModelPs$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
