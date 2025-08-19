package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.components.base.api.AlbumPickType;

/* renamed from: X.0SRA, reason: invalid class name */
/* loaded from: classes10.dex */
public /* synthetic */ class C0SRA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AlbumPickType.values().length];
        try {
            iArr[AlbumPickType.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.com7.al.DefaultAlbumService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AlbumPickType.REPLACE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.com7.al.DefaultAlbumService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AlbumPickType.SELECT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.u.a.ed.com7.al.DefaultAlbumService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
