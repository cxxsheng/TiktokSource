package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;

/* renamed from: X.0mHI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1394290mHI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BeautyCategoryGender.values().length];
        try {
            iArr[BeautyCategoryGender.MALE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.xf.ef.im.XQBaseBeautyResController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BeautyCategoryGender.FEMALE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.xf.ef.im.XQBaseBeautyResController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
