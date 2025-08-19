package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.nearby.bean.PoiAroundHotAwemeResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G2S, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G2S extends AbstractC1023460cdB<Aweme, PoiAroundHotAwemeResponse> {
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        new ArrayList();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((PoiAroundHotAwemeResponse) t2).getHasMore() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        throw null;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        throw null;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public final void handleData(PoiAroundHotAwemeResponse poiAroundHotAwemeResponse) {
        boolean z;
        if (poiAroundHotAwemeResponse != null && !CollectionUtils.isEmpty(poiAroundHotAwemeResponse.getAwemeList())) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            if (this.mListQueryType != 1) {
                if (poiAroundHotAwemeResponse != null && poiAroundHotAwemeResponse.getAwemeList() != null) {
                    throw null;
                }
                new ArrayList();
                throw null;
            }
            throw null;
        }
        T t2 = this.mData;
        if (t2 != 0) {
            ((PoiAroundHotAwemeResponse) t2).setHasMore(0);
        }
    }
}
