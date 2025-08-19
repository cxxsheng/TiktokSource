package X;

import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.paramsprocess.AbsGrassParams;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.MallCarryType;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.TomallSourceType;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.VideoType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuideEventParamsKey;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ci3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026480ci3 extends AbsGrassParams {
    public final C1026620ciH LIZLLL;
    public final String LJ;

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.paramsprocess.AbsGrassParams
    public final Map<String, String> LJFF() {
        Long lLJIL;
        int awemeType;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String value = BusinessTabLandGuideEventParamsKey.KEY_ECOM_CONTENT_TYPE.getValue();
        C1026570ciC c1026570ciC = this.LIZLLL.LIZJ;
        if (c1026570ciC != null) {
            lLJIL = c1026570ciC.LJIL();
        } else {
            lLJIL = null;
        }
        Aweme aweme = this.LIZLLL.LIZ;
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        } else {
            awemeType = -1;
        }
        linkedHashMap.put(value, AbsGrassParams.LJIILL(awemeType, lLJIL));
        linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_CONTENT_RECOMMEND_BEHAVIOR_LEVEL.getValue(), MallCarryType.NO_CARRY.getType());
        linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_PRODUCT_POTENTIAL_BEHAVIOR_LEVEL.getValue(), LJIIIZ());
        linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_TOMALL_SOURCE.getValue(), TomallSourceType.NO_CARRY.getType());
        C1026570ciC c1026570ciC2 = this.LIZLLL.LIZJ;
        if (c1026570ciC2 != null) {
            Long lLJIL2 = c1026570ciC2.LJIL();
            long type = VideoType.CONFIG_VIDEO.getType();
            if (lLJIL2 != null && lLJIL2.longValue() == type) {
                String value2 = BusinessTabLandGuideEventParamsKey.KEY_ACTIVITY_ID.getValue();
                String strLIZ = this.LIZLLL.LIZJ.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                linkedHashMap.put(value2, strLIZ);
            }
        }
        linkedHashMap.putAll(AbsGrassParams.LJI());
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1026480ci3(C1026620ciH params, String jumpMallMethodType) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(jumpMallMethodType, "jumpMallMethodType");
        this.LIZLLL = params;
        this.LJ = jumpMallMethodType;
    }
}
