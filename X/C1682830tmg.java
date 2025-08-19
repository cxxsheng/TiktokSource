package X;

import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tmg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682830tmg {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    public static void LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Integer numValueOf;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        AnchorInfo anchorInfo;
        Integer type;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        User author = aweme.getAuthor();
        if (author != null && author.roomId == 0) {
            if (aweme.getPoiStruct() != null || ((anchorInfo = aweme.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null && type.intValue() == 13010)) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    PoiStruct poiStruct = aweme.getPoiStruct();
                    if ((poiStruct == null || (poiExtJsonStruct = poiStruct.poiJsonStruct) == null || (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) == null || poiAnchorInfoExtra.getBizType() != 2) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (numValueOf = Integer.valueOf(awemeRawAdLIZIZ.getDouPlusType())) != null && numValueOf.intValue() == 2) {
                        PoiMobServiceImpl.LJJIJIL().LJIIIZ(aweme, "draw_ad", "head_sculpture");
                    }
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
        }
    }
}
