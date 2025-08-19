package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0c8G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004290c8G {
    public final AbstractC1979207iN LIZ;
    public final C1004220c89 LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public final C1004220c89 LJ;
    public final C1008340cEn LJFF;
    public Aweme LJI;
    public long LJII;
    public final int LJIIIIZZ;

    @Subscribe
    public final void onNearbyRefreshFeedEvent(C1004350c8M event) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(event, "event");
        Boolean bool = event.LIZ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C999990c1K.LIZ = zBooleanValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.LJII) < this.LJIIIIZZ) {
            return;
        }
        this.LJII = jCurrentTimeMillis;
        int i = this.LIZJ;
        Lazy lazy = NearbyUtils.LIZ;
        C1004280c8F c1004280c8F = new C1004280c8F(1, i, 1, 1, 0, 1, null, null, 0, 130944);
        c1004280c8F.LIZ = 1;
        c1004280c8F.LIZIZ = i;
        c1004280c8F.LIZJ = 1;
        this.LJ.sendRequest(1, c1004280c8F);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishMessage(C1004320c8J publishMessage) {
        boolean zIsEmpty;
        ?? r7;
        ArrayList arrayList;
        List<Aweme> items;
        Intrinsics.checkNotNullParameter(publishMessage, "publishMessage");
        if (publishMessage.LIZ == 2) {
            if (!publishMessage.LJFF) {
                CrashlyticsWrapper.log("PublishHandler onPublishMessage !publishMessage.isLandingToNearby");
                return;
            }
            if (this.LIZIZ.getModel() == 0) {
                CrashlyticsWrapper.log("PublishHandler onPublishMessage mFetchPresenter.model is null");
                return;
            }
            Aweme aweme = publishMessage.LIZLLL;
            if (aweme == null) {
                CrashlyticsWrapper.log("PublishHandler onPublishMessage aweme is null");
                return;
            }
            if (this.LIZ instanceof C0XH9) {
                ArrayList arrayList2 = new ArrayList();
                FeedItemList data = this.LJFF.getData();
                T model = this.LIZIZ.getModel();
                Intrinsics.checkNotNull(model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.bizmodule.fullfeed.present.NearbyFeedFetchModel");
                C1008340cEn c1008340cEn = (C1008340cEn) model;
                if (data != null && (items = data.getItems()) != null) {
                    zIsEmpty = items.isEmpty();
                } else {
                    zIsEmpty = true;
                }
                if (!zIsEmpty && !this.LIZIZ.isLoading()) {
                    this.LIZLLL = 0;
                    arrayList2.add(0, aweme);
                    r7 = data;
                } else {
                    this.LIZLLL = 1;
                    FeedItemList data2 = c1008340cEn.getData();
                    if (publishMessage.LJI) {
                        this.LJI = aweme;
                        r7 = data2;
                    } else {
                        arrayList2.add(0, aweme);
                        r7 = data2;
                    }
                }
                Set<String> setLIZ = C1004330c8K.LIZ();
                if (setLIZ != null) {
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    setLIZ.add(aid);
                }
                Keva.getRepo("key_repo_nearby_publish_setting").storeStringSet("key_filter_landing_aweme_id", setLIZ);
                List<Aweme> items2 = r7.getItems();
                if (items2 != null) {
                    arrayList = new ArrayList();
                    for (Object obj : items2) {
                        if (!Intrinsics.areEqual(aweme.getAid(), ((Aweme) obj).getAid())) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = new ArrayList();
                }
                arrayList2.addAll(arrayList);
                r7.setItems(arrayList2);
                c1008340cEn.mData = r7;
                c1008340cEn.LJJIJL(this.LJFF.getData());
                if (!this.LIZIZ.isLoading()) {
                    InterfaceC1403770mWa interfaceC1403770mWa = this.LIZ;
                    Intrinsics.checkNotNull(interfaceC1403770mWa, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.presenter.IBaseListView<com.ss.android.ugc.aweme.feed.model.Aweme>");
                    ((C0XH9) interfaceC1403770mWa).onRefreshResult(arrayList2, this.LJFF.isHasMore());
                }
                String str = publishMessage.LJ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("shoot_way", str);
                eventMapBuilderNewBuilder.appendParam("is_publish_first", this.LIZLLL);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("fresh_publish_landing", mapBuilder);
            }
        }
    }

    public C1004290c8G(AbstractC1979207iN fragmentPanel, C1004220c89 mFetchPresenter, int i) {
        Intrinsics.checkNotNullParameter(fragmentPanel, "fragmentPanel");
        Intrinsics.checkNotNullParameter(mFetchPresenter, "mFetchPresenter");
        this.LIZ = fragmentPanel;
        this.LIZIZ = mFetchPresenter;
        this.LIZJ = i;
        this.LIZLLL = -1;
        this.LJ = new C1004220c89("nearby_publish");
        this.LJFF = new C1008340cEn(20);
        this.LJIIIIZZ = 10000;
    }
}
