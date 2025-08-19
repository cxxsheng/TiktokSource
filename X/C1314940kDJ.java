package X;

import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.ss.android.ugc.aweme.teen.host.service.net.TeenRetrofitFactoryServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kDJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314940kDJ implements IRetrofitFactory {
    public static final C1314940kDJ LIZIZ = new C1314940kDJ();
    public final /* synthetic */ IRetrofitFactory LIZ = TeenRetrofitFactoryServiceImpl.LIZJ().LIZIZ();

    @Override // com.bytedance.ies.ugc.aweme.network.IRetrofitFactory
    public final IRetrofit create(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return this.LIZ.create(p0);
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IRetrofitFactory
    public final IBuilder createBuilder(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return this.LIZ.createBuilder(p0);
    }
}
