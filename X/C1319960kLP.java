package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319960kLP {
    public static final /* synthetic */ int LIZ = 0;

    public static HotSpotBoardTabStruct LIZIZ(HotSpotParam hotSpotParam) {
        Intrinsics.checkNotNullParameter(hotSpotParam, "hotSpotParam");
        HotSpotBoardTabStruct hotSpotBoardTabStruct = new HotSpotBoardTabStruct();
        hotSpotBoardTabStruct.setMBoardType(hotSpotParam.boardType);
        hotSpotBoardTabStruct.setMBoardSubType(hotSpotParam.boardSubType);
        return hotSpotBoardTabStruct;
    }

    public static String LIZ(FeedParam feedParam, HotSpotParam hotSpotParam) {
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(hotSpotParam, "hotSpotParam");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (TextUtils.equals(hotSpotParam.getNewNearByFrom(), "homepage_fresh")) {
            strLJIIJJI = C1006140cBF.LJIIJJI();
            String strLIZJ = C1006140cBF.LIZJ();
            if (StringUtilsKt.isNonNullOrEmpty(strLJIIJJI)) {
                Intrinsics.checkNotNull(strLJIIJJI);
            } else {
                strLJIIJJI = strLIZJ;
            }
        } else {
            strLJIIJJI = "";
        }
        if (TextUtils.isEmpty(strLJIIJJI)) {
            String cityCode = hotSpotParam.getCityCode();
            if (cityCode == null) {
                String strLIZJ2 = C1006140cBF.LIZJ();
                Intrinsics.checkNotNullExpressionValue(strLIZJ2, "getCurrentCityCode(...)");
                return strLIZJ2;
            }
            return cityCode;
        }
        return strLJIIJJI;
    }
}
