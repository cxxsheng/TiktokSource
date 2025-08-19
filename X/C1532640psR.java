package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0psR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532640psR implements InterfaceC1532660psT {
    @Override // X.InterfaceC1532660psT
    public final InterfaceC1532670psU LIZ(String baseUrl) {
        final IRetrofit iRetrofitCreate;
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iRetrofitCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(baseUrl)) != null) {
            return new InterfaceC1532670psU(iRetrofitCreate) { // from class: X.0psS
                public final IRetrofit LIZ;

                {
                    Intrinsics.checkNotNullParameter(iRetrofitCreate, "retrofit");
                    this.LIZ = iRetrofitCreate;
                }

                @Override // X.InterfaceC1532670psU
                public final <T> T create(Class<T> service) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    return (T) this.LIZ.create(service);
                }
            };
        }
        return null;
    }
}
