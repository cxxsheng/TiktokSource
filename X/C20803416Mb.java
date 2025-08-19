package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20803416Mb {
    public final C1108880eqx LIZ;
    public final C15CG LIZIZ;
    public final IUserService LIZJ;

    public C20803416Mb() {
        C1108880eqx c1108880eqx = new C1108880eqx();
        C15CG c15cg = new C15CG();
        IUserService userService = (IUserService) ServiceManager.LJIIJ(IUserService.class);
        Intrinsics.checkNotNullParameter(userService, "userService");
        this.LIZ = c1108880eqx;
        this.LIZIZ = c15cg;
        this.LIZJ = userService;
    }
}
