package X;

import bolts.Task;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.api.PoiRankApi$PoiRankRetrofitApi;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFilterResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0FxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410970FxE extends C0Z3G<C410980FxF, PoiRankFilterResponse> implements C0LMX {
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        return LJIIZILJ(getItems());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<C410980FxF> getItems() {
        T t2 = this.mData;
        if (t2 != 0) {
            return ((PoiRankFilterResponse) t2).LJJLIIIJLJLI();
        }
        return null;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 6) {
            return true;
        }
        return false;
    }

    public static List<Aweme> LJIIZILJ(List<C410980FxF> list) {
        Aweme awemeLIZ;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        for (C410980FxF c410980FxF : list) {
            if (c410980FxF != null && (awemeLIZ = c410980FxF.LIZ()) != null) {
                SimplePoiInfoStruct simplePoiInfoStructLIZIZ = c410980FxF.LIZIZ();
                simplePoiInfoStructLIZIZ.setIndex(String.valueOf(i));
                awemeLIZ.setSimplePoiInfoStruct(simplePoiInfoStructLIZIZ);
                arrayList.add(awemeLIZ);
                i++;
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... objArr) {
        boolean zIsLocationEnabled = SimpleLocationHelper.isLocationEnabled();
        ((PoiRankApi$PoiRankRetrofitApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PoiRankApi$PoiRankRetrofitApi.class)).getPoiRankFilter(zIsLocationEnabled ? 1 : 0, 10, 0, (String) objArr[0], (String) objArr[1], (String) objArr[2], ((Integer) objArr[3]).intValue(), (String) objArr[4], (String) objArr[5]).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
        return true;
    }
}
