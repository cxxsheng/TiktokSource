package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.panel.api.AwemeInflowApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0aRR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939300aRR {
    public static final /* synthetic */ C939300aRR LIZ = new C939300aRR();
    public static final AwemeInflowApi LIZIZ;

    static {
        AwemeInflowApi awemeInflowApi;
        IRetrofit iRetrofitCreate;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IRetrofitFactory iRetrofitFactory = (IRetrofitFactory) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IRetrofitFactory.class));
        if (iRetrofitFactory != null && (iRetrofitCreate = iRetrofitFactory.create(CommonConstants.LIZIZ)) != null) {
            awemeInflowApi = (AwemeInflowApi) iRetrofitCreate.create(AwemeInflowApi.class);
        } else {
            awemeInflowApi = null;
        }
        LIZIZ = awemeInflowApi;
    }
}
