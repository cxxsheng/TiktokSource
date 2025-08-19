package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2BffRequestParam;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2CommonRequestParams;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2BffExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bOD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975740bOD {
    @JvmStatic
    public static NearbyC2CommonRequestParams LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        NearbyC2CommonRequestParams nearbyC2CommonRequestParams = new NearbyC2CommonRequestParams();
        block.invoke(nearbyC2CommonRequestParams);
        return nearbyC2CommonRequestParams;
    }

    public static String LIZIZ(NearbyPageType pageType) {
        String str;
        C8162030r c8162030r;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        HashMap map = new HashMap();
        if (GrouponTopToolEntranceExp.LIZIZ(pageType)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("homepage_version", str);
        C975740bOD c975740bOD = NearbyC2CommonRequestParams.Companion;
        NearbyPageType pageType2 = NearbyPageType.TAB_GROUP_BUY;
        c975740bOD.getClass();
        Intrinsics.checkNotNullParameter(pageType2, "pageType");
        C8162030r c8162030r2 = NearbyC2BffExp.LIZ;
        if (((C8162030r) NearbyC2BffExp.LIZIZ.getValue()).LIZ() == 1 && 1 != 0 && ((C8162030r) NearbyC2BffExp.LIZIZ.getValue()).LIZ() == 1 && (c8162030r = (C8162030r) NearbyC2BffExp.LIZIZ.getValue()) != null) {
            map.put("bff_config", new NearbyC2BffRequestParam(c8162030r.LIZ(), c8162030r.LIZIZ()));
        }
        if (C1000490c28.LIZJ()) {
            map.put("groupon_pad_fold_adapt", 1);
        }
        return C021S.LJIIIIZZ(map);
    }
}
