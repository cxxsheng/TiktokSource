package X;

import com.bytedance.android.ec.adapter.api.model.ECLiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ZVW, reason: invalid class name */
/* loaded from: classes16.dex */
public final /* synthetic */ class C0ZVW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECLiveMode.values().length];
        try {
            iArr[ECLiveMode.AUDIO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.ada.im.ut.TransformUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
