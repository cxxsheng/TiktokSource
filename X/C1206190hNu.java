package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.basecore.utils.AiImageHelper;

/* renamed from: X.0hNu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1206190hNu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AiImageHelper.ImageRatioState.values().length];
        try {
            iArr[AiImageHelper.ImageRatioState.Low.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.que1.QueryQuestionHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiImageHelper.ImageRatioState.High.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.con.car.que1.QueryQuestionHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
