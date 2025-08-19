package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;

/* renamed from: X.0lQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1361840lQx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FilterState.values().length];
        LIZ = iArr;
        try {
            iArr[FilterState.FILTER_STATE_NOT_DOWNLOAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.EffectFilterAdapter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[FilterState.FILTER_STATE_DOWNLOAD_SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fi.EffectFilterAdapter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[FilterState.FILTER_STATE_DOWNLOADING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fi.EffectFilterAdapter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
