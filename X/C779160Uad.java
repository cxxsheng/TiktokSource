package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;

/* renamed from: X.0Uad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C779160Uad {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChatRoomState.values().length];
        try {
            iArr[ChatRoomState.MULTI_CHOOSE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.tit1.modeswitch.FormatTitleModeSwitchUI$onViewCreated$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
