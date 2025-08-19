package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.04Qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public /* synthetic */ class C1139404Qz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveMode.values().length];
        try {
            iArr[LiveMode.THIRD_PARTY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.PreviewCompanionPermissionDetailWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
