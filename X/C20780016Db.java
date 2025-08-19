package X;

import Y.ACallableS13S1000000_31;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import com.ss.android.ugc.aweme.poi.utils.PoiBusinessAreaAwemeCacheController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20780016Db extends C0Z3G<Aweme, PoiAwemeFeedResponse> {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Long f;
    public int g;
    public final String h;
    public final int i;
    public final List<Aweme> j;
    public String k;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
        if (poiAwemeFeedResponse == null || poiAwemeFeedResponse.getHasMore() != 1) {
            return false;
        }
        return true;
    }

    public final void LJIIZILJ() {
        PoiBusinessAreaAwemeCacheController value = PoiBusinessAreaAwemeCacheController.LIZLLL.getValue();
        C20780616Dh c20780616Dh = new C20780616Dh();
        c20780616Dh.LIZ = this.a;
        c20780616Dh.LIZIZ = this.g;
        c20780616Dh.LIZJ = this.i;
        c20780616Dh.LIZLLL = this.b;
        c20780616Dh.LJ = this.k;
        String str = this.h;
        if (str != null && str.length() != 0) {
            c20780616Dh.LJFF = this.h;
        } else {
            c20780616Dh.LJI = this.c;
            c20780616Dh.LJII = this.d;
            c20780616Dh.LJIIIIZZ = this.e;
            c20780616Dh.LJIIIZ = this.f;
            SimpleLocationHelper.Companion.isLocationEnabled();
        }
        value.LIZ(new C20780116Dc(c20780616Dh), new InterfaceC20780916Dk() { // from class: X.16Df
            @Override // X.InterfaceC20780916Dk
            public final void onFail() {
            }

            @Override // X.InterfaceC20780916Dk
            public final void onSuccess(String feedResponse) {
                Intrinsics.checkNotNullParameter(feedResponse, "feedResponse");
                Task.callInBackground(new ACallableS13S1000000_31(feedResponse, 3)).continueWith(new C888750Yn0(this.LIZ.mHandler, 0), Task.UI_THREAD_EXECUTOR);
            }
        }, true);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ();
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ();
    }

    public C20780016Db(FeedParam param) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(param, "param");
        this.f = 0L;
        this.i = 20;
        this.j = new ArrayList();
        this.k = "";
        PoiFeedParam poiFeedParam = param.getPoiFeedParam();
        this.a = poiFeedParam.getSceneType();
        Integer nextCursor = poiFeedParam.getNextCursor();
        if (nextCursor != null) {
            iIntValue = nextCursor.intValue();
        } else {
            iIntValue = 0;
        }
        this.g = iIntValue;
        this.i = poiFeedParam.getPageCount();
        this.b = poiFeedParam.getPoiId();
        this.h = poiFeedParam.getExtraParams();
        this.c = poiFeedParam.getAwemeId();
        this.d = poiFeedParam.getBusinessId();
        this.e = poiFeedParam.getBusinessPoiId();
        this.f = poiFeedParam.getTotalVV();
        PoiBusinessAreaAwemeCacheController.LIZLLL.getValue().LIZ = new InterfaceC20780916Dk() { // from class: X.16De
            @Override // X.InterfaceC20780916Dk
            public final void onFail() {
            }

            @Override // X.InterfaceC20780916Dk
            public final void onSuccess(String feedResponse) {
                Intrinsics.checkNotNullParameter(feedResponse, "feedResponse");
                Task.callInBackground(new ACallableS13S1000000_31(feedResponse, 2)).continueWith(new C888750Yn0(this.LIZ.mHandler, 0), Task.UI_THREAD_EXECUTOR);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        String strLJJZ;
        boolean z;
        List<Aweme> listEmptyList;
        Iterator<Aweme> it;
        ?? r6 = (PoiAwemeFeedResponse) obj;
        if (r6 == 0 || (strLJJZ = r6.LJJZ()) == null) {
            strLJJZ = "";
        }
        this.k = strLJJZ;
        int nextCursor = 0;
        if (r6 != 0 && !r6.getAwemes().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            if (r6 != 0 && (it = r6.getAwemes().iterator()) != null) {
                while (it.hasNext()) {
                    Aweme next = it.next();
                    if (!isDataEmpty() && ((ArrayList) this.j).indexOf(next) >= 0) {
                        it.remove();
                    }
                }
            }
            List<Aweme> list = this.j;
            if (r6 != 0) {
                listEmptyList = r6.getAwemes();
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ((ArrayList) list).addAll(listEmptyList);
            this.mData = r6;
            if (r6 != 0) {
                nextCursor = r6.getNextCursor();
            }
            this.g = nextCursor;
            return;
        }
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
        if (poiAwemeFeedResponse != null) {
            poiAwemeFeedResponse.setHasMore(0);
        }
    }
}
