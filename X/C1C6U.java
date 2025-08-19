package X;

import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1C6U, reason: invalid class name */
/* loaded from: classes43.dex */
public /* synthetic */ class C1C6U {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SocketRequest.OperateTask.OperationFailType.values().length];
        try {
            iArr[SocketRequest.OperateTask.OperationFailType.WsNotConnect.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.ne.OperateSocketTaskApiHandler$handleApi$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SocketRequest.OperateTask.OperationFailType.SocketIsNull.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.cp.im.ha.ne.OperateSocketTaskApiHandler$handleApi$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
