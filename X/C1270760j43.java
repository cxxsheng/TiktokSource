package X;

import com.bytedance.router.RouteIntent;
import com.bytedance.router.RouteManager;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.bytedance.timon.permission_keeper.scene_store.SceneStore;

/* renamed from: X.0j43, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270760j43 implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "InletLifeInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        if (!RouteManager.getInstance().getExpConfig().enableInterceptorArchOpt || (routeIntent != null && routeIntent.curInterceptorExecMode == 2)) {
            return true;
        }
        return false;
    }

    public static Boolean LIZ(String str) {
        boolean z;
        boolean z2;
        if (str == null) {
            return null;
        }
        boolean z3 = false;
        if (PermissionKeeperBusinessService.LIZ().LJJIIJZLJL("android.permission.ACCESS_FINE_LOCATION") == 0) {
            z = true;
        } else {
            z = false;
        }
        if (SceneStore.LIZIZ.LIZ(str, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            z3 = true;
        }
        return Boolean.valueOf(z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x00d7 A[EDGE_INSN: B:140:0x00d7->B:56:0x00d7 BREAK  A[LOOP:6: B:68:0x0128->B:142:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012e  */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(android.content.Context r17, com.bytedance.router.RouteIntent r18) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1270760j43.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
