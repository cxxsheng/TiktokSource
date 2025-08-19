package X;

import com.bytedance.android.ad.sdk.api.IAdCommonApi;
import com.bytedance.android.ad.sdk.api.IAdNetworkDepend;
import com.bytedance.android.ad.sdk.api.applog.IAppLogDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.common.applog.NetUtil;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.12kA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19883512kA implements IAdNetworkDepend {
    @Override // com.bytedance.android.ad.sdk.api.IAdNetworkDepend
    public String LIZJ() {
        return "https://ad.zijieapi.com";
    }

    @Override // com.bytedance.android.ad.sdk.api.IAdNetworkDepend
    public final IAdCommonApi LIZ() {
        return (IAdCommonApi) LIZIZ(IAdCommonApi.class, "https://ad.zijieapi.com");
    }

    @Override // com.bytedance.android.ad.sdk.api.IAdNetworkDepend
    public Object LIZIZ(Class cls, String apiPrefix) {
        Intrinsics.checkNotNullParameter(apiPrefix, "apiPrefix");
        Intrinsics.checkNotNullParameter(cls, "cls");
        return RetrofitUtils.createSsService(apiPrefix, cls);
    }

    @Override // com.bytedance.android.ad.sdk.api.IAdNetworkDepend
    public final String addCommonParams(String str, boolean z) {
        BDASdkServiceManager.Companion companion = BDASdkServiceManager.Companion;
        if (companion.getService(IAppLogDepend.class, null) != null && str != null) {
            IAppLogDepend iAppLogDepend = (IAppLogDepend) companion.getService(IAppLogDepend.class, null);
            if (iAppLogDepend == null) {
                return null;
            }
            return iAppLogDepend.addNetCommonParams(str, z);
        }
        return NetUtil.addCommonParams(str, z);
    }

    @Override // com.bytedance.android.ad.sdk.api.IAdNetworkDepend
    public final void putCommonParams(Map<String, String> map, boolean z) {
        BDASdkServiceManager.Companion companion = BDASdkServiceManager.Companion;
        if (companion.getService(IAppLogDepend.class, null) != null && TypeIntrinsics.isMutableMap(map)) {
            IAppLogDepend iAppLogDepend = (IAppLogDepend) companion.getService(IAppLogDepend.class, null);
            if (iAppLogDepend != null) {
                iAppLogDepend.putNetCommonParams(map, z);
                return;
            }
            return;
        }
        NetUtil.putCommonParams(map, z);
    }
}
