package Y;

import O.O;
import X.C1006140cBF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.functions.Consumer;

/* loaded from: classes17.dex */
public class AConsumerS278S0200000_23 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS278S0200000_23 aConsumerS278S0200000_23, Object obj) {
        NearbyCities.CityBean cityBean = (NearbyCities.CityBean) aConsumerS278S0200000_23.l0;
        NearbyPageType nearbyPageType = (NearbyPageType) aConsumerS278S0200000_23.l1;
        String json = "";
        if (cityBean != null) {
            try {
                json = GsonUtil.toJson(cityBean);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cit", "lam23cucit1", "java/lang/Exception", ProfileManager.VERSION);
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("poi_class_code", json);
                eventJsonBuilderNewBuilder.addValuePair("err_msg", O.C("saveCurrentCity:", e.getMessage()));
                C1006140cBF.LJIJ(eventJsonBuilderNewBuilder.build());
            }
        }
        C1006140cBF.LJIIZILJ(nearbyPageType).storeString("current_city", json);
    }

    public static final void accept$1(AConsumerS278S0200000_23 aConsumerS278S0200000_23, Object obj) {
        NearbyCities.CityBean cityBean = (NearbyCities.CityBean) aConsumerS278S0200000_23.l0;
        NearbyPageType nearbyPageType = (NearbyPageType) aConsumerS278S0200000_23.l1;
        String json = "";
        if (cityBean != null) {
            try {
                json = GsonUtil.toJson(cityBean);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cit", "lam23selcit2", "java/lang/Exception", ProfileManager.VERSION);
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("poi_class_code", json);
                eventJsonBuilderNewBuilder.addValuePair("err_msg", O.C("saveSelectCity:", e.getMessage()));
                C1006140cBF.LJIJ(eventJsonBuilderNewBuilder.build());
            }
        }
        C1006140cBF.LJIIZILJ(nearbyPageType).storeString("select_city", json);
    }

    public AConsumerS278S0200000_23(NearbyCities.CityBean cityBean, NearbyPageType nearbyPageType, int i) {
        this.$t = i;
        this.l0 = cityBean;
        this.l1 = nearbyPageType;
    }
}
