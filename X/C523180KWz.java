package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;

/* renamed from: X.0KWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public /* synthetic */ class C523180KWz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShareMsgParam.CompileType.values().length];
        try {
            iArr[ShareMsgParam.CompileType.TYPE_SINGLE_VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.tas.com.ShareMsgTask$launchCompileJob$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareMsgParam.CompileType.TYPE_SINGLE_IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.wa.inf.tas.com.ShareMsgTask$launchCompileJob$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareMsgParam.CompileType.TYPE_IMAGE_COLLECTION_TO_VIDEO.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.wa.inf.tas.com.ShareMsgTask$launchCompileJob$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
