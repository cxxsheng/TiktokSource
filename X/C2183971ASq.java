package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.components.album.data.model.LocalMediaCategory;

/* renamed from: X.1ASq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2183971ASq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LocalMediaCategory.Type.values().length];
        try {
            iArr[LocalMediaCategory.Type.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.com7.al.v.AlbumView$pageViewProvider$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LocalMediaCategory.Type.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.com7.al.v.AlbumView$pageViewProvider$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LocalMediaCategory.Type.IMAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.u.a.ed.com7.al.v.AlbumView$pageViewProvider$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
