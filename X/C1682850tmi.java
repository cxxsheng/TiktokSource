package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.component.LynxVideoState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0tmi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1682850tmi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LynxVideoState.values().length];
        try {
            iArr[LynxVideoState.READY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.com3.pho.HunterPhotoAlbum$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LynxVideoState.STOP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hu.com3.pho.HunterPhotoAlbum$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LynxVideoState.PLAYING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.hu.com3.pho.HunterPhotoAlbum$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
