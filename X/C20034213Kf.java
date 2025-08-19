package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20034213Kf {
    public static final boolean LIZ(Aweme aweme) {
        Integer numValueOf;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        PoiStruct poiAnchorStructV2;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        try {
            CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
            if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
                numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct.type);
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (13010 == numValueOf.intValue() || 13012 == numValueOf.intValue()) {
                    return true;
                }
                if (2 == numValueOf.intValue() && (poiAnchorStructV2 = aweme.getPoiAnchorStructV2()) != null && (poiAnchorStructV2.isCommerceIntention || ((poiExtJsonStruct = poiAnchorStructV2.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null && poiItemAnchorInfo.isCommerceIntention()))) {
                    return true;
                }
            }
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ != null && (roomSpecificSceneTypeInfo = roomLIZ.sceneTypeInfo) != null) {
                if (roomSpecificSceneTypeInfo.isLife()) {
                    return true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.luckybird.pen1.ut.AwemeExtKt", "isLifeVV", "java/lang/Throwable", ProfileManager.VERSION);
            C1137170faa.LIZ(6, "isLifeVV", "isLifeVV err=" + th);
        }
        return false;
    }
}
