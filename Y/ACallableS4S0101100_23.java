package Y;

import X.C1002310c54;
import X.C1024810cfM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerMobUtils;
import com.ss.android.ugc.aweme.favorites.api.CloudGameApi;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ACallableS4S0101100_23 implements Callable {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS4S0101100_23 aCallableS4S0101100_23) {
        String str;
        int size;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        NearbyInnerMobUtils.InnerCacheCanUseReason innerCacheCanUseReason = (NearbyInnerMobUtils.InnerCacheCanUseReason) aCallableS4S0101100_23.l0;
        NearbyInnerMobUtils.InnerCacheCanUseReason innerCacheCanUseReason2 = NearbyInnerMobUtils.InnerCacheCanUseReason.SUCCESS;
        if (innerCacheCanUseReason == innerCacheCanUseReason2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("has_cache", str);
        NearbyInnerMobUtils.InnerCacheCanUseReason innerCacheCanUseReason3 = (NearbyInnerMobUtils.InnerCacheCanUseReason) aCallableS4S0101100_23.l0;
        if (innerCacheCanUseReason3 != innerCacheCanUseReason2) {
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, innerCacheCanUseReason3.getValue());
        }
        NearbyInnerCacheManager nearbyInnerCacheManager = NearbyInnerCacheManager.a;
        if (!NearbyInnerCacheManager.d) {
            size = 0;
        } else {
            size = NearbyInnerCacheManager.LIZLLL().size();
        }
        linkedHashMap.put("cache_pool_num", String.valueOf(size));
        linkedHashMap.put("index", String.valueOf(aCallableS4S0101100_23.i1));
        if (NearbyInnerMobUtils.LIZIZ && NearbyInnerMobUtils.LIZ != 0) {
            NearbyInnerMobUtils.LIZIZ = false;
            linkedHashMap.put("first_enter_duration", String.valueOf(aCallableS4S0101100_23.j2 - NearbyInnerMobUtils.LIZ));
        }
        C1002310c54.LIZJ("enter_nearby_inner_state", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS4S0101100_23 aCallableS4S0101100_23) {
        CloudGameApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(true).createBuilder(CommonConstants.LIZ).build().create(CloudGameApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        CloudGameApi cloudGameApi = (CloudGameApi) objCreate;
        String str = ((C1024810cfM) aCallableS4S0101100_23.l0).getmUid();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = ((C1024810cfM) aCallableS4S0101100_23.l0).getmSecUid();
        if (str3 != null) {
            str2 = str3;
        }
        return cloudGameApi.fetchCloudGameCollect(str, str2, aCallableS4S0101100_23.j2, aCallableS4S0101100_23.i1).get();
    }

    public ACallableS4S0101100_23(C1024810cfM c1024810cfM, long j, int i) {
        this.$t = i;
        this.l0 = c1024810cfM;
        this.j2 = j;
        this.i1 = 10;
    }

    public ACallableS4S0101100_23(NearbyInnerMobUtils.InnerCacheCanUseReason innerCacheCanUseReason, int i, long j, int i2) {
        this.$t = i2;
        this.l0 = innerCacheCanUseReason;
        this.i1 = i;
        this.j2 = j;
    }
}
