package X;

import com.bd.im.model.group.sharedalbum.AlbumAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0LVC, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0LVC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AlbumAction.values().length];
        try {
            iArr[AlbumAction.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.al.uti.SharedAlbumDataController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AlbumAction.DELETE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.gr.im.bu.al.uti.SharedAlbumDataController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
