package X;

import com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.0Hfg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451050Hfg implements InterfaceC451210Hfw {
    public final /* synthetic */ int a;
    public final /* synthetic */ C451140Hfp b;

    @Override // X.InterfaceC451210Hfw
    public final void onDialogDismiss() {
        C0HZA.LIZIZ("PermissionBootEventServiceImpl", "[onDynamicRequestNotificationPermission]on sys dialog dismiss");
        C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0Hfi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean z;
                String str;
                int iLIZLLL = ToolUtils.LIZLLL(C0HAY.LIZ);
                PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
                if (iLIZLLL == 1) {
                    z = true;
                } else {
                    z = false;
                    if (iLIZLLL != 1) {
                        str = "notification enabled is false";
                    }
                    permissionBootEventServiceImpl.LIZJ(0, iLIZLLL, "", z, false, str, this.a.a);
                }
                str = "success";
                permissionBootEventServiceImpl.LIZJ(0, iLIZLLL, "", z, false, str, this.a.a);
            }
        }, this.b.LIZ);
    }

    @Override // X.InterfaceC451210Hfw
    public final void onDialogShow() {
        C0HZA.LIZIZ("PermissionBootEventServiceImpl", "[onDynamicRequestNotificationPermission]on sys dialog show success");
        PermissionBootEventServiceImpl.LIZ.LJ(0, 0, "", this.a, "google", "success", true);
    }

    @Override // X.InterfaceC451210Hfw
    public final void onDialogShowFailed(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDynamicRequestNotificationPermission]on sys dialog show failed:");
        sb.append(str);
        C0HZA.LIZIZ("PermissionBootEventServiceImpl", StringBuilderCache.release(sb));
        PermissionBootEventServiceImpl.LIZ.LJ(0, 0, "", this.a, "google", str, false);
    }

    public C451050Hfg(int i, C451140Hfp c451140Hfp) {
        this.a = i;
        this.b = c451140Hfp;
    }
}
