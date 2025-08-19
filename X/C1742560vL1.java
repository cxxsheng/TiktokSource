package X;

import Y.AContinuationS61S0110000_34;
import bolts.Task;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.store.ListViewModel;
import com.ss.android.ugc.aweme.emoji.store.StoreManager;
import com.ss.android.ugc.aweme.emoji.store.model.RecommendResources;
import com.ss.android.ugc.aweme.emoji.store.model.StoreBanner;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.emoji.store.model.response.StoreBannerResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: X.0vL1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742560vL1 extends ListViewModel<C1742600vL5> {
    public boolean e = true;
    public int f;
    public List<StoreBanner> g;
    public int h;

    public C1742560vL1() {
        if (Yk1().getValue() == null) {
            Yk1().setValue(new ArrayList());
        }
    }

    public final void el1(final int i, final boolean z) {
        ResourcesListAggregationResponse resourcesListAggregationResponse;
        if (!z && (resourcesListAggregationResponse = C1742340vKf.LIZ) != null) {
            fl1(resourcesListAggregationResponse, z);
            dl1(resourcesListAggregationResponse, z);
        } else {
            Task.call(new Callable() { // from class: X.0vL3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ResourcesListAggregationResponse resourcesListAggregationResponseLIZJ = StoreManager.LIZJ(i);
                    this.fl1(resourcesListAggregationResponseLIZJ, z);
                    return resourcesListAggregationResponseLIZJ;
                }
            }, Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS61S0110000_34(this, z, 3), Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void dl1(ResourcesListAggregationResponse resourcesListAggregationResponse, boolean z) {
        List<String> errorScenes;
        if (resourcesListAggregationResponse != null && (errorScenes = resourcesListAggregationResponse.getErrorScenes()) != null && errorScenes.contains("STORE_RECOMMEND")) {
            if (z) {
                Zk1().LIZIZ(new Throwable("error scenes"));
                return;
            } else {
                al1().LIZIZ(new Throwable("error scenes"));
                return;
            }
        }
        if (z) {
            Zk1().LIZJ = this.e;
            Zk1().LIZLLL();
        } else {
            al1().LIZJ = this.e;
            al1().LIZLLL();
        }
    }

    public final void fl1(ResourcesListAggregationResponse resourcesListAggregationResponse, boolean z) {
        List<Resources> recommendList;
        List<StoreBanner> banners;
        if (resourcesListAggregationResponse != null && resourcesListAggregationResponse.status_code == 0) {
            List<String> errorScenes = resourcesListAggregationResponse.getErrorScenes();
            if (errorScenes != null && errorScenes.contains("STORE_RECOMMEND")) {
                return;
            }
            RecommendResources recommendResources = resourcesListAggregationResponse.getRecommendResources();
            if (recommendResources != null) {
                this.f = recommendResources.getNextCursor();
                Boolean hasMore = recommendResources.getHasMore();
                if (hasMore != null) {
                    this.e = hasMore.booleanValue();
                }
            }
            if (!z) {
                List<C1742600vL5> value = Yk1().getValue();
                if (value != null) {
                    value.clear();
                }
                StoreBannerResponse bannerData = resourcesListAggregationResponse.getBannerData();
                if (bannerData != null && (banners = bannerData.getBanners()) != null && (!banners.isEmpty())) {
                    this.g = banners;
                }
                List<StoreBanner> list = this.g;
                if (list != null && !list.isEmpty()) {
                    List<C1742600vL5> value2 = Yk1().getValue();
                    if (value2 != null) {
                        C1742600vL5 c1742600vL5 = new C1742600vL5(2);
                        c1742600vL5.LIZIZ = this.g;
                        value2.add(c1742600vL5);
                    }
                    this.h = 1;
                } else {
                    this.h = 0;
                }
                this.h++;
            }
            if (recommendResources == null || (recommendList = recommendResources.getRecommendList()) == null) {
                return;
            }
            for (Resources resources : recommendList) {
                List<C1742600vL5> value3 = Yk1().getValue();
                if (value3 != null) {
                    C1742600vL5 c1742600vL52 = new C1742600vL5(3);
                    c1742600vL52.LIZJ = resources;
                    c1742600vL52.LIZLLL = Integer.valueOf(this.h);
                    Resources resources2 = c1742600vL52.LIZJ;
                    if (resources2 != null) {
                        resources2.setAdd(C1740810vIC.LIZIZ(resources.getId()));
                    }
                    value3.add(c1742600vL52);
                }
            }
        }
    }
}
