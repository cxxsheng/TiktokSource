package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.experiment.DetailDataMonitor;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ymr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888660Ymr extends AbstractC1023460cdB<Object, Object> implements C0LMX {
    public final AbstractC888670Yms a;
    public final CachalotContext b;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        return this.a.isDataEmpty();
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.a.isHasMore();
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isNewDataEmpty() {
        return this.a.b;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Object> getItems() {
        List<FeedStructModel> items = this.a.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        return CollectionsKt___CollectionsKt.toMutableList((Collection) items);
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        Object obj = this.a;
        if (obj instanceof C0LMX) {
            String strLIZ = DetailDataMonitor.LIZ(((C0LMX) obj).getAwemeList());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchListModelToDetailPageDelegate generalFeedModel.awemeList=");
            sb.append(strLIZ);
            DetailDataMonitor.LIZJ(StringBuilderCache.release(sb));
            List<Aweme> awemeList = ((C0LMX) this.a).getAwemeList();
            if (awemeList == null) {
                return new ArrayList();
            }
            return awemeList;
        }
        DetailDataMonitor.LIZJ("SearchListModelToDetailPageDelegate generalFeedModel.awemeList=default null");
        return new ArrayList();
    }

    @Override // X.C0G80
    public final void addNotifyListener(InterfaceC410620Fwf interfaceC410620Fwf) {
        this.a.addNotifyListener(interfaceC410620Fwf);
    }

    @Override // X.C0G80
    public final void clearNotifyListener(InterfaceC410620Fwf interfaceC410620Fwf) {
        this.a.clearNotifyListener(interfaceC410620Fwf);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.loadMoreList(params);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.refreshList(params);
    }

    public C888660Ymr(AbstractC888670Yms generalFeedModel, CachalotContext cachalotContext) {
        Intrinsics.checkNotNullParameter(generalFeedModel, "generalFeedModel");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.a = generalFeedModel;
        this.b = cachalotContext;
    }
}
