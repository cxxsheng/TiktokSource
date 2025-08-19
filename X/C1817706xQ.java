package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06xQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1817706xQ {
    public static final /* synthetic */ C1817706xQ LIZ = new C1817706xQ();

    @JvmStatic
    public static InterfaceC1622060sCf LIZ(MiddlewareRoomContext middlewareRoomContext, DataCenter dataCenter) {
        IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
        if (iToolbarService != null) {
            return iToolbarService.getTbContext(middlewareRoomContext, dataCenter);
        }
        return null;
    }
}
