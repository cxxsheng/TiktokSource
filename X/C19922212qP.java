package X;

import Y.ACallableS33S0201000_40;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.12qP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19922212qP extends AbstractC1023460cdB<LandingPageMiniAppInfo, LandingPageMiniAppListResponse> {
    public int a;
    public final int e;
    public final int f;
    public final Boolean g;
    public final List<LandingPageMiniAppInfo> b = new ArrayList();
    public boolean c = false;
    public int d = 0;
    public long h = 0;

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
        if (objArr != null && objArr.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        int i = this.a;
        this.h = System.currentTimeMillis();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS33S0201000_40(this, objArr, i, 2), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        this.h = System.currentTimeMillis();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS33S0201000_40(this, objArr, 0, 2), 0);
    }

    @Override // X.C0G80
    public final void handleData(Object obj) {
        int i;
        LandingPageMiniAppListResponse landingPageMiniAppListResponse = (LandingPageMiniAppListResponse) obj;
        if (landingPageMiniAppListResponse != null && !CollectionUtils.isEmpty(landingPageMiniAppListResponse.getLandingPageMiniAppListData())) {
            if (this.g.booleanValue()) {
                i = 2;
            } else {
                i = 1;
            }
            C20231413zB.LJJII(this.h, this.f, "https://aweme.snssdk.com/aweme/v2/microapp/search/", Integer.valueOf(landingPageMiniAppListResponse.status_code), landingPageMiniAppListResponse.status_msg, null, i);
            this.c = landingPageMiniAppListResponse.getHasMore();
            this.a = landingPageMiniAppListResponse.getServerOffset();
            this.d = landingPageMiniAppListResponse.getCount();
            if (this.mListQueryType == 1) {
                ((ArrayList) this.b).clear();
            }
            ((ArrayList) this.b).addAll(landingPageMiniAppListResponse.getLandingPageMiniAppListData());
            return;
        }
        this.c = false;
        this.a = 0;
        this.d = 0;
        ((ArrayList) this.b).clear();
    }

    public C19922212qP(int i, final int i2, final Boolean bool) {
        this.e = 1;
        this.f = 1;
        this.g = Boolean.FALSE;
        this.e = i;
        this.f = i2;
        this.g = bool;
        addNotifyListener(new InterfaceC410620Fwf() { // from class: X.12qQ
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                int i3;
                if (bool.booleanValue()) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                C20231413zB.LJJII(this.c.h, i2, "https://aweme.snssdk.com/aweme/v2/microapp/search/", -1, "", exc, i3);
            }
        });
    }
}
