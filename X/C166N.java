package X;

import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.monitor.network.PoiConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.poi.coi.api.PoiCoiRequestApi;
import com.ss.android.ugc.aweme.poi.coi.model.PoiCoiRequestParams;
import com.ss.android.ugc.aweme.poi.coi.model.PoiCoiResp;
import com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.166N, reason: invalid class name */
/* loaded from: classes38.dex */
public class C166N extends C0Z3G<Aweme, PoiCoiResp> {
    public final PoiCoiRequestApi a;
    public final List<RelationPoiCommonItem> b;

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        PoiCoiResp data = getData();
        if (data == null || data.getHasMore() != 1) {
            return false;
        }
        return true;
    }

    public C166N() {
        PoiCoiRequestApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(new PoiConnectMonitorInterceptor()).build().create(PoiCoiRequestApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.a = (PoiCoiRequestApi) objCreate;
        this.b = new ArrayList();
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<RelationPoiCommonItem> listLJJLIIJ;
        RelationPoiCommonItem relationPoiCommonItemLJJLIIIJLJLI;
        Aweme aweme;
        ArrayList arrayList = new ArrayList();
        PoiCoiResp data = getData();
        if (data != null && (relationPoiCommonItemLJJLIIIJLJLI = data.LJJLIIIJLJLI()) != null && (aweme = relationPoiCommonItemLJJLIIIJLJLI.getAweme()) != null) {
            arrayList.add(aweme);
        }
        PoiCoiResp data2 = getData();
        if (data2 != null && (listLJJLIIJ = data2.LJJLIIJ()) != null) {
            Iterator<T> it = listLJJLIIJ.iterator();
            while (it.hasNext()) {
                Aweme aweme2 = ((RelationPoiCommonItem) it.next()).getAweme();
                if (aweme2 != null) {
                    arrayList.add(aweme2);
                }
            }
        }
        return arrayList;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        PoiCoiRequestParams poiCoiRequestParams;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        if ((obj instanceof PoiCoiRequestParams) && (poiCoiRequestParams = (PoiCoiRequestParams) obj) != null) {
            PoiCoiRequestApi poiCoiRequestApi = this.a;
            String poiId = poiCoiRequestParams.getPoiId();
            boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
            String itemId = poiCoiRequestParams.getItemId();
            String strLIZJ = C1006140cBF.LIZJ();
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getCurrentCityCode(...)");
            poiCoiRequestApi.requestPoiCoi(poiId, 0L, 20, zIsLocationEnabled, strLIZJ, itemId).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        PoiCoiRequestParams poiCoiRequestParams;
        long jLongValue;
        Long nextCursor;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        if ((obj instanceof PoiCoiRequestParams) && (poiCoiRequestParams = (PoiCoiRequestParams) obj) != null) {
            PoiCoiRequestApi poiCoiRequestApi = this.a;
            String poiId = poiCoiRequestParams.getPoiId();
            PoiCoiResp poiCoiResp = (PoiCoiResp) this.mData;
            if (poiCoiResp != null && (nextCursor = poiCoiResp.getNextCursor()) != null) {
                jLongValue = nextCursor.longValue();
            } else {
                jLongValue = 0;
            }
            boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
            String itemId = poiCoiRequestParams.getItemId();
            String strLIZJ = C1006140cBF.LIZJ();
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getCurrentCityCode(...)");
            poiCoiRequestApi.requestPoiCoi(poiId, jLongValue, 20, zIsLocationEnabled, strLIZJ, itemId).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIIZILJ, reason: merged with bridge method [inline-methods] */
    public void handleData(PoiCoiResp poiCoiResp) {
        Iterable<RelationPoiCommonItem> arrayList;
        String strLJJLIIIJLLLLLLLZ;
        Iterable<RelationPoiCommonItem> arrayList2;
        List<RelationPoiCommonItem> listLJJLIIJ;
        List<RelationPoiCommonItem> listEmptyList;
        List<RelationPoiCommonItem> listLJJLIIJ2;
        int i;
        int hasMore = 0;
        if (poiCoiResp != 0 && (listLJJLIIJ2 = poiCoiResp.LJJLIIJ()) != null && (!listLJJLIIJ2.isEmpty())) {
            List<RelationPoiCommonItem> listLJJLIIJ3 = poiCoiResp.LJJLIIJ();
            Intrinsics.checkNotNull(listLJJLIIJ3);
            for (RelationPoiCommonItem relationPoiCommonItem : listLJJLIIJ3) {
                if (ABManager.getInstance().getIntValue(true, "category_of_interest_poi_abtest_param", 31744, 0) == 1) {
                    i = 1;
                } else {
                    i = 0;
                }
                relationPoiCommonItem.setItemType(i ^ 1);
            }
        }
        int i2 = this.mListQueryType;
        String strLJJLIIIJLLLLLLLZ2 = null;
        Long nextCursor = null;
        if (i2 != 1) {
            if (i2 == 4) {
                PoiCoiResp poiCoiResp2 = (PoiCoiResp) this.mData;
                if (poiCoiResp2 != null) {
                    if (poiCoiResp != 0) {
                        hasMore = poiCoiResp.getHasMore();
                    }
                    poiCoiResp2.setHasMore(hasMore);
                }
                PoiCoiResp poiCoiResp3 = (PoiCoiResp) this.mData;
                if (poiCoiResp3 != null) {
                    if (poiCoiResp != 0) {
                        nextCursor = poiCoiResp.getNextCursor();
                    }
                    poiCoiResp3.setNextCursor(nextCursor);
                }
                PoiCoiResp poiCoiResp4 = (PoiCoiResp) this.mData;
                if (poiCoiResp4 != null && (listLJJLIIJ = poiCoiResp4.LJJLIIJ()) != null) {
                    if (poiCoiResp == 0 || (listEmptyList = poiCoiResp.LJJLIIJ()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    listLJJLIIJ.addAll(listEmptyList);
                }
                if (poiCoiResp == 0 || (arrayList2 = poiCoiResp.LJJLIIJ()) == null) {
                    arrayList2 = new ArrayList();
                }
                for (RelationPoiCommonItem relationPoiCommonItem2 : arrayList2) {
                    relationPoiCommonItem2.setRecommendCard(true);
                    ((ArrayList) this.b).add(relationPoiCommonItem2);
                }
                return;
            }
            return;
        }
        this.mData = poiCoiResp;
        if (poiCoiResp != 0) {
            RelationPoiCommonItem relationPoiCommonItemLJJLIIIJLJLI = poiCoiResp.LJJLIIIJLJLI();
            if (relationPoiCommonItemLJJLIIIJLJLI != null) {
                ((ArrayList) this.b).add(relationPoiCommonItemLJJLIIIJLJLI);
            }
            strLJJLIIIJLLLLLLLZ2 = poiCoiResp.LJJLIIIJLLLLLLLZ();
        }
        if (C041T.LIZ(strLJJLIIIJLLLLLLLZ2)) {
            if (poiCoiResp == 0 || (strLJJLIIIJLLLLLLLZ = poiCoiResp.LJJLIIIJLLLLLLLZ()) == null) {
                strLJJLIIIJLLLLLLLZ = "";
            }
            ((ArrayList) this.b).add(new RelationPoiCommonItem(null, null, null, null, null, null, RelationPoiCommonItem.CardType.CARD_TYPE_VIDEO.getType(), null, null, null, Boolean.FALSE, null, null, null, 2, strLJJLIIIJLLLLLLLZ, false, false));
        }
        if (poiCoiResp == 0 || (arrayList = poiCoiResp.LJJLIIJ()) == null) {
            arrayList = new ArrayList();
        }
        for (RelationPoiCommonItem relationPoiCommonItem3 : arrayList) {
            relationPoiCommonItem3.setRecommendCard(true);
            ((ArrayList) this.b).add(relationPoiCommonItem3);
        }
    }
}
