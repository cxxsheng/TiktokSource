package X;

import Y.AContinuationS308S0200000_23;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.ss.android.ugc.aweme.basicmodule.location.samecity.api.PoiSameCityActiveApi;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;

/* renamed from: X.0bQ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC976890bQ4 extends AbstractC976330bPA {
    public static final /* synthetic */ int j = 0;
    public NearbyCities.CityBean b;
    public int c;
    public boolean d;
    public boolean e;
    public String f;
    public String g;
    public boolean h;
    public final MutableLiveData<NearbyCities.CityBean> a = new MutableLiveData<>();
    public final MutableLiveData<C973460bKX> i = new MutableLiveData<>();

    public int Zk1() {
        return 0;
    }

    public final Map<String, Object> bl1() {
        String strLJIIL;
        String name;
        String strLIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("load_brush", Integer.valueOf(al1(FeedTab.RECOMMEND.getTabId())));
        linkedHashMap.put("page_type", Integer.valueOf(getPageType().getServerCode()));
        linkedHashMap.put("enter_from", C979750bUg.LJIIJ(getPageType()));
        if (TextUtils.isEmpty(C1006140cBF.LJIIL(getPageType()))) {
            strLJIIL = C1006140cBF.LIZLLL(getPageType());
        } else {
            strLJIIL = C1006140cBF.LJIIL(getPageType());
        }
        NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(getPageType());
        if (cityBeanLJIIJ == null || (name = cityBeanLJIIJ.getName()) == null) {
            name = "";
        }
        C979700bUb c979700bUbLJIIJJI = C989900bl3.LJIIJJI(getPageType());
        String strLIZ2 = null;
        if (c979700bUbLJIIJJI != null && (strLIZ = c979700bUbLJIIJJI.LIZ("roam_city_name", name)) != null) {
            name = strLIZ;
        }
        linkedHashMap.put("roam_city_name", name);
        C979700bUb c979700bUbLJIIJJI2 = C989900bl3.LJIIJJI(getPageType());
        if (c979700bUbLJIIJJI2 != null) {
            strLIZ2 = c979700bUbLJIIJJI2.LIZ("city", strLJIIL);
        }
        Intrinsics.checkNotNullParameter(strLJIIL, "default");
        if (strLIZ2 != null) {
            strLJIIL = strLIZ2;
        }
        linkedHashMap.put("city", strLJIIL);
        return linkedHashMap;
    }

    public int al1(int i) {
        return this.c;
    }

    @Override // X.AbstractC976330bPA
    public void initPageType(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        setPageType(pageType);
    }

    public final void cl1(InterfaceC973680bKt c2Context) {
        String str;
        String name;
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.homepage.NearbyC2CommonRequestViewModel$getProvide$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
        NearbyPageType pageType = getPageType();
        PoiSameCityActiveApi.PoiSameCityActiveRetrofitApi poiSameCityActiveRetrofitApi = PoiSameCityActiveApi.LIZ;
        String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter).second;
        boolean zIsLocationEnabled = SimpleLocationHelper.isLocationEnabled();
        boolean zZ7 = C2401111IsM.LIZIZ.z7();
        NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(pageType);
        if (cityBeanLJIIJ != null) {
            name = cityBeanLJIIJ.getName();
            str = cityBeanLJIIJ.roamCityCode;
        } else {
            str = null;
            name = null;
        }
        Task<PoiSameCityActiveResponse> poiSameCityActive = PoiSameCityActiveApi.LIZ.getPoiSameCityActive(str2, zIsLocationEnabled ? 1 : 0, Boolean.valueOf(zZ7), name, str);
        if (poiSameCityActive != null) {
            poiSameCityActive.continueWith(new AContinuationS308S0200000_23(this, c2Context, 0), Task.UI_THREAD_EXECUTOR);
        }
    }

    public Object Yk1(InterfaceC973680bKt interfaceC973680bKt, int i, C973590bKk c973590bKk, C973650bKq c973650bKq, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
