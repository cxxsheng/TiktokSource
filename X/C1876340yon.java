package X;

import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import com.bytedance.creationkit.domainservice.model.ILAC3300;
import com.bytedance.creationkit.domainservice.model.ILAClip128;
import com.bytedance.creationkit.domainservice.model.ILAClip12830M;
import com.bytedance.creationkit.domainservice.model.ILAScanResult;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.RollRecoveryEntry;
import com.ss.android.ttve.model.VEMomentsBimResult;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876340yon {
    public final Asset LIZ;
    public final Map<String, Object> LIZIZ;

    public final void LJFF() {
        Triple triple;
        VEUtils.VEVideoFileInfo videoFileInfo;
        Map<String, Object> map = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.LIZ.isVideo() && (videoFileInfo = VEUtils.getVideoFileInfo(this.LIZ.getResourcePath())) != null) {
            triple = new Triple(Integer.valueOf(videoFileInfo.rotation), Integer.valueOf(videoFileInfo.height), Integer.valueOf(videoFileInfo.width));
        } else {
            triple = new Triple(Integer.valueOf(this.LIZ.getOrientation()), Integer.valueOf(this.LIZ.getHeight()), Integer.valueOf(this.LIZ.getWidth()));
        }
        int iIntValue = ((Number) triple.getFirst()).intValue();
        int iIntValue2 = ((Number) triple.getSecond()).intValue();
        int iIntValue3 = ((Number) triple.getThird()).intValue();
        if (iIntValue != 90 && iIntValue != 270) {
            linkedHashMap.put("width", Integer.valueOf(iIntValue3));
            linkedHashMap.put("height", Integer.valueOf(iIntValue2));
        } else {
            linkedHashMap.put("width", Integer.valueOf(iIntValue2));
            linkedHashMap.put("height", Integer.valueOf(iIntValue3));
        }
        linkedHashMap.put("duration", Integer.valueOf(this.LIZ.getVideoDuration()));
        linkedHashMap.put("shot_time", Long.valueOf(this.LIZ.getTakenTime()));
        linkedHashMap.put("create_time", Long.valueOf(this.LIZ.getCreationTime()));
        map.put("meta_info", linkedHashMap);
    }

    public C1876340yon(Asset asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.LIZ = asset;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String localId = asset.getLocalId();
        Intrinsics.checkNotNullExpressionValue(localId, "asset.localId");
        linkedHashMap.put("material_id", localId);
        this.LIZIZ = linkedHashMap;
    }

    public final void LIZJ(FeatureInfo featureInfo) {
        Intrinsics.checkNotNullParameter(featureInfo, "featureInfo");
        float[] fArr = featureInfo.c3Feature;
        if (fArr != null) {
            this.LIZIZ.put("c3_features", fArr);
        }
    }

    public final void LIZLLL(List<ILAScanResult> scanResultList) {
        List<Double> feature;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(scanResultList, "scanResultList");
        Map<String, Object> map = this.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scanResultList, 10));
        for (ILAScanResult iLAScanResult : scanResultList) {
            Pair[] pairArr = new Pair[3];
            ILAClip128 clip128 = iLAScanResult.getClip128();
            String modelVersion = null;
            if (clip128 == null) {
                feature = null;
            } else {
                feature = clip128.getFeature();
            }
            pairArr[0] = TuplesKt.to("feature", feature);
            ILAClip128 clip1282 = iLAScanResult.getClip128();
            if (clip1282 == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(clip1282.getTimestamp());
            }
            pairArr[1] = TuplesKt.to("timestamp", lValueOf);
            ILAClip128 clip1283 = iLAScanResult.getClip128();
            if (clip1283 != null) {
                modelVersion = clip1283.getModelVersion();
            }
            pairArr[2] = TuplesKt.to("model_version", modelVersion);
            arrayList.add(MapsKt__MapsKt.mapOf(pairArr));
        }
        map.put("clip_128_features", arrayList);
    }

    public final void LJ(List<ILAScanResult> scanResultList) {
        List<Float> feature;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(scanResultList, "scanResultList");
        Map<String, Object> map = this.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scanResultList, 10));
        for (ILAScanResult iLAScanResult : scanResultList) {
            Pair[] pairArr = new Pair[3];
            ILAClip12830M clip12830M = iLAScanResult.getClip12830M();
            String modelVersion = null;
            if (clip12830M == null) {
                feature = null;
            } else {
                feature = clip12830M.getFeature();
            }
            pairArr[0] = TuplesKt.to("feature", feature);
            ILAClip12830M clip12830M2 = iLAScanResult.getClip12830M();
            if (clip12830M2 == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(clip12830M2.getTimestamp());
            }
            pairArr[1] = TuplesKt.to("timestamp", lValueOf);
            ILAClip12830M clip12830M3 = iLAScanResult.getClip12830M();
            if (clip12830M3 != null) {
                modelVersion = clip12830M3.getModelVersion();
            }
            pairArr[2] = TuplesKt.to("model_version", modelVersion);
            arrayList.add(MapsKt__MapsKt.mapOf(pairArr));
        }
        map.put("clip_128_30m_features", arrayList);
    }

    public final void LIZIZ(List<ILAScanResult> scanResultList) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(scanResultList, "scanResultList");
        Map<String, Object> map = this.LIZIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scanResultList, 10));
        Iterator<T> it = scanResultList.iterator();
        while (it.hasNext()) {
            List<ILAC3300> c3300 = ((ILAScanResult) it.next()).getC3300();
            if (c3300 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(c3300, 10));
                for (ILAC3300 ilac3300 : c3300) {
                    arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("id", Long.valueOf(ilac3300.getId())), TuplesKt.to("type", Integer.valueOf(ilac3300.getType())), TuplesKt.to("prob", Float.valueOf(ilac3300.getProb()))));
                }
            }
            arrayList2.add(arrayList);
        }
        map.put("c3_300_features", arrayList2);
    }

    public final void LIZ(FeatureInfo featureInfo) {
        Intrinsics.checkNotNullParameter(featureInfo, "featureInfo");
        Map<String, Object> map = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        VEMomentsBimResult.MomentTag[] momentTagArr = featureInfo.momentTags;
        int i = 0;
        if (momentTagArr != null) {
            ArrayList arrayList = new ArrayList(momentTagArr.length);
            int length = momentTagArr.length;
            int i2 = 0;
            while (i2 < length) {
                VEMomentsBimResult.MomentTag momentTag = momentTagArr[i2];
                i2++;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("id", Long.valueOf(momentTag.tagId));
                linkedHashMap2.put("prob", Float.valueOf(momentTag.confidence));
                String str = momentTag.name;
                Intrinsics.checkNotNullExpressionValue(str, "momentTag.name");
                linkedHashMap2.put("name", str);
                linkedHashMap2.put("type", Integer.valueOf(momentTag.type));
                arrayList.add(linkedHashMap2);
            }
            linkedHashMap.put("tag_infos", arrayList);
        }
        VEMomentsBimResult.FaceFeature[] faceFeatureArr = featureInfo.faceFeatures;
        if (faceFeatureArr != null) {
            ArrayList arrayList2 = new ArrayList(faceFeatureArr.length);
            int length2 = faceFeatureArr.length;
            int i3 = 0;
            while (i3 < length2) {
                VEMomentsBimResult.FaceFeature faceFeature = faceFeatureArr[i3];
                i3++;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("boy_prob", Float.valueOf(faceFeature.boyProb));
                linkedHashMap3.put("age", Float.valueOf(faceFeature.age));
                linkedHashMap3.put("real_prob", Float.valueOf(faceFeature.realFaceProb));
                VEMomentsBimResult.Bbox bbox = faceFeature.bbox;
                Intrinsics.checkNotNullExpressionValue(bbox, "faceFeature.bbox");
                linkedHashMap3.put("rect", bbox);
                VEMomentsBimResult.Rect rect = faceFeature.rect;
                Intrinsics.checkNotNullExpressionValue(rect, "faceFeature.rect");
                linkedHashMap3.put("norm_rect", rect);
                linkedHashMap3.put("face_id", Long.valueOf(faceFeature.faceId));
                linkedHashMap3.put("yaw", Float.valueOf(faceFeature.yaw));
                linkedHashMap3.put("pitch", Float.valueOf(faceFeature.pitch));
                linkedHashMap3.put(RollRecoveryEntry.TYPE, Float.valueOf(faceFeature.roll));
                linkedHashMap3.put("quality", Float.valueOf(faceFeature.quality));
                linkedHashMap3.put("happy_score", Float.valueOf(faceFeature.happyScore));
                arrayList2.add(linkedHashMap3);
            }
            linkedHashMap.put("face_infos", arrayList2);
        }
        VEMomentsBimResult.ScoreInfo[] scoreInfoArr = featureInfo.scoreInfos;
        if (scoreInfoArr != null) {
            ArrayList arrayList3 = new ArrayList(scoreInfoArr.length);
            int length3 = scoreInfoArr.length;
            while (i < length3) {
                VEMomentsBimResult.ScoreInfo scoreInfo = scoreInfoArr[i];
                i++;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("timestamp", Long.valueOf((long) scoreInfo.frameTimestamp));
                linkedHashMap4.put("score", Float.valueOf(scoreInfo.score));
                linkedHashMap4.put("face_score", Float.valueOf(scoreInfo.faceScore));
                linkedHashMap4.put("quality_score", Float.valueOf(scoreInfo.qualityScore));
                linkedHashMap4.put("sharpness_score", Float.valueOf(scoreInfo.sharpnessScore));
                linkedHashMap4.put("meaningless_score", Float.valueOf(scoreInfo.meaninglessScore));
                linkedHashMap4.put("portrait_score", Float.valueOf(scoreInfo.portraitScore));
                arrayList3.add(linkedHashMap4);
            }
            linkedHashMap.put("score_infos", arrayList3);
        }
        map.put("content_info", linkedHashMap);
    }
}
