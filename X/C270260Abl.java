package X;

import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Abl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public /* synthetic */ class C270260Abl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMusicControlNode.OperationType.values().length];
        try {
            iArr[IMusicControlNode.OperationType.ADD_MUSIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ka.BaseOrderSongViewModel$KSongNodeProcessCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
