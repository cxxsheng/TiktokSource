package X;

import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1C6T, reason: invalid class name */
/* loaded from: classes43.dex */
public /* synthetic */ class C1C6T {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SocketRequest.OperateTask.OperationFailType.values().length];
        try {
            iArr[SocketRequest.OperateTask.OperationFailType.SocketIsNull.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.clo3.OperateCloudSocketTaskApiHandler$handleApi$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SocketRequest.OperateTask.OperationFailType.WsNotConnect.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.cp.ha.clo3.OperateCloudSocketTaskApiHandler$handleApi$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
