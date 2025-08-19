package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0p6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1503170p6u {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreloadType.values().length];
        try {
            iArr[PreloadType.WEB.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.for2.ForestLoaderKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
