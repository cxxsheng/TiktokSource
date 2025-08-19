package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.revert.QuantityType;

/* renamed from: X.0UKV, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UKV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QuantityType.values().length];
        try {
            iArr[QuantityType.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.nl.PreviewNleImageRender$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QuantityType.DELETE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.edi.new4.nl.PreviewNleImageRender$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
