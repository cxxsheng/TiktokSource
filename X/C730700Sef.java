package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode;

/* renamed from: X.0Sef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C730700Sef {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OperationTransferNode.ExecuteType.values().length];
        try {
            iArr[OperationTransferNode.ExecuteType.CONTINUE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.tra.OperationTransferNode$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OperationTransferNode.ExecuteType.AWAIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.co.tra.OperationTransferNode$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
