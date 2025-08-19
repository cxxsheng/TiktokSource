package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;

/* renamed from: X.0tAR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1659120tAR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HorizonEnterFrom.values().length];
        try {
            iArr[HorizonEnterFrom.FLOW_DETAIL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hor.pre.HorizonPinchPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
