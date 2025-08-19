package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* renamed from: X.1C2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2228071C2g extends AbsTwinApiHandler {
    public final BdpAppContext LIZ;

    public AbstractC2228071C2g(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
