package X;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JTZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JTZ {
    public final String LIZ;
    public final AuthorizationService LIZIZ;
    public final List<BdpPermission> LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final BdpAppContext LJFF;

    public C0JTZ(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = "SCAuthorizeManager";
        this.LIZJ = new ArrayList();
        this.LJFF = appContext;
        this.LIZIZ = (AuthorizationService) appContext.getService(AuthorizationService.class);
    }
}
