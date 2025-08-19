package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;

/* renamed from: X.0GFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C416760GFr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIGCResourceMapKey.values().length];
        try {
            iArr[AIGCResourceMapKey.LIVE_PHOTOS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.com.mo.AigcResponseExtKt$toILoraData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCResourceMapKey.IMAGES.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.por1.in.com.mo.AigcResponseExtKt$toILoraData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCResourceMapKey.VIDEOS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.por1.in.com.mo.AigcResponseExtKt$toILoraData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
