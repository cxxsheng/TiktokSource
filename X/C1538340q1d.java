package X;

import com.bytedance.android.annie.scheme.convert.HybridTypeNew;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0q1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1538340q1d {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HybridTypeNew.values().length];
        try {
            iArr[HybridTypeNew.H5.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.par1.AnnieSchemeHelperNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
