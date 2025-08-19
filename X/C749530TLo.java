package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch;
import com.ss.android.ugc.aweme.property.VideoQualitySetting;
import com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0TLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749530TLo {
    public static C0TMH LIZ(InfiniPackData packData) {
        Intrinsics.checkNotNullParameter(packData, "packData");
        C0TMH c0tmhLIZJ = LIZJ(packData);
        if (c0tmhLIZJ != null) {
            return c0tmhLIZJ;
        }
        return C0TMG.LIZ(C0TSR.LIZ(packData), packData.getSyntheticData(), TuplesKt.to(400, 400), C0TSR.LIZIZ(packData));
    }

    public static C0TMH LIZJ(InfiniPackData infiniPackData) {
        if (infiniPackData.getSyntheticData().is4To3Mode()) {
            return C0TMG.LIZIZ(infiniPackData);
        }
        if (infiniPackData.getSyntheticData().is1To1Mode()) {
            Pair pair = TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getRotatedHeight()));
            if (infiniPackData.getSyntheticData().is1To1Mode()) {
                int iIntValue = ((Number) pair.getFirst()).intValue();
                int iIntValue2 = ((Number) pair.getSecond()).intValue();
                if (iIntValue / iIntValue2 < 1.0f) {
                    iIntValue2 = iIntValue;
                }
                return new C0TMH(TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), pair);
            }
            return null;
        }
        return null;
    }

    public static C0TMH LIZIZ(InfiniPackData packData) {
        String strOptString;
        String strLivePhotoImageVESynthesisSettings;
        Pair<Integer, Integer> pairLIZIZ;
        Intrinsics.checkNotNullParameter(packData, "packData");
        C0TMH c0tmhLIZJ = LIZJ(packData);
        if (c0tmhLIZJ != null) {
            return c0tmhLIZJ;
        }
        Pair<Integer, Integer> pairLIZ = C0TSR.LIZ(packData);
        InfiniPackSyntheticData syntheticData = packData.getSyntheticData();
        Pair pair = TuplesKt.to(400, 400);
        if (!InfiniPackDataReviewerExtKt.LJJJLIIL(packData)) {
            pairLIZIZ = C0TSR.LIZIZ(packData);
        } else {
            String imageSize = StudioLivePhotoCompileSwitch.LIZ().getImageSize();
            if (imageSize != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(imageSize)) {
                strOptString = StudioLivePhotoCompileSwitch.LIZ().getImageSize();
            } else {
                VideoQualityStrategy videoQualityStrategyLIZ = VideoQualitySetting.LIZ();
                if (videoQualityStrategyLIZ != null && (strLivePhotoImageVESynthesisSettings = videoQualityStrategyLIZ.livePhotoImageVESynthesisSettings()) != null) {
                    try {
                        strOptString = new JSONObject(strLivePhotoImageVESynthesisSettings).optString("def_size");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.str.InfiniWYSWYGSamplingSizeKt", "getLivePhotoImageDownSamplingSize", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    strOptString = null;
                }
            }
            C1G59.LIZJ(C749540TLp.LIZIZ, O.C("InfiniWYSWYGSamplingSize#getLivePhotoImageDownSamplingSize:size=", strOptString));
            int[] iArrLJIIL = C704590Rde.LJIIL(strOptString);
            if (iArrLJIIL != null) {
                pairLIZIZ = TuplesKt.to(Integer.valueOf(iArrLJIIL[0]), Integer.valueOf(iArrLJIIL[1]));
            } else {
                pairLIZIZ = C0TSR.LIZIZ(packData);
            }
        }
        return C0TMG.LIZ(pairLIZ, syntheticData, pair, pairLIZIZ);
    }
}
