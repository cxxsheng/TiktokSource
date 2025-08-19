package X;

import com.bytedance.android.livesdk.jsbridge.methods.subscribe.VipRecordResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1E6L, reason: invalid class name */
/* loaded from: classes46.dex */
public /* synthetic */ class C1E6L {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VipRecordResultModel.Code.values().length];
        try {
            iArr[VipRecordResultModel.Code.NO_USER_PERMISSION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.sub.VipRecordMethod$generateFailResp$getMsg$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VipRecordResultModel.Code.ILLEGAL_STATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.j.met1.sub.VipRecordMethod$generateFailResp$getMsg$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VipRecordResultModel.Code.DURATION_TOO_SHORT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.j.met1.sub.VipRecordMethod$generateFailResp$getMsg$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VipRecordResultModel.Code.DURATION_TOO_LONG.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.j.met1.sub.VipRecordMethod$generateFailResp$getMsg$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VipRecordResultModel.Code.Failed.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.j.met1.sub.VipRecordMethod$generateFailResp$getMsg$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
