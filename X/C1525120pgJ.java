package X;

import com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XIRetrofit;
import com.bytedance.retrofit2.Retrofit;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pgJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525120pgJ implements IHostNetworkDepend {
    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend
    public final Map<String, Object> getAPIParams() {
        return null;
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend
    public final XIRetrofit createRetrofit(String baseUrl, boolean z) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        final Retrofit retrofitLIZ = C1525110pgI.LIZ(baseUrl, z);
        return new XIRetrofit(retrofitLIZ) { // from class: X.0pgK
            public final Retrofit LIZ;

            {
                Intrinsics.checkNotNullParameter(retrofitLIZ, "retrofit");
                this.LIZ = retrofitLIZ;
            }

            @Override // com.bytedance.ies.xbridge.base.runtime.depend.XIRetrofit
            public final <T> T create(Class<T> service) {
                Intrinsics.checkNotNullParameter(service, "service");
                return (T) this.LIZ.create(service);
            }
        };
    }
}
