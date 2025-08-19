package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12qN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19922012qN extends AbstractC1023460cdB<LandingPageMiniAppInfo, LandingPageMiniAppListResponse> {
    public final int a;
    public final int b;
    public int c;
    public boolean d;
    public long e;
    public final ArrayList<LandingPageMiniAppInfo> f;

    @Override // X.AbstractC1023460cdB
    public final List<LandingPageMiniAppInfo> getItems() {
        return this.f;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.d;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        if (p0.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final void handleData(Object obj) {
        LandingPageMiniAppListResponse landingPageMiniAppListResponse = (LandingPageMiniAppListResponse) obj;
        if (landingPageMiniAppListResponse != null && !CollectionUtils.isEmpty(landingPageMiniAppListResponse.getLandingPageMiniAppListData())) {
            C20231413zB.LJJII(this.e, this.b, "https://aweme.snssdk.com/aweme/v2/microapp/record/list/", Integer.valueOf(landingPageMiniAppListResponse.status_code), landingPageMiniAppListResponse.status_msg, null, 1);
            this.c = landingPageMiniAppListResponse.getServerOffset();
            this.d = landingPageMiniAppListResponse.getHasMore();
            List<LandingPageMiniAppInfo> landingPageMiniAppListData = landingPageMiniAppListResponse.getLandingPageMiniAppListData();
            if (landingPageMiniAppListData != null) {
                if (this.mListQueryType == 1) {
                    this.f.clear();
                }
                this.f.addAll(landingPageMiniAppListData);
                return;
            }
            return;
        }
        BdpLogger.i("MiniApp_ListModel", "response data is null or empty");
        if (this.mListQueryType != 1) {
            return;
        }
        this.c = 0;
        this.d = false;
        this.f.clear();
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMoreList,offset = ");
        sb.append(this.c);
        sb.append(" ,count = 40, listType = ");
        sb.append(this.a);
        BdpLogger.i("MiniApp_ListModel", StringBuilderCache.release(sb));
        int i = this.c;
        int i2 = this.a;
        this.e = System.currentTimeMillis();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC19921712qK(i, 40, i2, this), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        int i = this.c;
        if (i == 0) {
            i = 40;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshList,offset = 0 ,count = ");
        sb.append(i);
        sb.append(", listType = ");
        sb.append(this.a);
        BdpLogger.d("MiniApp_ListModel", StringBuilderCache.release(sb));
        int i2 = this.a;
        this.e = System.currentTimeMillis();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC19921712qK(0, i, i2, this), 0);
    }

    public C19922012qN(int i, int i2) {
        this.a = i;
        this.b = i2;
        addNotifyListener(new InterfaceC410620Fwf() { // from class: X.12qL
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C19922012qN c19922012qN = this.a;
                C20231413zB.LJJII(c19922012qN.e, c19922012qN.b, "https://aweme.snssdk.com/aweme/v2/microapp/record/list/", -1, "", e, 1);
            }
        });
        this.f = new ArrayList<>();
    }
}
