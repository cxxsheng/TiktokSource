package X;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.068S, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C068S {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MessageType.values().length];
        LIZ = iArr;
        try {
            iArr[MessageType.ROOM_NOTIFY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.not3.LiveRoomNotifyWidget$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
