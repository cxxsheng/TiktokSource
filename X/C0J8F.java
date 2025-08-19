package X;

import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J8F, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J8F implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0J8I a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ C0J8M d;

    public C0J8F(C0J8I c0j8i, boolean z, boolean z2, C0J8M c0j8m) {
        this.a = c0j8i;
        this.b = z;
        this.c = z2;
        this.d = c0j8m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HostAppUserInfo hostAppUserInfo = this.a.LJ.getHostAppUserInfo();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!hostAppUserInfo.isLogin() && this.b) {
            C484150Iry c484150Iry = C484160Irz.LIZ;
            C0J8I c0j8i = this.a;
            if (c0j8i != null) {
                ((ArrayList) c484150Iry.LIZ).add(c0j8i);
            } else {
                c484150Iry.getClass();
            }
            final C0J8I c0j8i2 = this.a;
            HostService hostService = c0j8i2.LIZLLL;
            final C0J8M c0j8m = this.d;
            final boolean z = this.c;
            hostService.loginHostApp(new HostService.HostAppLoginListener() { // from class: X.0J8G
                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginUnSupport() {
                    BdpLogger.i("UcLoginCtrl", "onLoginUnSupport");
                    C0J8M c0j8m2 = c0j8m;
                    if (c0j8m2 != null) {
                        c0j8m2.onLoginFail("host login unsupport");
                    }
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginWhenBackground() {
                    BdpLogger.i("UcLoginCtrl", "onLoginWhenBackground");
                    C0J8M c0j8m2 = c0j8m;
                    if (c0j8m2 != null) {
                        c0j8m2.onLoginFail("login when background");
                    }
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginFail(String failReason) {
                    Intrinsics.checkNotNullParameter(failReason, "failReason");
                    BdpLogger.i("UcLoginCtrl", "host login fail");
                    C0J8M c0j8m2 = c0j8m;
                    if (c0j8m2 != null) {
                        c0j8m2.onLoginFail("host login fail");
                    }
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginSuccess(BdpUserInfo userInfo) {
                    Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                    BdpLogger.i("UcLoginCtrl", "onHostLoginSuccess");
                    c0j8i2.LJFF.loginPlatform(c0j8i2.LJ.getHostAppUserInfo().getSessionId(), Boolean.valueOf(z), jCurrentTimeMillis, c0j8i2.LJI);
                }
            });
            return;
        }
        BdpLogger.d("UcLoginCtrl", "not need host login,just login miniapp platform");
        this.a.LJFF.loginPlatform(hostAppUserInfo.getSessionId(), Boolean.valueOf(this.c), jCurrentTimeMillis, this.a.LJI);
    }
}
