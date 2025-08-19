package Y;

import X.C1532150pre;
import X.C603190NeU;
import X.C603310Neg;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkHelper;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.store.tabkit.brandmall.TabkitPrefetch;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.AFLambdaS427S0000000_14;

/* loaded from: classes7.dex */
public class ACallableS5S1000000_14 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS5S1000000_14 aCallableS5S1000000_14) {
        ECHybridItemDataShrinkHelper.Companion companion = ECHybridItemDataShrinkHelper.LIZLLL;
        Set of = SetsKt__SetsJVMKt.setOf(aCallableS5S1000000_14.s0);
        AFLambdaS427S0000000_14 aFLambdaS427S0000000_14 = AFLambdaS427S0000000_14.get$arr$(1);
        companion.getClass();
        ECHybridItemDataShrinkHelper.Companion.LIZIZ(of, aFLambdaS427S0000000_14);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS5S1000000_14 aCallableS5S1000000_14) {
        String strLIZ;
        GeckoClient geckoClientFromRegister;
        if (!GeckoUtils.isGeckoBundleExists(aCallableS5S1000000_14.s0) && (geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister((strLIZ = C1532150pre.LJ.LIZ()))) != null) {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CheckRequestBodyModel.TargetChannel(aCallableS5S1000000_14.s0));
            map.put(strLIZ, arrayList);
            geckoClientFromRegister.checkUpdateMulti((String) null, map);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS5S1000000_14 aCallableS5S1000000_14) {
        C603190NeU c603190NeU;
        List<C603310Neg> listLIZ;
        boolean z;
        IExternalHybridServiceAdapter iExternaHybridService;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (iExternaHybridService = iAdapterService.getIExternaHybridService()) != null) {
            iExternaHybridService.initAnnie();
        }
        Map<String, Long> map = TabkitPrefetch.LIZ;
        Map map2 = (Map) TabkitPrefetch.LIZIZ.getValue();
        if (map2 != null && (c603190NeU = (C603190NeU) map2.get(aCallableS5S1000000_14.s0)) != null && (listLIZ = c603190NeU.LIZ()) != null) {
            for (C603310Neg c603310Neg : listLIZ) {
                ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
                String strLIZIZ = c603310Neg.LIZIZ();
                Integer numLIZJ = c603310Neg.LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                eCLiveHybridUtil.getClass();
                ECLiveHybridUtil.LJFF(strLIZIZ, z);
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public ACallableS5S1000000_14(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
