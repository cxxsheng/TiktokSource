package X;

import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2;
import com.bytedance.im.core.internal.task.ITaskRunnable;

/* renamed from: X.14mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20408814mh implements ITaskRunnable {
    public final /* synthetic */ GetUserMsgHandlerV2 a;
    public final /* synthetic */ GetUserMsgParams b;

    public /* synthetic */ C20408814mh(GetUserMsgHandlerV2 getUserMsgHandlerV2, GetUserMsgParams getUserMsgParams) {
        this.a = getUserMsgHandlerV2;
        this.b = getUserMsgParams;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final Object LJLJLLL() {
        GetUserMsgHandlerV2 getUserMsgHandlerV2 = this.a;
        GetUserMsgParams getUserMsgParams = this.b;
        getUserMsgHandlerV2.getClass();
        synchronized (GetUserMsgHandlerV2.class) {
            getUserMsgHandlerV2.Z3(getUserMsgParams);
        }
        return null;
    }
}
