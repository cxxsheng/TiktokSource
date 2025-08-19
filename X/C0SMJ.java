package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NodeChangeType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0SMJ, reason: invalid class name */
/* loaded from: classes10.dex */
public /* synthetic */ class C0SMJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NodeChangeType.values().length];
        try {
            iArr[NodeChangeType.CHANGE_TYPE_DELETE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.linkage.InfiniNLEMainTrackLinkageComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NodeChangeType.CHANGE_TYPE_UPDATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.co.linkage.InfiniNLEMainTrackLinkageComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NodeChangeType.CHANGE_TYPE_ADD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.co.linkage.InfiniNLEMainTrackLinkageComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
