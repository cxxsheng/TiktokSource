package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectListStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0guB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187760guB {
    public final FilterViewModel LIZ;
    public boolean LIZIZ;
    public SelectInfo LIZJ;
    public final SelectStatusHelper LIZLLL;
    public final C1187750guA LJ;
    public final String LJFF;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0guA] */
    public C1187760guB(FilterViewModel filterModel) {
        Intrinsics.checkNotNullParameter(filterModel, "filterModel");
        this.LIZ = filterModel;
        this.LIZLLL = new SelectStatusHelper();
        this.LJ = new JsEventSubscriber() { // from class: X.0guA
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                boolean z;
                String string;
                List<RenderLine> renderInfo;
                RenderLine renderLine;
                List<RenderItem> renderItemList;
                RenderItem renderItem;
                List<RenderItem> childrenComponent;
                RenderItem renderItem2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    z = params.getBoolean("is_selected");
                } else {
                    z = false;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 == null || (string = params2.getString("select_info")) == null) {
                    string = "";
                }
                String logText = null;
                try {
                    SelectInfo selectInfo = (SelectInfo) GsonUtil.fromJson(string, SelectInfo.class);
                    if (selectInfo != null) {
                        C1187760guB c1187760guB = this.a;
                        c1187760guB.LIZJ = selectInfo;
                        c1187760guB.LIZLLL.LJIIL(selectInfo);
                        C1187760guB c1187760guB2 = this.a;
                        c1187760guB2.LIZ(z);
                        SearchResultParam searchResultParam = new SearchResultParam();
                        SelectInfo selectInfo2 = c1187760guB2.LIZJ;
                        if (selectInfo2 != null && (renderInfo = selectInfo2.getRenderInfo()) != null && (renderLine = (RenderLine) CollectionsKt___CollectionsKt.firstOrNull((List) renderInfo)) != null && (renderItemList = renderLine.getRenderItemList()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.firstOrNull((List) renderItemList)) != null && (childrenComponent = renderItem.getChildrenComponent()) != null && (renderItem2 = (RenderItem) CollectionsKt___CollectionsKt.firstOrNull((List) childrenComponent)) != null) {
                            CommodityResultParam commodityResultParam = searchResultParam.getCommodityResultParam();
                            BusinessItem businessItem = renderItem2.getBusinessItem();
                            if (businessItem != null) {
                                logText = businessItem.getLogText();
                            }
                            commodityResultParam.setFilterOption(logText);
                            searchResultParam.getCommodityResultParam().setFilterOptionId(renderItem2.getDataId());
                            searchResultParam.getCommodityResultParam().setFilterOptionType(renderItem2.getComponentType());
                        }
                        InterfaceC1186810gse interfaceC1186810gse = c1187760guB2.LIZ.p;
                        if (interfaceC1186810gse != null) {
                            interfaceC1186810gse.search(false, false, searchResultParam, false);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pa.w.BidBarFilterHelper$subscriber$1", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.LJFF = "ecom_search_photo_bid_bar_filter_change";
    }

    public final void LIZ(boolean z) {
        SelectItemStatus selectItemStatusLIZ;
        String dataId;
        List<RenderLine> renderInfo;
        RenderLine renderLine;
        List<RenderItem> renderItemList;
        RenderItem renderItem;
        List<RenderItem> childrenComponent;
        this.LIZIZ = z;
        SelectInfo selectInfo = this.LIZJ;
        if (selectInfo != null && (renderInfo = selectInfo.getRenderInfo()) != null && (renderLine = (RenderLine) CollectionsKt___CollectionsKt.firstOrNull((List) renderInfo)) != null && (renderItemList = renderLine.getRenderItemList()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.firstOrNull((List) renderItemList)) != null) {
            selectItemStatusLIZ = this.LIZLLL.LIZ(renderItem);
            if ((selectItemStatusLIZ instanceof SelectListStatus) && (childrenComponent = renderItem.getChildrenComponent()) != null) {
                Iterator<T> it = childrenComponent.iterator();
                while (it.hasNext()) {
                    ((SelectListStatus) selectItemStatusLIZ).getSubSelectItemList().add(this.LIZLLL.LIZ((RenderItem) it.next()));
                }
            }
        } else {
            selectItemStatusLIZ = null;
        }
        if (this.LIZIZ) {
            if (selectItemStatusLIZ != null) {
                this.LIZ.l.addForceAppendStatus(selectItemStatusLIZ);
            }
        } else {
            if (selectItemStatusLIZ == null || (dataId = selectItemStatusLIZ.getDataId()) == null) {
                dataId = "";
            }
            if (!(!StringsKt__StringsKt.isBlank(dataId))) {
                return;
            }
            this.LIZ.l.removeForceAppendStatus(dataId);
        }
    }
}
