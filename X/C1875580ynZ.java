package X;

import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import com.bytedance.creationkit.domainservice.model.ILAFeatureInfoWrapper;
import com.bytedance.creationkit.domainservice.model.ILAScanResult;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.domainservice.model.VEFeatureInfoWrapper;
import com.ss.android.ttve.model.VEMomentsBimResult;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.FaceInfo;
import com.ss.ugc.aweme.pixelplastic.GenericFeatureMobParams;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ynZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875580ynZ {
    public static final FaceInfo LIZJ(List<MaterialFeatureBean> featureList) {
        Intrinsics.checkNotNullParameter(featureList, "featureList");
        FaceInfo faceInfo = FaceInfo.NON;
        Iterator<T> it = featureList.iterator();
        while (it.hasNext()) {
            FeatureInfo featureInfo = ((MaterialFeatureBean) it.next()).getVeFeatureInfoWrapper().getFeatureInfo();
            if (featureInfo != null) {
                VEMomentsBimResult.FaceFeature[] faceFeatureArr = featureInfo.faceFeatures;
                if (faceFeatureArr != null && faceFeatureArr.length != 0) {
                    return FaceInfo.YES;
                }
                faceInfo = FaceInfo.NO;
            }
        }
        return faceInfo;
    }

    public static final GenericFeatureMobParams LIZIZ(List<MaterialFeatureBean> featureList) {
        Intrinsics.checkNotNullParameter(featureList, "featureList");
        long extractFeatureDuration = 0;
        String str = "";
        boolean z = false;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        long duration = 0;
        long extractFeatureDuration2 = 0;
        long extractFrameDuration = 0;
        long duration2 = 0;
        long extractFrameDuration2 = 0;
        for (MaterialFeatureBean materialFeatureBean : featureList) {
            if (C1876350yoo.LIZ(materialFeatureBean)) {
                i5++;
            }
            if (C1876350yoo.LIZIZ(materialFeatureBean)) {
                i6++;
            }
            VEFeatureInfoWrapper veFeatureInfoWrapper = materialFeatureBean.getVeFeatureInfoWrapper();
            if (veFeatureInfoWrapper != null) {
                if (veFeatureInfoWrapper.getNeedExtract()) {
                    z = true;
                }
                if (veFeatureInfoWrapper.getFeatureInfo() != null) {
                    i++;
                }
                if (veFeatureInfoWrapper.isFromCache()) {
                    i2++;
                }
                if (veFeatureInfoWrapper.getExtractFeatureDuration() > extractFeatureDuration2) {
                    extractFeatureDuration2 = veFeatureInfoWrapper.getExtractFeatureDuration();
                }
                extractFeatureDuration += veFeatureInfoWrapper.getExtractFeatureDuration();
                if (veFeatureInfoWrapper.getExtractFrameDuration() > extractFrameDuration2) {
                    extractFrameDuration2 = veFeatureInfoWrapper.getExtractFrameDuration();
                }
                extractFrameDuration += veFeatureInfoWrapper.getExtractFrameDuration();
            }
            ILAFeatureInfoWrapper ilaFeatureInfoWrapper = materialFeatureBean.getIlaFeatureInfoWrapper();
            if (ilaFeatureInfoWrapper != null) {
                if (ilaFeatureInfoWrapper.getNeedILAC3300() && ilaFeatureInfoWrapper.getNeedILAClip128()) {
                    str = "clip128;C300";
                } else if (ilaFeatureInfoWrapper.getNeedILAC3300()) {
                    str = "C300";
                } else if (ilaFeatureInfoWrapper.getNeedILAClip128()) {
                    str = "clip128";
                }
                if (ilaFeatureInfoWrapper.isFromCache()) {
                    i4++;
                }
                List<ILAScanResult> scanResultList = ilaFeatureInfoWrapper.getScanResultList();
                if (scanResultList != null && !scanResultList.isEmpty()) {
                    i3++;
                }
                if (ilaFeatureInfoWrapper.getDuration() > duration2) {
                    duration2 = ilaFeatureInfoWrapper.getDuration();
                }
                duration += ilaFeatureInfoWrapper.getDuration();
            }
        }
        return new GenericFeatureMobParams(featureList.size(), z, i, i2, extractFeatureDuration / featureList.size(), extractFeatureDuration2, str, i3, i4, duration / featureList.size(), duration2, extractFrameDuration / featureList.size(), extractFrameDuration2, i5, i6);
    }

    public static final void LIZ(GenericFeatureMobParams genericFeatureMobParams, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(genericFeatureMobParams, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.appendParam("feature_material_count", genericFeatureMobParams.getMaterialCount());
        builder.appendParam("feature_ve_need", genericFeatureMobParams.getNeedVe() ? 1 : 0);
        builder.appendParam("feature_ve_result_count", genericFeatureMobParams.getVeResultCount());
        builder.appendParam("feature_ve_cache_count", genericFeatureMobParams.getVeCacheCount());
        builder.appendParam("feature_ve_duration_avg", genericFeatureMobParams.getVeDurationAvg());
        builder.appendParam("feature_ve_duration_max", genericFeatureMobParams.getVeDurationMax());
        builder.appendParam("feature_album_type", genericFeatureMobParams.getAlbumType());
        builder.appendParam("feature_album_result_count", genericFeatureMobParams.getAlbumResultCount());
        builder.appendParam("feature_c300_result_count", genericFeatureMobParams.getFeatureC300ResultCount());
        builder.appendParam("feature_clip128_result_count", genericFeatureMobParams.getFeatureClip128ResultCount());
        builder.appendParam("feature_album_cache_count", genericFeatureMobParams.getAlbumCacheCount());
        builder.appendParam("feature_album_duration_avg", genericFeatureMobParams.getAlbumDurationAvg());
        builder.appendParam("feature_album_duration_max", genericFeatureMobParams.getAlbumDurationMax());
        builder.appendParam("extract_ve_duration_max", genericFeatureMobParams.getVeExtractDurationMax());
        builder.appendParam("extract_ve_duration_avg", genericFeatureMobParams.getVeExtractDurationAvg());
    }
}
