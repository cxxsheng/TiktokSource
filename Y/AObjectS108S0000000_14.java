package Y;

import X.C1E80;
import X.C2280521E7z;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class AObjectS108S0000000_14 implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public AObjectS108S0000000_14(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS108S0000000_14 aObjectS108S0000000_14, Object obj) {
        ((IAdapterService) obj).injectMessage();
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS108S0000000_14 aObjectS108S0000000_14, Object obj) {
        boolean z;
        IAdapterService iAdapterService = (IAdapterService) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("iAdapterService not null: ");
        if (iAdapterService != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "ECLiveCommerceService", false);
        if (iAdapterService != null) {
            if (ECLiveABUtils.INSTANCE.getENABLE_CONVERTER_OPT()) {
                iAdapterService.injectRoomControllerProviderV2(C1E80.LIZ);
                return null;
            }
            iAdapterService.injectRoomControllerProvider(C2280521E7z.LIZ);
            return null;
        }
        return null;
    }
}
