package X;

import bolts.Task;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.commodity.absettings.SearchDynamicGuaranteeCommodity;
import com.ss.android.ugc.aweme.discover.commodity.api.InstantInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.op.tasks.SearchBulletResourceLoaderTask;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0ZJU, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZJU extends C0ZJR {
    public String w;

    @Override // X.C0ZJR
    public final int LJJIJL() {
        return 22;
    }

    public C0ZJU() {
        this.w = "";
        String address$default = IECSearchAddressService.DefaultImpls.getAddress$default(ECSearchAddressService.INSTANCE, null, "a1128.b97426.c0.d0", "xiaodian.supermarket_pop", 1, null);
        this.w = address$default == null ? this.w : address$default;
    }

    @Override // X.C0ZJR, X.AbstractC897210Z1o
    /* renamed from: LJJII */
    public final /* bridge */ /* synthetic */ void handleData(ISearchBusinessModel iSearchBusinessModel) {
        handleData((SearchCommodityAggregateResponse) iSearchBusinessModel);
    }

    @Override // X.C0ZJR, X.AbstractC897210Z1o, X.C0G80
    public final /* bridge */ /* synthetic */ void handleData(Object obj) {
        handleData((SearchCommodityAggregateResponse) obj);
    }

    @Override // X.C0ZJR
    /* renamed from: LJJIZ */
    public final void handleData(SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
        InstantInfo instantInfo;
        String instantAddress;
        super.handleData(searchCommodityAggregateResponse);
        if (searchCommodityAggregateResponse != null && (instantInfo = searchCommodityAggregateResponse.getInstantInfo()) != null && (instantAddress = instantInfo.getInstantAddress()) != null && !Intrinsics.areEqual(this.w, instantAddress)) {
            IECSearchAddressService.DefaultImpls.setAddress$default(ECSearchAddressService.INSTANCE, instantAddress, 0, false, 6, null);
            this.w = instantAddress;
        }
    }

    @Override // X.C0ZJR, X.AbstractC1023460cdB
    public final void refreshList(Object... params) throws JSONException {
        String enterFromSecond;
        Intrinsics.checkNotNullParameter(params, "params");
        C1184950gpe.LIZJ(22, this.b, LJIJJ(params), true, false);
        String strLJIJJ = LJIJJ(params);
        String str = this.i;
        String strLJJ = LJJ();
        int iLJJIJIL = C0ZJR.LJJIJIL(params);
        String str2 = this.q;
        SearchEnterParam searchEnterParam = this.l;
        if (searchEnterParam != null) {
            enterFromSecond = searchEnterParam.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        LJJJJIZL(strLJIJJ, 0, str, strLJJ, null, iLJJIJIL, str2, enterFromSecond);
        this.k = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0ZJR, X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) throws JSONException {
        String enterFromSecond;
        Intrinsics.checkNotNullParameter(params, "params");
        C1184950gpe.LIZJ(22, this.b, LJIJJ(params), false, false);
        int cursor = ((SearchCommodityAggregateResponse) this.mData).getCursor();
        String strLJIJJ = LJIJJ(params);
        String str = this.i;
        String strLJJ = LJJ();
        String strLJJI = LJJI();
        int iLJJIJIL = C0ZJR.LJJIJIL(params);
        String str2 = this.q;
        SearchEnterParam searchEnterParam = this.l;
        if (searchEnterParam != null) {
            enterFromSecond = searchEnterParam.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        LJJJJIZL(strLJIJJ, cursor, str, strLJJ, strLJJI, iLJJIJIL, str2, enterFromSecond);
    }

    public final void LJJJJJ(Integer num, String str, boolean z) {
        String strBuildAddress;
        if (str != null && num != null) {
            strBuildAddress = ECSearchAddressService.INSTANCE.buildAddress(str, num.intValue());
        } else {
            strBuildAddress = null;
        }
        IECSearchAddressService.DefaultImpls.setAddress$default(ECSearchAddressService.INSTANCE, strBuildAddress, z ? 1 : 0, false, 4, null);
        if (strBuildAddress == null) {
            strBuildAddress = this.w;
        }
        this.w = strBuildAddress;
    }

    public final void LJJJJIZL(String str, int i, String str2, String str3, String str4, int i2, String str5, String str6) {
        C1181640gkJ c1181640gkJ = (C1181640gkJ) C0ZJR.LJJIIZI(this, i, 1, str, str2, str3, str4, i2, str5, str6, null, null, null, null, Integer.valueOf(C0ZJW.LIZ()), null, 24064);
        Task<BaseResponse> taskLIZ = c1181640gkJ.LIZ("ecom_instant", this.w);
        this.c = c1181640gkJ;
        if (((Number) SearchDynamicGuaranteeCommodity.LIZ.getValue()).intValue() == 1) {
            if (taskLIZ != null) {
                taskLIZ = taskLIZ.continueWithTask(new SearchBulletResourceLoaderTask(this.b));
            } else {
                return;
            }
        }
        if (taskLIZ != null) {
            taskLIZ.continueWith(new C888740Ymz(this.mHandler));
        }
    }
}
