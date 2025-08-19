package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privatedomain.model.PoiVisitStoreAwemeListModel;
import java.util.List;

/* renamed from: X.1Daa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262691Daa implements InterfaceC1023640cdT<Aweme> {
    public PoiVisitStoreAwemeListModel a;
    public InterfaceC2262801Dal b;

    @Override // X.InterfaceC1023640cdT
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023640cdT
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x c21012084x) {
        return false;
    }

    @Override // X.InterfaceC410620Fwf
    public final void onSuccess() {
        Integer numValueOf;
        InterfaceC2262801Dal interfaceC2262801Dal;
        PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel = this.a;
        C408120Fsd data = null;
        List<Aweme> items = null;
        if (poiVisitStoreAwemeListModel != null && (numValueOf = Integer.valueOf(poiVisitStoreAwemeListModel.getListQueryType())) != null) {
            if (numValueOf.intValue() == 1) {
                PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel2 = this.a;
                boolean zIsHasMore = false;
                if (poiVisitStoreAwemeListModel2 != null && poiVisitStoreAwemeListModel2.isDataEmpty()) {
                    InterfaceC2262801Dal interfaceC2262801Dal2 = this.b;
                    if (interfaceC2262801Dal2 != null) {
                        interfaceC2262801Dal2.showLoadEmpty();
                        return;
                    }
                    return;
                }
                InterfaceC2262801Dal interfaceC2262801Dal3 = this.b;
                if (interfaceC2262801Dal3 == null) {
                    return;
                }
                PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel3 = this.a;
                if (poiVisitStoreAwemeListModel3 != null) {
                    items = poiVisitStoreAwemeListModel3.getItems();
                }
                PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel4 = this.a;
                if (poiVisitStoreAwemeListModel4 != null) {
                    zIsHasMore = poiVisitStoreAwemeListModel4.isHasMore();
                }
                interfaceC2262801Dal3.onRefreshResult(items, zIsHasMore);
                return;
            }
            if (numValueOf.intValue() != 4 || (interfaceC2262801Dal = this.b) == null) {
                return;
            }
            PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel5 = this.a;
            if (poiVisitStoreAwemeListModel5 != null) {
                data = poiVisitStoreAwemeListModel5.getData();
            }
            interfaceC2262801Dal.Ad(data);
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onDelete(C083W c083w) {
        InterfaceC2262801Dal interfaceC2262801Dal = this.b;
        if (interfaceC2262801Dal != null) {
            interfaceC2262801Dal.onDelete(c083w);
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onItemChanged(int i) {
        InterfaceC2262801Dal interfaceC2262801Dal = this.b;
        if (interfaceC2262801Dal != null) {
            interfaceC2262801Dal.onItemChanged(i);
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onItemDeleted(int i) {
        InterfaceC2262801Dal interfaceC2262801Dal = this.b;
        if (interfaceC2262801Dal != null) {
            interfaceC2262801Dal.onItemDeleted(i);
        }
    }

    @Override // X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        Integer numValueOf;
        InterfaceC2262801Dal interfaceC2262801Dal;
        PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel = this.a;
        if (poiVisitStoreAwemeListModel != null && (numValueOf = Integer.valueOf(poiVisitStoreAwemeListModel.getListQueryType())) != null) {
            if (numValueOf.intValue() == 1) {
                InterfaceC2262801Dal interfaceC2262801Dal2 = this.b;
                if (interfaceC2262801Dal2 != null) {
                    interfaceC2262801Dal2.showLoadError(exc);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() != 4 || (interfaceC2262801Dal = this.b) == null) {
                return;
            }
            interfaceC2262801Dal.showLoadMoreError(exc);
        }
    }

    public final void LIZ(int i) {
        Integer numValueOf;
        InterfaceC2262801Dal interfaceC2262801Dal;
        PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel = this.a;
        if (poiVisitStoreAwemeListModel == null || !poiVisitStoreAwemeListModel.isLoading()) {
            PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel2 = this.a;
            if (poiVisitStoreAwemeListModel2 != null) {
                poiVisitStoreAwemeListModel2.sendRequest(Integer.valueOf(i));
            }
            PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel3 = this.a;
            if (poiVisitStoreAwemeListModel3 != null && (numValueOf = Integer.valueOf(poiVisitStoreAwemeListModel3.getListQueryType())) != null) {
                if (numValueOf.intValue() == 1) {
                    InterfaceC2262801Dal interfaceC2262801Dal2 = this.b;
                    if (interfaceC2262801Dal2 != null) {
                        interfaceC2262801Dal2.showLoading();
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() != 4 || (interfaceC2262801Dal = this.b) == null) {
                    return;
                }
                interfaceC2262801Dal.showLoadMoreLoading();
            }
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onItemInserted(List<Aweme> list, int i) {
        InterfaceC2262801Dal interfaceC2262801Dal = this.b;
        if (interfaceC2262801Dal != null) {
            interfaceC2262801Dal.onItemInserted(list, i);
        }
    }
}
