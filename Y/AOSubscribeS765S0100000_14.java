package Y;

import X.C1E80;
import X.C2280521E7z;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.ECLiveCommerce;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class AOSubscribeS765S0100000_14 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Void> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS765S0100000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$2(AOSubscribeS765S0100000_14 aOSubscribeS765S0100000_14, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.onNext((WindowHybridTabDataListResponseDTO) aOSubscribeS765S0100000_14.l0);
        it.onComplete();
    }

    public static final void subscribe$0(AOSubscribeS765S0100000_14 aOSubscribeS765S0100000_14, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ECLiveABUtils.INSTANCE.getENABLE_CONVERTER_OPT()) {
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null) {
                iAdapterService.injectRoomControllerProviderV2(C1E80.LIZ);
            }
        } else {
            IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService2 != null) {
                iAdapterService2.injectRoomControllerProvider(C2280521E7z.LIZ);
            }
        }
        ECLiveCommerce.getCommerceService();
        Function1 function1 = (Function1) aOSubscribeS765S0100000_14.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public static final void subscribe$1(AOSubscribeS765S0100000_14 aOSubscribeS765S0100000_14, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aOSubscribeS765S0100000_14.l0);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        try {
            ECHybridListDTO eCHybridListDTO = (ECHybridListDTO) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, ECHybridListDTO.class);
            ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
            Intrinsics.checkNotNull(eCHybridListDTO);
            companion.getClass();
            emitter.onNext(ECHybridListDTO.Companion.LIZLLL(eCHybridListDTO, false, null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.he.WindowHybridListOperationPlugin$updateHybridList$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            emitter.onError(e);
        }
        emitter.onComplete();
    }
}
