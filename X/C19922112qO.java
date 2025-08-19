package X;

import Y.ACallableS60S0101000_40;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.12qO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19922112qO extends AbstractC1023460cdB<LandingPageMiniAppInfo, LandingPageMiniAppListResponse> {
    public int a;
    public final List<LandingPageMiniAppInfo> b = new ArrayList();
    public boolean c = false;
    public final int d;
    public final int e;

    @Override // X.AbstractC1023460cdB
    public final List<LandingPageMiniAppInfo> getItems() {
        return this.b;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.c;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS60S0101000_40(this, this.a, 2), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS60S0101000_40(this, 0, 2), 0);
    }

    @Override // X.C0G80
    public final void handleData(Object obj) {
        LandingPageMiniAppListResponse landingPageMiniAppListResponse = (LandingPageMiniAppListResponse) obj;
        if (landingPageMiniAppListResponse != null && !CollectionUtils.isEmpty(landingPageMiniAppListResponse.getLandingPageMiniAppListData())) {
            this.c = landingPageMiniAppListResponse.getHasMore();
            this.a = landingPageMiniAppListResponse.getServerOffset();
            if (this.mListQueryType == 1) {
                ((ArrayList) this.b).clear();
            }
            ((ArrayList) this.b).addAll(landingPageMiniAppListResponse.getLandingPageMiniAppListData());
            return;
        }
        this.c = false;
        this.a = 0;
        ((ArrayList) this.b).clear();
    }

    public C19922112qO(int i, int i2) {
        this.d = 3;
        this.e = 1;
        this.d = i;
        this.e = i2;
    }
}
