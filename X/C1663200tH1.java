package X;

import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0tH1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1663200tH1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HorizonScaleType.values().length];
        try {
            iArr[HorizonScaleType.AUTO_MODE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.hor.hol.ima.nor.AdjustSizeLocPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HorizonScaleType.CENTER_CROP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.ph.hor.hol.ima.nor.AdjustSizeLocPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HorizonScaleType.FIT_CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.ph.hor.hol.ima.nor.AdjustSizeLocPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
