package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.draft.clean.OperationType;

/* renamed from: X.0GjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C427820GjJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OperationType.values().length];
        try {
            iArr[OperationType.FILE_DELETE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.cle.DraftCleanExtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
