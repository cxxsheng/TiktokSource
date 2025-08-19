package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ug.sdk.poi.model.PoiOperationType;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.SearchPOI;
import com.ss.android.ugc.aweme.poi.model.feed.PoiClassRankBannerStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiCpsSignModalStruct;
import com.ss.android.ugc.aweme.poi.search.model.SearchPoiRequest;
import java.util.List;

/* renamed from: X.16Jl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20796616Jl extends AbstractC1023460cdB<PoiStruct, SearchPOI> {
    public String a;
    public String b;
    public SearchPoiRequest c;
    public PoiClassRankBannerStruct d;
    public PoiClassRankBannerStruct e;
    public PoiCpsSignModalStruct f;
    public ListenableFuture<SearchPOI> g;

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        return objArr != null;
    }

    public C20796616Jl() {
        addNotifyListener(new InterfaceC410620Fwf() { // from class: X.16Jr
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                this.a.LJIIJJI("");
                if (this.a.mListQueryType != 1) {
                    C1534150pus.LIZJ.getClass();
                    C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
                    c1534150pusLIZ.getClass();
                    c1534150pusLIZ.LIZ(PoiOperationType.TURN_PAGE, "");
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<PoiStruct> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((SearchPOI) t2).getPoiList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((SearchPOI) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    public final void LJIIJJI(String str) {
        if (TextUtils.isEmpty(this.b)) {
            C1534150pus.LIZJ.getClass();
            C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
            c1534150pusLIZ.getClass();
            c1534150pusLIZ.LIZ(PoiOperationType.EMPTY_SEARCH, str);
            return;
        }
        C1534150pus.LIZJ.getClass();
        C1534150pus c1534150pusLIZ2 = C1534170puu.LIZ();
        c1534150pusLIZ2.getClass();
        c1534150pusLIZ2.LIZ(PoiOperationType.SEARCH_KEY_WORD, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        int page;
        SearchPoiRequest searchPoiRequest = this.c;
        if (isDataEmpty()) {
            page = 0;
        } else {
            page = ((SearchPOI) this.mData).getPage();
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC20796916Jo(this, page, 0, searchPoiRequest), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        try {
            if (objArr.length > 1) {
                SearchPoiRequest searchPoiRequest = (SearchPoiRequest) objArr[1];
                this.c = searchPoiRequest;
                this.b = searchPoiRequest.getKeyword();
                SearchPoiRequest searchPoiRequest2 = this.c;
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC20796916Jo(this, 1, searchPoiRequest2.getCurrentLoc(), searchPoiRequest2), 0);
                return;
            }
            if (objArr.length > 0) {
                Object obj = objArr[0];
                if ((obj instanceof Integer) && ((Integer) obj).intValue() == 4) {
                    loadMoreList(objArr);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.mo.SearchPoiModel", "refli", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.poi.model.SearchPOI] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        Object obj2;
        Object obj3;
        Object obj4;
        ?? r11 = (SearchPOI) obj;
        boolean z2 = true;
        if (r11 != 0 && this.mListQueryType == 1) {
            this.a = C1972707hK.LIZ.LIZ(r11.getLogPb());
        }
        int i = this.mListQueryType;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (r11 != 0) {
            if (r11.extra != null) {
                if (i != 1) {
                    C1534150pus.LIZJ.getClass();
                    C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
                    String str = r11.extra.logid;
                    c1534150pusLIZ.getClass();
                    c1534150pusLIZ.LIZ(PoiOperationType.TURN_PAGE, str);
                }
                LJIIJJI(r11.extra.logid);
                C1534150pus.LIZJ.getClass();
                C1534150pus c1534150pusLIZ2 = C1534170puu.LIZ();
                String str2 = r11.extra.logid;
                C1534160put c1534160put = c1534150pusLIZ2.LIZ;
                if (c1534160put != null) {
                    c1534160put.LIZ = str2;
                }
            }
            if (r11.getPoiList() != null) {
                for (PoiStruct poiStruct : r11.getPoiList()) {
                    poiStruct.put("logpb", this.a);
                    if (z) {
                        obj4 = "0";
                    } else {
                        obj4 = ProfileManager.VERSION;
                    }
                    poiStruct.put("event", obj4);
                }
            }
            if (r11.LJJLJLI() != null) {
                r11.LJJLJLI().put("logpb", this.a);
                PoiStruct poiStructLJJLJLI = r11.LJJLJLI();
                if (z) {
                    obj3 = "0";
                } else {
                    obj3 = ProfileManager.VERSION;
                }
                poiStructLJJLJLI.put("event", obj3);
            }
            if (!CollectionUtils.isEmpty(r11.LJJLJ())) {
                for (PoiStruct poiStruct2 : r11.LJJLJ()) {
                    poiStruct2.put("logpb", this.a);
                    if (z) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    poiStruct2.put("event", obj2);
                }
            }
            this.d = r11.LJJLIIIJLLLLLLLZ();
            this.e = r11.LJLJL();
            this.f = r11.LJJLIIJ();
        }
        int i2 = this.mListQueryType;
        if (i2 != 1) {
            if (i2 == 4 && this.mData != 0) {
                if (r11 != 0 && !CollectionUtils.isEmpty(r11.getPoiList())) {
                    z2 = false;
                }
                this.mIsNewDataEmpty = z2;
                if (z2) {
                    ((SearchPOI) this.mData).setHasMore(false);
                    return;
                }
                ((SearchPOI) this.mData).getPoiList().addAll(r11.getPoiList());
                ((SearchPOI) this.mData).setHasMore(r11.isHasMore());
                ((SearchPOI) this.mData).setPage(r11.getPage());
                ((SearchPOI) this.mData).LJLLILLLL(r11.LJJZZI());
                ((SearchPOI) this.mData).LJLLJ(r11.LJLJJI());
                return;
            }
            return;
        }
        this.mData = r11;
    }
}
