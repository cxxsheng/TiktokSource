package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedPoiStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16CX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16CX extends C0Z3R<C16CU, C20225413yD> implements InterfaceC1351280l9v {
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 10;
    }

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        ((C0Z3F) this.mPresenter).LJJJJZI(c0z31);
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        ((C0Z3F) this.mPresenter).LJJLIIIJILLIZJL(true);
    }

    public C16CX(AbstractC1023460cdB<?, ?> abstractC1023460cdB, FeedParam param) {
        List<?> items;
        List<?> items2;
        String strValueOf;
        Object next;
        Intrinsics.checkNotNullParameter(param, "param");
        this.mModel = new C16CU(param);
        if (Intrinsics.areEqual(param.getEventType(), "general_search")) {
            C16CU c16cu = this.mModel;
            c16cu.getClass();
            if (abstractC1023460cdB != null && (items = abstractC1023460cdB.getItems()) != null && !items.isEmpty()) {
                List list = (List) GsonProtectorUtils.fromJson(C09E0.LIZ(), c16cu.e, new TypeToken<List<? extends PoiRankFeedPoiStruct>>() { // from class: X.1008
                }.getType());
                if (abstractC1023460cdB != null && (items2 = abstractC1023460cdB.getItems()) != null) {
                    for (Object obj : items2) {
                        if (obj instanceof Aweme) {
                            Aweme aweme = (Aweme) obj;
                            if (aweme.getSimplePoiInfoStruct() == null && list != null) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        List<String> itemIds = ((PoiRankFeedPoiStruct) next).getItemIds();
                                        if (itemIds != null && CollectionsKt___CollectionsKt.contains(itemIds, aweme.getAid())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                PoiRankFeedPoiStruct poiRankFeedPoiStruct = (PoiRankFeedPoiStruct) next;
                                if (poiRankFeedPoiStruct != null) {
                                    SimplePoiInfoStruct poiInfo = poiRankFeedPoiStruct.getPoiInfo();
                                    if (poiInfo != null) {
                                        poiInfo.setPoiServiceButtonStruct(poiRankFeedPoiStruct.getPoiServiceButton());
                                    }
                                    SimplePoiInfoStruct poiInfo2 = poiRankFeedPoiStruct.getPoiInfo();
                                    if (poiInfo2 != null) {
                                        poiInfo2.setRankUrl(poiRankFeedPoiStruct.getRankUrl());
                                    }
                                    SimplePoiInfoStruct poiInfo3 = poiRankFeedPoiStruct.getPoiInfo();
                                    if (poiInfo3 != null) {
                                        poiInfo3.setIndex(poiRankFeedPoiStruct.getRankIndex());
                                    }
                                    aweme.setSimplePoiInfoStruct(poiRankFeedPoiStruct.getPoiInfo());
                                }
                            }
                            SimplePoiInfoStruct simplePoiInfoStruct = aweme.getSimplePoiInfoStruct();
                            if (simplePoiInfoStruct != null) {
                                SimplePoiInfoStruct simplePoiInfoStruct2 = aweme.getSimplePoiInfoStruct();
                                if (simplePoiInfoStruct2 == null || (strValueOf = simplePoiInfoStruct2.getIndex()) == null) {
                                    int i = c16cu.g + 1;
                                    c16cu.g = i;
                                    strValueOf = String.valueOf(i);
                                }
                                simplePoiInfoStruct.setIndex(strValueOf);
                            }
                            ((ArrayList) c16cu.b).add(obj);
                        }
                    }
                }
            }
            C562600LvD.LIZ = this.mModel;
        }
        this.mPresenter = new C0Z3F<C16CU, Aweme>() { // from class: X.13yD
            @Override // X.C0Z3F
            public final List<Aweme> getAwemeList() {
                AbstractC1023460cdB abstractC1023460cdB2 = (AbstractC1023460cdB) this.mModel;
                if (abstractC1023460cdB2 != null) {
                    return abstractC1023460cdB2.getItems();
                }
                return null;
            }

            @Override // X.C0Z3F
            public final List<Aweme> getItems() {
                AbstractC1023460cdB abstractC1023460cdB2 = (AbstractC1023460cdB) this.mModel;
                if (abstractC1023460cdB2 != null) {
                    return abstractC1023460cdB2.getItems();
                }
                return null;
            }

            @Override // X.C0Z3F
            public final String LJJJLZIJ(Aweme aweme2) {
                String strLIZIZ = C16EO.LIZIZ(aweme2);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAid(...)");
                return strLIZIZ;
            }
        };
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.mPresenter.sendRequest(Integer.valueOf(i));
    }
}
