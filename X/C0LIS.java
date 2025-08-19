package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.AlbumType;

/* renamed from: X.0LIS, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0LIS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AlbumType.values().length];
        try {
            iArr[AlbumType.NEW_CREATED_ALBUM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.fou.CloudAlbumInnerService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AlbumType.ORIGINAL_ALBUM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mem1.clo2.fou.CloudAlbumInnerService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AlbumType.CHOSEN_ALBUM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mem1.clo2.fou.CloudAlbumInnerService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
