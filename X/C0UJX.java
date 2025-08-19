package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.ClearCacheType;

/* renamed from: X.0UJX, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UJX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ClearCacheType.values().length];
        try {
            iArr[ClearCacheType.CURRENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.VideoPreTranscodeHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ClearCacheType.ALL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.VideoPreTranscodeHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
