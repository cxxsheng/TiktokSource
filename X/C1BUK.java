package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.service.HomeTabDataSourceProxyImpl;
import com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BUK, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BUK implements IHomeTabDataSourceProxy {
    public static final C1BUK LIZIZ = new C1BUK();
    public final /* synthetic */ IHomeTabDataSourceProxy LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy
    public final String B7(boolean z) {
        return this.LIZ.B7(z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy
    public final String LIZ(String parentTabId) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        return this.LIZ.LIZ(parentTabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy
    public final List<String> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy
    public final List<String> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy
    public final String LJFF() {
        return this.LIZ.LJFF();
    }

    public C1BUK() {
        IHomeTabDataSourceProxy iHomeTabDataSourceProxyLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeTabDataSourceProxy.class, false);
        if (serviceFromMap != null) {
            iHomeTabDataSourceProxyLIZIZ = (IHomeTabDataSourceProxy) serviceFromMap;
        } else {
            iHomeTabDataSourceProxyLIZIZ = HomeTabDataSourceProxyImpl.LIZIZ();
        }
        this.LIZ = iHomeTabDataSourceProxyLIZIZ;
    }
}
