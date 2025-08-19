package X;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JO1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JO1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C495340JNx a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ C0JO4 c;
    public final /* synthetic */ AbsAsyncApiHandler d;

    public C0JO1(AbsAsyncApiHandler absAsyncApiHandler, C0JO4 c0jo4, C495340JNx c495340JNx, String[] strArr) {
        this.a = c495340JNx;
        this.b = strArr;
        this.c = c0jo4;
        this.d = absAsyncApiHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AuthorizeManager authorizeManager = ((AuthorizationService) this.a.getContext().getService(AuthorizationService.class)).getAuthorizeManager();
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>(ArraysKt___ArraysKt.toSet(this.b));
        final C0JO4 c0jo4 = this.c;
        final AbsAsyncApiHandler absAsyncApiHandler = this.d;
        authorizeManager.requestSystemPermission(linkedHashSet, new PermissionRequestAction() { // from class: X.0JO3
            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onGranted() {
                c0jo4.onGranted();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onDenied(List<BdpPermissionResult> permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                absAsyncApiHandler.callbackSystemAuthDeny();
            }
        }, "bpea-miniapp_AppPermissionPreHandler_permissionWithoutAppPermission");
    }
}
