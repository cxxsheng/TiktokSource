package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.stream.JsonToken;

/* renamed from: X.0jal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1291040jal {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[JsonToken.values().length];
        LIZ = iArr;
        try {
            iArr[JsonToken.NULL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.StringJsonAdapterFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[JsonToken.STRING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.StringJsonAdapterFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
