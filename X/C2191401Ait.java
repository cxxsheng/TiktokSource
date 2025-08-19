package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.TabInfo;

/* renamed from: X.1Ait, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2191401Ait {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TabInfo.values().length];
        try {
            iArr[TabInfo.DSP_MY_COLLECTION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.col1.shareguide.MDLunaShareCollectionGuideDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
