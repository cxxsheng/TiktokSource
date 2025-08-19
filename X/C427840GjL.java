package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.draft.clean.OperationType;

/* renamed from: X.0GjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C427840GjL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OperationType.values().length];
        try {
            iArr[OperationType.FILE_DELETE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.cle.SaveLocalDirKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
