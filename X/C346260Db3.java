package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.stream.JsonToken;

/* renamed from: X.0Db3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public /* synthetic */ class C346260Db3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[JsonToken.values().length];
        try {
            iArr[JsonToken.NULL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.TimeSpeedModelChallengeAdapterFactory$TimeSpeedModelChallengeAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.TimeSpeedModelChallengeAdapterFactory$TimeSpeedModelChallengeAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JsonToken.BEGIN_OBJECT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ui.TimeSpeedModelChallengeAdapterFactory$TimeSpeedModelChallengeAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
