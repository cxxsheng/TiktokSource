package X;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0JUs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497110JUs extends AbstractC497080JUp {
    public final AuthorizationService LIZIZ;
    public final List<BdpPermission> LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public C497110JUs(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZJ = new ArrayList();
        this.LIZIZ = (AuthorizationService) this.LIZ.getService(AuthorizationService.class);
    }
}
