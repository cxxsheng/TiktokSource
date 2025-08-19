package Y;

import X.C1511300pK1;
import X.C1GSS;
import X.C2340031Gc2;
import X.C2340471Gck;
import X.C2341361GeB;
import X.C2342261Gfd;
import X.C2342951Ggk;
import android.app.Activity;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.utils.ToastUtils;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.bean.ServerTimeExtra;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.model.AutoCollectCouponResponse;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class AConsumerS78S1200000_51 implements Consumer {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS78S1200000_51 aConsumerS78S1200000_51, Object obj) {
        String toastMsg;
        String strLIZIZ;
        AutoCollectCouponResponse autoCollectCouponResponse = (AutoCollectCouponResponse) obj;
        if (autoCollectCouponResponse != null) {
            toastMsg = autoCollectCouponResponse.getToastMsg();
        } else {
            toastMsg = null;
        }
        if (C2340471Gck.LIZJ(toastMsg)) {
            Lazy lazy = ToastUtils.LIZ;
            Activity activity = ((C2342951Ggk) aConsumerS78S1200000_51.l1).b;
            if (autoCollectCouponResponse == null || (strLIZIZ = autoCollectCouponResponse.getToastMsg()) == null) {
                strLIZIZ = C2340471Gck.LIZIZ(R.string.__res_0x7f115273);
            }
            ToastUtils.LIZ(activity, strLIZIZ, 1);
        }
        ((C2342951Ggk) aConsumerS78S1200000_51.l1).LIZLLL(aConsumerS78S1200000_51.s0, (Map) aConsumerS78S1200000_51.l2);
        List<Map<String, String>> logExtraList = autoCollectCouponResponse.getLogExtraList();
        if (logExtraList != null) {
            C2342951Ggk c2342951Ggk = (C2342951Ggk) aConsumerS78S1200000_51.l1;
            Iterator<T> it = logExtraList.iterator();
            while (it.hasNext()) {
                C2340031Gc2.LIZIZ(c2342951Ggk.a, "card", "card", "3004", null, null, (Map) it.next());
            }
        }
    }

    public static final void accept$1(AConsumerS78S1200000_51 aConsumerS78S1200000_51, Object obj) {
        String toastMsg;
        String strLIZIZ;
        AutoCollectCouponResponse autoCollectCouponResponse = (AutoCollectCouponResponse) obj;
        if (autoCollectCouponResponse != null) {
            toastMsg = autoCollectCouponResponse.getToastMsg();
        } else {
            toastMsg = null;
        }
        if (C2340471Gck.LIZJ(toastMsg)) {
            Lazy lazy = ToastUtils.LIZ;
            Activity activity = ((C2342951Ggk) aConsumerS78S1200000_51.l1).b;
            if (autoCollectCouponResponse == null || (strLIZIZ = autoCollectCouponResponse.getToastMsg()) == null) {
                strLIZIZ = C2340471Gck.LIZIZ(R.string.__res_0x7f115273);
            }
            ToastUtils.LIZ(activity, strLIZIZ, 1);
        }
        ((C2342951Ggk) aConsumerS78S1200000_51.l1).LIZJ(aConsumerS78S1200000_51.s0, (Map) aConsumerS78S1200000_51.l2);
        List<Map<String, String>> logExtraList = autoCollectCouponResponse.getLogExtraList();
        if (logExtraList != null) {
            C2342951Ggk c2342951Ggk = (C2342951Ggk) aConsumerS78S1200000_51.l1;
            Iterator<T> it = logExtraList.iterator();
            while (it.hasNext()) {
                C2340031Gc2.LIZIZ(c2342951Ggk.a, "card", "button", "3004", null, null, (Map) it.next());
            }
        }
    }

    public static final void accept$2(AConsumerS78S1200000_51 aConsumerS78S1200000_51, Object obj) {
        List<LiveGoodsShelvesCard> card_list;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        MutableLiveData<Boolean> mutableLiveData;
        C2341361GeB c2341361GeB;
        String str;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl12;
        MutableLiveData<LiveGoodsShelvesResponse> mutableLiveData2;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl13;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl14;
        MutableLiveData<Boolean> mutableLiveData3;
        Integer num;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = (LiveGoodsShelvesResponse) obj;
        ((C2341361GeB) aConsumerS78S1200000_51.l1).LJIIIIZZ = false;
        if (liveGoodsShelvesResponse.getStatus_code() == 0 && (card_list = liveGoodsShelvesResponse.getCard_list()) != null && !card_list.isEmpty()) {
            liveGoodsShelvesResponse.setDataType(2);
            ((C2341361GeB) aConsumerS78S1200000_51.l1).LJI(liveGoodsShelvesResponse);
            try {
                num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "life_live_cache_notify_list");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.lif28", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (num != null) {
                if (num.intValue() == 1) {
                    if (((C2341361GeB) aConsumerS78S1200000_51.l1).LJIIL(aConsumerS78S1200000_51.s0) && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(aConsumerS78S1200000_51.s0)) != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.d) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (str = (c2341361GeB = (C2341361GeB) aConsumerS78S1200000_51.l1).LJI) != null) {
                        String str2 = aConsumerS78S1200000_51.s0;
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(str2);
                        if (liveLocalLifeViewModelLIZ2 != null && (liveGoodsShelvesViewModelDl14 = liveLocalLifeViewModelLIZ2.dl1(1)) != null && (mutableLiveData3 = liveGoodsShelvesViewModelDl14.d) != null) {
                            mutableLiveData3.postValue(Boolean.FALSE);
                        }
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(str2);
                        if (liveLocalLifeViewModelLIZ3 != null && (liveGoodsShelvesViewModelDl13 = liveLocalLifeViewModelLIZ3.dl1(1)) != null) {
                            liveGoodsShelvesViewModelDl13.ol1(str, c2341361GeB.LIZ, new C1GSS(), 0, 2);
                        }
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C1511300pK1.LIZ(str2);
                        if (liveLocalLifeViewModelLIZ4 != null && (liveGoodsShelvesViewModelDl12 = liveLocalLifeViewModelLIZ4.dl1(1)) != null && (mutableLiveData2 = liveGoodsShelvesViewModelDl12.b) != null) {
                            mutableLiveData2.postValue(liveGoodsShelvesResponse);
                        }
                    }
                }
            }
            HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_shelf_api_success");
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ5 = C1511300pK1.LIZ(aConsumerS78S1200000_51.s0);
            if (liveLocalLifeViewModelLIZ5 != null) {
                liveLocalLifeViewModelLIZ5.A = liveGoodsShelvesResponse.getPerfLog();
            }
        }
        String str3 = "0";
        if (liveGoodsShelvesResponse.getStatus_code() == 0) {
            C2341361GeB c2341361GeB2 = (C2341361GeB) aConsumerS78S1200000_51.l1;
            int status_code = liveGoodsShelvesResponse.getStatus_code();
            C1GSS c1gss = new C1GSS();
            String str4 = (String) ((Map) aConsumerS78S1200000_51.l2).get("from");
            if (str4 != null) {
                str3 = str4;
            }
            ServerTimeExtra extra = liveGoodsShelvesResponse.getExtra();
            if (c2341361GeB2.LJFF > 0) {
                C2342261Gfd.LIZLLL(SystemClock.elapsedRealtime() - c2341361GeB2.LJFF, "success", status_code, null, false, c1gss.LIZ, "live_shelf_preload", str3, extra, null, null, null, 3592);
                c2341361GeB2.LJFF = 0L;
                return;
            }
            return;
        }
        C2341361GeB c2341361GeB3 = (C2341361GeB) aConsumerS78S1200000_51.l1;
        int status_code2 = liveGoodsShelvesResponse.getStatus_code();
        String status_msg = liveGoodsShelvesResponse.getStatus_msg();
        C1GSS c1gss2 = new C1GSS();
        String str5 = (String) ((Map) aConsumerS78S1200000_51.l2).get("from");
        if (str5 != null) {
            str3 = str5;
        }
        c2341361GeB3.LJIILIIL(status_code2, status_msg, c1gss2, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AConsumerS78S1200000_51(Object obj, C2342951Ggk c2342951Ggk, String str, Map<String, String> map) {
        this.$t = map;
        this.l1 = obj;
        this.s0 = c2342951Ggk;
        this.l2 = str;
    }
}
