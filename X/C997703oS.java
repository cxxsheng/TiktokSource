package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.api.IHomeDataRequestInterceptor;
import com.ss.android.ugc.aweme.homepage.tab.HomeDataRequestInterceptorImpl;

/* renamed from: X.03oS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C997703oS implements IHomeDataRequestInterceptor {
    public static final C997703oS LIZIZ = new C997703oS();
    public final /* synthetic */ IHomeDataRequestInterceptor LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataRequestInterceptor
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    public C997703oS() {
        IHomeDataRequestInterceptor iHomeDataRequestInterceptorLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeDataRequestInterceptor.class, false);
        if (serviceFromMap != null) {
            iHomeDataRequestInterceptorLIZIZ = (IHomeDataRequestInterceptor) serviceFromMap;
        } else {
            iHomeDataRequestInterceptorLIZIZ = HomeDataRequestInterceptorImpl.LIZIZ();
        }
        this.LIZ = iHomeDataRequestInterceptorLIZIZ;
    }
}
