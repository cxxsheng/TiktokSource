package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import com.ss.android.ugc.aweme.poi.model.feed.NearbyPoiDetailCardData;
import com.ss.android.ugc.aweme.poi.nearby.card.MobHelper;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import org.json.JSONObject;

/* renamed from: X.0ola, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1489950ola extends AbstractC1011080cJD {
    public NearbyLifeCardStruct e;

    @Override // X.AbstractC1011080cJD
    public void T() {
    }

    public abstract void a0();

    public abstract void b0();

    @Override // X.AbstractC1011080cJD
    public void unBindSafe() {
        this.e = null;
    }

    public final String W() {
        Aweme aweme;
        AbstractC1011380cJh abstractC1011380cJh = this.d;
        if (abstractC1011380cJh != null && (aweme = abstractC1011380cJh.b) != null) {
            return aweme.getAid();
        }
        return null;
    }

    public final SimplePoiInfoStruct Y() {
        NearbyPoiDetailCardData nearbyPoiDetailCardDataX = X();
        if (nearbyPoiDetailCardDataX != null) {
            return nearbyPoiDetailCardDataX.getSimplePoiInfo();
        }
        return null;
    }

    public final PoiSpuStruct Z() {
        NearbyPoiDetailCardData nearbyPoiDetailCardDataX = X();
        if (nearbyPoiDetailCardDataX != null) {
            return nearbyPoiDetailCardDataX.getSpuInfo();
        }
        return null;
    }

    public final PoiBundle V() {
        String poiId;
        String reqId;
        PoiBundle poiBundle = new PoiBundle();
        SimplePoiInfoStruct simplePoiInfoStructY = Y();
        String str = "";
        if (simplePoiInfoStructY == null || (poiId = simplePoiInfoStructY.getPoiId()) == null) {
            poiId = "";
        }
        poiBundle.poiId = poiId;
        poiBundle.from = "homepage_fresh";
        poiBundle.enterMethod = "poi_card";
        HashMap map = new HashMap();
        Lazy lazy = MobHelper.LIZ;
        String strLIZLLL = MobHelper.LIZLLL(this.e);
        if (strLIZLLL != null) {
            str = strLIZLLL;
        }
        map.put("sort_id", str);
        poiBundle.multiPoiMobParam = map;
        HashMap<String, String> map2 = new HashMap<>();
        poiBundle.extraSessionParams = map2;
        JSONObject jSONObject = new JSONObject();
        NearbyLifeCardStruct nearbyLifeCardStruct = this.e;
        if (nearbyLifeCardStruct != null) {
            reqId = nearbyLifeCardStruct.getReqId();
        } else {
            reqId = null;
        }
        jSONObject.put("life_card_channel_req_id", reqId);
        map2.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        poiBundle.nearbyMobParams = new HashMap();
        C2401111IsM.LIZIZ.LJIJJLI().LIZIZ(null, "homepage_fresh", "enter_poi_detail", new ALambdaS965S0100000_28(poiBundle, 29));
        return poiBundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final NearbyPoiDetailCardData X() {
        String cardJson;
        Object objCreateFailure;
        NearbyLifeCardStruct nearbyLifeCardStruct = this.e;
        Object obj = null;
        if (nearbyLifeCardStruct == null) {
            return null;
        }
        NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
        int length = nearbyLifeCardTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i];
            if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                if (nearbyLifeCardType != NearbyLifeCardType.NOTHING && (cardJson = nearbyLifeCardStruct.getCardJson()) != null && cardJson.length() != 0) {
                    Object obj2 = (Serializable) nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                    if (obj2 != null) {
                        if (obj2 instanceof NearbyPoiDetailCardData) {
                            obj = obj2;
                        }
                        obj = (NearbyPoiDetailCardData) obj;
                    } else {
                        try {
                            objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct.getCardJson(), NearbyPoiDetailCardData.class);
                            if (objCreateFailure != null) {
                                nearbyLifeCardStruct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.car.poi192", "gpoidetcard", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (!Result.m1872isFailureimpl(objCreateFailure)) {
                            obj = objCreateFailure;
                        }
                        obj = (Serializable) obj;
                    }
                }
            } else {
                i++;
            }
        }
        return (NearbyPoiDetailCardData) obj;
    }

    @Override // X.AbstractC1011080cJD
    public void U(AbstractC1011380cJh abstractC1011380cJh) {
        NearbyLifeCardStruct nearbyLifeCardStruct;
        Aweme aweme;
        AbstractC1011380cJh abstractC1011380cJh2 = this.d;
        if (abstractC1011380cJh2 != null && (aweme = abstractC1011380cJh2.b) != null) {
            nearbyLifeCardStruct = aweme.getNearbyLifeCardStruct();
        } else {
            nearbyLifeCardStruct = null;
        }
        this.e = nearbyLifeCardStruct;
    }

    public final void c0(boolean z) {
        long j;
        SimplePoiInfoStruct simplePoiInfoStructY = Y();
        if (simplePoiInfoStructY != null) {
            if (z) {
                j = 1;
            } else {
                j = 0;
            }
            simplePoiInfoStructY.setCollectStatus(j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1011080cJD
    public void observeVM(Fragment fragment) {
        NearbyFeedCardVM nearbyFeedCardVM;
        QLiveData<Boolean> qLiveData;
        if (fragment != 0 && (fragment instanceof QViewModelOwner) && (nearbyFeedCardVM = (NearbyFeedCardVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(NearbyFeedCardVM.class)) != null && (qLiveData = nearbyFeedCardVM.a) != null) {
            qLiveData.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.0olb
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Boolean bool) {
                    if (bool.booleanValue()) {
                        AbstractC1489950ola abstractC1489950ola = this.a;
                        abstractC1489950ola.a0();
                        C2401111IsM.LIZIZ.LLLLLILLIL().LJIIIIZZ(System.currentTimeMillis(), abstractC1489950ola.W());
                        return;
                    }
                    this.a.b0();
                }
            });
        }
    }
}
